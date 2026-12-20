package com.example

import android.content.Context
import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ai.FrenchAiService
import com.example.audio.SpeechAudioController
import com.example.auth.signOutUser
import com.example.data.AlloFirestoreRepository
import com.example.data.PaymentGatewayClient
import com.example.data.SubscriptionRepository
import com.example.firebase.configureAppCheck
import com.example.model.CheckoutState
import com.example.model.DailyAiQuotaFeature
import com.example.model.LearnerProfile
import com.example.model.UiState
import com.example.notifications.StudyReminderScheduler
import com.example.ui.components.AlloProPaywallOverlay
import com.example.ui.components.OnboardingWizardView
import com.example.ui.components.PaymentCheckoutOverlay
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ExamPrepScreen
import com.example.ui.screens.LearnPathScreen
import com.example.ui.screens.LiveTranslatorScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ProgressAndShopScreen
import com.example.ui.theme.AlloTheme
import com.example.ui.viewmodel.AlloMainViewModel
import com.example.ui.viewmodel.LiveTranslatorViewModel
import com.example.ui.viewmodel.PipChatViewModel
import com.example.ui.viewmodel.PracticeAndExamViewModel
import com.example.ui.viewmodel.SubscriptionViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

enum class AlloDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    LEARN("learn", "Learn", Icons.Rounded.Map, Icons.Outlined.Map),
    LIVE("live", "Live", Icons.Rounded.Translate, Icons.Outlined.Translate),
    PRACTICE("practice", "Practice", Icons.Rounded.RecordVoiceOver, Icons.Outlined.RecordVoiceOver),
    EXAMS("exams", "Exams", Icons.Rounded.School, Icons.Outlined.School),
    PROGRESS("progress", "Progress", Icons.Rounded.BarChart, Icons.Outlined.BarChart)
}

internal fun FirebaseAuth.authStateFlow(): Flow<FirebaseUser?> = callbackFlow {
    val listener = FirebaseAuth.AuthStateListener { auth ->
        trySend(auth.currentUser)
    }
    addAuthStateListener(listener)
    awaitClose { removeAuthStateListener(listener) }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                AndroidColor.TRANSPARENT,
                AndroidColor.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                AndroidColor.TRANSPARENT,
                AndroidColor.TRANSPARENT
            )
        )

        // STEP 1: Mandatory App Check configuration with launch intent before UI/ViewModels
        configureAppCheck(this, intent)

        setContent {
            AlloTheme(darkTheme = false) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AlloRootGate()
                }
            }
        }
    }
}

@Composable
fun AlloRootGate(auth: FirebaseAuth = Firebase.auth) {
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser

    if (user == null) {
        AuthScreen(onAuthSuccess = { /* AuthStateListener drives transition cleanly */ })
    } else {
        key(user.uid) {
            AlloAuthenticatedShell(
                currentUserId = user.uid,
                displayName = user.displayName
            )
        }
    }
}

