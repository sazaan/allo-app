package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.PaymentGatewayClient
import com.example.data.SubscriptionEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.util.Base64

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertTrue("Expected non-blank app_name", appName.isNotBlank())
  }

  @Test
  fun `decode valid esewa callback payload and confirm default sandbox mode`() {
    val json = """{"transaction_code":"000AWEO","status":"COMPLETE","total_amount":"1299.0","transaction_uuid":"ALLO-ESW-12345","product_code":"EPAYTEST","signature":"abc=="}"""
    val encoded = Base64.getEncoder().encodeToString(json.toByteArray(Charsets.UTF_8))

    val parsed = SubscriptionEngine.parseEsewaCallbackPayload(encoded)
    assertNotNull(parsed)
    assertEquals("000AWEO", parsed?.transactionCode)
    assertEquals("ALLO-ESW-12345", parsed?.transactionUuid)
    assertEquals("EPAYTEST", parsed?.productCode)
    assertTrue(parsed?.isComplete == true)

    val gatewayClient = PaymentGatewayClient()
    assertTrue("Expected Sandbox mode when PAYMENT_BACKEND_BASE_URL is blank", gatewayClient.isSandboxMode)
  }
}
