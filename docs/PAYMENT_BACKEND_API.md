# Allo Payment Verification Backend API Specification

This server API keeps **live eSewa and Khalti secret keys strictly off the Android APK**, validates every payment server-side, and updates Firestore `/users/{uid}/entitlement/current` and `/users/{uid}/paymentReceipts/{receiptId}` using the Firebase Admin SDK.

## Required Server Environment Variables

```bash
ESEWA_PRODUCT_CODE=EPAYTEST          # Replace with live merchant code in production
ESEWA_SECRET_KEY=<server-only-key>   # Never commit or ship in the Android app
ESEWA_BASE_URL=https://rc-epay.esewa.com.np  # Prod: https://epay.esewa.com.np

KHALTI_SECRET_KEY=<server-only-key>  # Never commit or ship in the Android app
KHALTI_BASE_URL=https://dev.khalti.com       # Prod: https://khalti.com

PAYMENT_RETURN_URL=https://your-domain.example/payments/callback
PAYMENT_FAILURE_URL=https://your-domain.example/payments/failure
```

## Canonical Server Plan Catalog (Never Trust Client Prices)

| `planId` | Duration | Amount (NPR) | Amount (Paisa for Khalti) |
| --- | ---: | ---: | ---: |
| `pro_monthly` | 30 days | 499 | 49900 |
| `pro_quarterly` | 90 days | 1299 | 129900 |
| `pro_annual` | 365 days | 3999 | 399900 |

## Endpoints (All Require `Authorization: Bearer <Firebase ID Token>`)

### 1. `POST /api/payments/esewa/initiate`
- Request: `{ "planId": "pro_monthly" | "pro_quarterly" | "pro_annual" }`
- Server Steps:
  1. Verify Firebase ID token to obtain `uid`.
  2. Look up authoritative `amountNpr` & `durationDays` from server plan catalog.
  3. Generate unique `transactionUuid` and store pending order `{ uid, planId, amountNpr, status: "PENDING" }`.
  4. Sign `total_amount=<amount>,transaction_uuid=<uuid>,product_code=<code>` using **HMAC-SHA256** (Base64) with `ESEWA_SECRET_KEY`.
  5. Return:
     ```json
     {
       "gatewayUrl": "<ESEWA_BASE_URL>/api/epay/main/v2/form",
       "transactionUuid": "<uuid>",
       "returnUrl": "<PAYMENT_RETURN_URL>",
       "failureUrl": "<PAYMENT_FAILURE_URL>",
       "formFields": {
         "amount": "499",
         "tax_amount": "0",
         "total_amount": "499",
         "transaction_uuid": "<uuid>",
         "product_code": "<ESEWA_PRODUCT_CODE>",
         "product_service_charge": "0",
         "product_delivery_charge": "0",
         "success_url": "<PAYMENT_RETURN_URL>",
         "failure_url": "<PAYMENT_FAILURE_URL>",
         "signed_field_names": "total_amount,transaction_uuid,product_code",
         "signature": "<hmac-sha256-base64>"
       }
     }
     ```

### 2. `POST /api/payments/esewa/verify`
- Request: `{ "encodedData": "<base64 data query param>" }`
- Server Steps:
  1. Verify Firebase ID token and obtain `uid`.
  2. Base64-decode `encodedData`, verify `signature` using HMAC-SHA256 and `ESEWA_SECRET_KEY`.
  3. Load pending order by `transaction_uuid`; verify `order.uid === uid` and idempotency (not already credited).
  4. Call `GET <ESEWA_BASE_URL>/api/epay/transaction/status/?product_code=...&total_amount=...&transaction_uuid=...`.
  5. Confirm `status === "COMPLETE"` and `total_amount` matches `order.amountNpr`.
  6. Transactionally write receipt in `/users/{uid}/paymentReceipts/{txId}` and extend `/users/{uid}/entitlement/current` (`max(now, currentExpiresAt) + durationDays`).

### 3. `POST /api/payments/khalti/initiate`
- Request: `{ "planId": "pro_monthly" | "pro_quarterly" | "pro_annual" }`
- Server Steps:
  1. Verify Firebase ID token to obtain `uid`.
  2. Look up authoritative `amountPaisa` & `durationDays`.
  3. Call `POST <KHALTI_BASE_URL>/api/v2/epayment/initiate/` with `Authorization: Key <KHALTI_SECRET_KEY>` and `{ return_url, website_url, amount, purchase_order_id, purchase_order_name }`.
  4. Store pending order bound to `uid` and `pidx`.
  5. Return `{ "pidx", "paymentUrl", "returnUrl", "failureUrl" }`.

### 4. `POST /api/payments/khalti/verify`
- Request: `{ "pidx": "<khalti_pidx>" }`
- Server Steps:
  1. Verify Firebase ID token and confirm pending order for `pidx` belongs to `uid` and is not already credited.
  2. Call `POST <KHALTI_BASE_URL>/api/v2/epayment/lookup/` with `{ "pidx": "<pidx>" }`.
  3. Verify `status === "Completed"` and `total_amount === order.amountPaisa`.
  4. Transactionally write receipt and extend `/users/{uid}/entitlement/current` (`max(now, currentExpiresAt) + durationDays`).
  5. Return `{ "status": "VERIFIED" | "PENDING" | "FAILED", "externalRef": "<pidx>", "expiresAtEpochMs": 1234567890000, "message": "..." }`.

## Connecting the Android App to Your Live Backend
1. Deploy the 4 endpoints behind HTTPS.
2. Set `PAYMENT_BACKEND_BASE_URL=https://your-api.example` in the AI Studio **Secrets panel**.
3. Rebuild the APK — `PaymentGatewayClient` automatically switches from Sandbox Mode to Live Server Verification Mode.