@Composable
fun AlloAuthenticatedShell(
    currentUserId: String,
    displayName: String?
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val audioController = remember(currentUserId) { SpeechAudioController(context) }
    LaunchedEffect(audioController) {
        StudyReminderScheduler.syncIfEnabled(context)
        kotlinx.coroutines.delay(350)
        audioController.warmUp()
    }
    DisposableEffect(audioController) {
        onDispose { audioController.release() }
    }

    val mainViewModel: AlloMainViewModel = viewModel(
        key = "main_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY])
                val db = FirebaseFirestore.getInstance(app.getString(R.string.firestore_database_id))
                AlloMainViewModel(
                    repository = AlloFirestoreRepository(db),
                    aiService = FrenchAiService(),
                    currentUserId = currentUserId,
                    initialDisplayName = displayName
                )
            }
        }
    )

    val liveViewModel: LiveTranslatorViewModel = viewModel(
        key = "live_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY])
                val db = FirebaseFirestore.getInstance(app.getString(R.string.firestore_database_id))
                LiveTranslatorViewModel(
                    aiService = FrenchAiService(),
                    repository = AlloFirestoreRepository(db),
                    audioController = audioController,
                    currentUserId = currentUserId
                )
            }
        }
    )

    val practiceExamViewModel: PracticeAndExamViewModel = viewModel(
        key = "practice_exam_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY])
                val db = FirebaseFirestore.getInstance(app.getString(R.string.firestore_database_id))
                PracticeAndExamViewModel(
                    aiService = FrenchAiService(),
                    repository = AlloFirestoreRepository(db),
                    audioController = audioController,
                    currentUserId = currentUserId
                )
            }
        }
    )

    val pipChatViewModel: PipChatViewModel = viewModel(
        key = "pip_chat_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY])
                val db = FirebaseFirestore.getInstance(app.getString(R.string.firestore_database_id))
                PipChatViewModel(
                    aiService = FrenchAiService(),
                    repository = AlloFirestoreRepository(db),
                    audioController = audioController,
                    currentUserId = currentUserId
                )
            }
        }
    )

    val subscriptionViewModel: SubscriptionViewModel = viewModel(
        key = "subscription_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY])
                val db = FirebaseFirestore.getInstance(app.getString(R.string.firestore_database_id))
                SubscriptionViewModel(
                    repository = SubscriptionRepository(app, db),
                    gatewayClient = PaymentGatewayClient(),
                    currentUserId = currentUserId
                )
            }
        }
    )

    val profileState by mainViewModel.profileState.collectAsStateWithLifecycle()
    val dailyLogs by mainViewModel.dailyLogsState.collectAsStateWithLifecycle()
    val savedPhrases by mainViewModel.savedPhrasesState.collectAsStateWithLifecycle()
    val examAttempts by mainViewModel.examAttemptsState.collectAsStateWithLifecycle()
    val bannerMessage by mainViewModel.bannerMessage.collectAsStateWithLifecycle()

    val entitlement by subscriptionViewModel.entitlement.collectAsStateWithLifecycle()
    val receipts by subscriptionViewModel.receipts.collectAsStateWithLifecycle()
    val paywallContext by subscriptionViewModel.paywallContext.collectAsStateWithLifecycle()
    val checkoutState by subscriptionViewModel.checkoutState.collectAsStateWithLifecycle()
    val localQuotaCounts by subscriptionViewModel.localQuotaCounts.collectAsStateWithLifecycle()
    val isPro = entitlement.isActive()

    val isListening by audioController.isListening.collectAsStateWithLifecycle()
    val isPipSpeaking by audioController.isSpeaking.collectAsStateWithLifecycle()
    val partialTranscript by audioController.partialTranscript.collectAsStateWithLifecycle()
    val audioError by audioController.audioError.collectAsStateWithLifecycle()
    val frenchLocaleTag by audioController.frenchLocaleTag.collectAsStateWithLifecycle()

    val prefs = remember(context) { context.getSharedPreferences("allo_prefs", Context.MODE_PRIVATE) }
    val onboardingKey = remember(currentUserId) { "onboarding_done_$currentUserId" }
    var onboardingDone by remember(currentUserId) { mutableStateOf(prefs.getBoolean(onboardingKey, false)) }
    var manualOnboarding by remember(currentUserId) { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(bannerMessage) {
        val msg = bannerMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            mainViewModel.clearBanner()
        }
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: AlloDestination.LEARN.route

    fun navigateTo(dest: AlloDestination) {
        navController.navigate(dest.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val todayKey = remember { java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date()) }
    val todayLog = dailyLogs.find { it.dateKey == todayKey }

    val loadedProfile = (profileState as? UiState.Success<LearnerProfile>)?.data
    LaunchedEffect(loadedProfile?.userId, loadedProfile?.totalXp, loadedProfile?.completedLessonIds) {
        if (loadedProfile != null && !onboardingDone) {
            val alreadyProgressed = loadedProfile.totalXp > 0L ||
                loadedProfile.completedLessonIds.isNotEmpty() ||
                loadedProfile.unlockedCefrLevels.size > 1
            if (alreadyProgressed) {
                prefs.edit().putBoolean(onboardingKey, true).apply()
                onboardingDone = true
            }
        }
    }

    if (loadedProfile != null && (!onboardingDone || manualOnboarding)) {
        OnboardingWizardView(
            profile = loadedProfile,
            isPipSpeaking = isPipSpeaking,
            onPlayFrench = { text, slow -> audioController.speakFrench(text, slow) },
            onFinishOnboarding = { targetExam, targetCefr, dailyXpGoal, placedLevel, diagScore ->
                mainViewModel.completeOnboarding(
                    targetExam = targetExam,
                    targetCefr = targetCefr,
                    dailyXpGoal = dailyXpGoal,
                    placedLevel = placedLevel,
                    diagnosticScorePercent = diagScore
                )
                prefs.edit().putBoolean(onboardingKey, true).apply()
                onboardingDone = true
                manualOnboarding = false
            },
            onSkip = {
                prefs.edit().putBoolean(onboardingKey, true).apply()
                onboardingDone = true
                manualOnboarding = false
            }
        )
        return
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useNavRail) {
                    Column {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.7f), thickness = 1.dp)
                        NavigationBar(
                            windowInsets = WindowInsets.navigationBars,
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 0.dp
                        ) {
                            AlloDestination.entries.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTo(dest) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label, maxLines = 1) },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag("nav_${dest.route}")
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(
                        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        AlloDestination.entries.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTo(dest) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("rail_${dest.route}")
                            )
                        }
                    }
                }

                when (val state = profileState) {
                    UiState.Loading -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }

                    is UiState.Error -> {
                        Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                            Text(
                                text = state.message,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }

                    is UiState.Success<LearnerProfile> -> {
                        val profile = state.data
                        val translatorQuota = remember(todayLog, localQuotaCounts, isPro) {
                            subscriptionViewModel.quotaStatusFor(DailyAiQuotaFeature.TRANSLATOR, todayLog)
                        }
                        val pipChatQuota = remember(todayLog, localQuotaCounts, isPro) {
                            subscriptionViewModel.quotaStatusFor(DailyAiQuotaFeature.PIP_CHAT, todayLog)
                        }
                        val aiQuizQuota = remember(todayLog, localQuotaCounts, isPro) {
                            subscriptionViewModel.quotaStatusFor(DailyAiQuotaFeature.AI_QUIZ, todayLog)
                        }
                        NavHost(
                            navController = navController,
                            startDestination = AlloDestination.LEARN.route,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        ) {
                            composable(AlloDestination.LEARN.route) {
                                LearnPathScreen(
                                    viewModel = mainViewModel,
                                    profile = profile,
                                    todayLog = todayLog,
                                    savedPhrases = savedPhrases,
                                    examAttempts = examAttempts,
                                    isPipSpeaking = isPipSpeaking,
                                    isListening = isListening,
                                    partialTranscript = partialTranscript,
                                    onPlayFrench = { text, slow -> audioController.speakFrench(text, slow) },
                                    onCaptureFrench = { onResult -> audioController.startListening(frenchLocaleTag, onResult) },
                                    isPro = isPro,
                                    onRequirePro = { title, reason, tag ->
                                        subscriptionViewModel.openPaywall(
                                            headline = title,
                                            reasonSubtitle = reason,
                                            highlightFeature = tag
                                        )
                                    }
                                )
                            }
                            composable(AlloDestination.LIVE.route) {
                                LiveTranslatorScreen(
                                    viewModel = liveViewModel,
                                    profile = profile,
                                    isListening = isListening,
                                    isPipSpeaking = isPipSpeaking,
                                    partialTranscript = partialTranscript,
                                    audioError = audioError,
                                    quotaStatus = translatorQuota,
                                    onQuotaConsumed = {
                                        subscriptionViewModel.recordQuotaUse(DailyAiQuotaFeature.TRANSLATOR)
                                    },
                                    onUpgradeClick = {
                                        subscriptionViewModel.openPaywall(
                                            headline = "Unlimited Live Translator",
                                            reasonSubtitle = "Free plans include 5 AI translations per day. Upgrade to Allo Pro for unlimited real-time translation & IPA.",
                                            highlightFeature = "Daily AI Quota"
                                        )
                                    }
                                )
                            }
                            composable(AlloDestination.PRACTICE.route) {
                                PracticeScreen(
                                    viewModel = practiceExamViewModel,
                                    pipChatViewModel = pipChatViewModel,
                                    profile = profile,
                                    isListening = isListening,
                                    isPipSpeaking = isPipSpeaking,
                                    partialTranscript = partialTranscript,
                                    audioError = audioError,
                                    frenchLocaleTag = frenchLocaleTag,
                                    onSelectFrenchLocale = audioController::setFrenchLocale,
                                    onPlayFrench = { text, slow -> audioController.speakFrench(text, slow) },
                                    onCaptureFrench = { onResult -> audioController.startListening(frenchLocaleTag, onResult) },
                                    isPro = isPro,
                                    pipChatQuota = pipChatQuota,
                                    aiQuizQuota = aiQuizQuota,
                                    onConsumePipChatQuota = {
                                        subscriptionViewModel.recordQuotaUse(DailyAiQuotaFeature.PIP_CHAT)
                                    },
                                    onConsumeAiQuizQuota = {
                                        subscriptionViewModel.recordQuotaUse(DailyAiQuotaFeature.AI_QUIZ)
                                    },
                                    onRequirePro = { title, reason, tag ->
                                        subscriptionViewModel.openPaywall(
                                            headline = title,
                                            reasonSubtitle = reason,
                                            highlightFeature = tag
                                        )
                                    }
                                )
                            }
                            composable(AlloDestination.EXAMS.route) {
                                ExamPrepScreen(
                                    viewModel = practiceExamViewModel,
                                    profile = profile,
                                    examAttempts = examAttempts,
                                    isListening = isListening,
                                    isPipSpeaking = isPipSpeaking,
                                    audioError = audioError,
                                    frenchLocaleTag = frenchLocaleTag,
                                    onSelectFrenchLocale = audioController::setFrenchLocale,
                                    onPlayFrench = { text, slow -> audioController.speakFrench(text, slow) },
                                    isPro = isPro,
                                    onRequirePro = { title, reason, tag ->
                                        subscriptionViewModel.openPaywall(
                                            headline = title,
                                            reasonSubtitle = reason,
                                            highlightFeature = tag
                                        )
                                    }
                                )
                            }
                            composable(AlloDestination.PROGRESS.route) {
                                ProgressAndShopScreen(
                                    viewModel = mainViewModel,
                                    profile = profile,
                                    dailyLogs = dailyLogs,
                                    savedPhrases = savedPhrases,
                                    examAttempts = examAttempts,
                                    onPlayFrench = { text, slow -> audioController.speakFrench(text, slow) },
                                    onRetakeOnboarding = { manualOnboarding = true },
                                    onSignOut = {
                                        audioController.stopSpeaking()
                                        audioController.stopListening()
                                        signOutUser(credentialManager, scope)
                                    },
                                    entitlement = entitlement,
                                    receipts = receipts,
                                    isSandboxMode = subscriptionViewModel.isSandboxMode,
                                    onOpenPaywall = {
                                        subscriptionViewModel.openPaywall()
                                    },
                                    onResetSandboxToFree = {
                                        subscriptionViewModel.resetSandboxToFree()
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Full-Screen Paywall Overlay (contextual trigger)
        paywallContext?.let { ctx ->
            AlloProPaywallOverlay(
                context = ctx,
                isSandboxMode = subscriptionViewModel.isSandboxMode,
                isAlreadyPro = isPro,
                onSelectPayment = { plan, provider ->
                    subscriptionViewModel.startCheckout(plan, provider)
                },
                onDismiss = subscriptionViewModel::dismissPaywall
            )
        }

        // Full-Screen eSewa / Khalti Checkout & Sandbox Overlay
        if (checkoutState !is CheckoutState.Idle) {
            PaymentCheckoutOverlay(
                state = checkoutState,
                onGatewayRedirect = subscriptionViewModel::handleGatewayRedirect,
                onSimulateSandbox = subscriptionViewModel::simulateSandboxOutcome,
                onRetrySession = subscriptionViewModel::retryCheckoutSession,
                onCancelOrDismiss = subscriptionViewModel::dismissCheckoutState
            )
        }
    }
}
