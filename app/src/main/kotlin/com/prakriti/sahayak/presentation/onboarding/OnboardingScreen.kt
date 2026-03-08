package com.prakriti.sahayak.presentation.onboarding

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.prakriti.sahayak.domain.entities.*
import com.prakriti.sahayak.presentation.onboarding.steps.*
import java.time.LocalDate
import java.util.UUID

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun OnboardingScreen(
    onComplete: (FarmerProfile) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = hiltViewModel()
) {
    var state by remember { mutableStateOf(OnboardingState()) }
    val locationState by viewModel.locationState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    
    // Handle location state changes
    LaunchedEffect(locationState) {
        when (val locState = locationState) {
            is LocationState.Success -> {
                // Auto-populate location fields
                state = state.copy(
                    village = locState.locationData.village,
                    district = locState.locationData.district,
                    state = locState.locationData.state
                )
                viewModel.resetLocationState()
            }
            is LocationState.Error -> {
                // Error is displayed in UI, no action needed here
            }
            else -> {}
        }
    }
    
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF1B5E20))
    ) {
        AnimatedContent(
            targetState = state.currentStep,
            transitionSpec = {
                slideInHorizontally { it } + fadeIn() with
                slideOutHorizontally { -it } + fadeOut()
            },
            label = "onboarding_step"
        ) { step ->
            OnboardingStepContent(
                step = step,
                state = state,
                onStateChange = { state = it },
                onComplete = { profile ->
                    viewModel.saveFarmerProfile(
                        profile = profile,
                        onSuccess = { onComplete(profile) },
                        onError = { /* Handle error */ }
                    )
                },
                locationState = locationState,
                onFetchLocation = {
                    if (viewModel.hasLocationPermission()) {
                        viewModel.fetchCurrentLocation()
                    } else {
                        // Request permission
                        (context as? android.app.Activity)?.let { activity ->
                            viewModel.requestLocationPermission(activity)
                        }
                    }
                }
            )
        }
    }
}

@Composable
private fun OnboardingStepContent(
    step: OnboardingStep,
    state: OnboardingState,
    onStateChange: (OnboardingState) -> Unit,
    onComplete: (FarmerProfile) -> Unit,
    locationState: LocationState = LocationState.Idle,
    onFetchLocation: () -> Unit = {}
) {
    when (step) {
        OnboardingStep.Welcome -> WelcomeStep(
            onNext = { onStateChange(state.copy(currentStep = OnboardingStep.Language)) }
        )
        OnboardingStep.Language -> LanguageStep(
            selectedLanguage = state.language,
            onLanguageSelected = { lang ->
                onStateChange(state.copy(language = lang, currentStep = OnboardingStep.Name))
            },
            onBack = { onStateChange(state.copy(currentStep = OnboardingStep.Welcome)) }
        )
        OnboardingStep.Name -> NameStep(
            name = state.name,
            onNameChanged = { onStateChange(state.copy(name = it)) },
            onNext = { onStateChange(state.copy(currentStep = OnboardingStep.Location)) },
            onSkip = { onStateChange(state.copy(currentStep = OnboardingStep.Location)) },
            onBack = { onStateChange(state.copy(currentStep = OnboardingStep.Language)) },
            progress = step.getProgress()
        )
        OnboardingStep.Location -> LocationStep(
            village = state.village,
            district = state.district,
            stateValue = state.state,
            onVillageChanged = { onStateChange(state.copy(village = it)) },
            onDistrictChanged = { onStateChange(state.copy(district = it)) },
            onStateChanged = { onStateChange(state.copy(state = it)) },
            onNext = { onStateChange(state.copy(currentStep = OnboardingStep.LandSize)) },
            onSkip = { onStateChange(state.copy(currentStep = OnboardingStep.LandSize)) },
            onBack = { onStateChange(state.copy(currentStep = OnboardingStep.Name)) },
            progress = step.getProgress(),
            onFetchLocation = onFetchLocation,
            isLoadingLocation = locationState is LocationState.Loading,
            locationError = if (locationState is LocationState.Error) locationState.message else null
        )
        OnboardingStep.LandSize -> LandSizeStep(
            landSize = state.landSizeAcres,
            onLandSizeChanged = { onStateChange(state.copy(landSizeAcres = it)) },
            onNext = { onStateChange(state.copy(currentStep = OnboardingStep.Livestock)) },
            onSkip = { onStateChange(state.copy(currentStep = OnboardingStep.Livestock)) },
            onBack = { onStateChange(state.copy(currentStep = OnboardingStep.Location)) },
            progress = step.getProgress()
        )
        OnboardingStep.Livestock -> LivestockStep(
            cowCount = state.cowCount,
            buffaloCount = state.buffaloCount,
            goatCount = state.goatCount,
            chickenCount = state.chickenCount,
            onCowCountChanged = { onStateChange(state.copy(cowCount = it)) },
            onBuffaloCountChanged = { onStateChange(state.copy(buffaloCount = it)) },
            onGoatCountChanged = { onStateChange(state.copy(goatCount = it)) },
            onChickenCountChanged = { onStateChange(state.copy(chickenCount = it)) },
            onNext = { onStateChange(state.copy(currentStep = OnboardingStep.FarmingType)) },
            onSkip = { onStateChange(state.copy(currentStep = OnboardingStep.FarmingType)) },
            onBack = { onStateChange(state.copy(currentStep = OnboardingStep.LandSize)) },
            progress = step.getProgress()
        )
        OnboardingStep.FarmingType -> FarmingTypeStep(
            farmingType = state.farmingType,
            onFarmingTypeSelected = { onStateChange(state.copy(farmingType = it)) },
            onNext = { onStateChange(state.copy(currentStep = OnboardingStep.Motivation)) },
            onSkip = { onStateChange(state.copy(currentStep = OnboardingStep.Motivation)) },
            onBack = { onStateChange(state.copy(currentStep = OnboardingStep.Livestock)) },
            progress = step.getProgress()
        )
        OnboardingStep.Motivation -> MotivationStep(
            motivations = state.motivations,
            onMotivationsChanged = { onStateChange(state.copy(motivations = it)) },
            onNext = { onStateChange(state.copy(currentStep = OnboardingStep.Complete)) },
            onSkip = { onStateChange(state.copy(currentStep = OnboardingStep.Complete)) },
            onBack = { onStateChange(state.copy(currentStep = OnboardingStep.FarmingType)) },
            progress = step.getProgress()
        )
        OnboardingStep.Complete -> CompleteStep(
            farmerName = state.name.ifEmpty { "Farmer" },
            onStartJourney = { onComplete(createFarmerProfile(state)) }
        )
    }
}

private fun createFarmerProfile(state: OnboardingState): FarmerProfile {
    return FarmerProfile(
        id = UUID.randomUUID().toString(),
        name = state.name.ifEmpty { "Farmer" },
        language = state.language,
        location = FarmLocation(
            village = state.village.ifEmpty { "Unknown" },
            district = state.district.ifEmpty { "Unknown" },
            state = state.state.ifEmpty { "Unknown" }
        ),
        totalLandAcres = state.landSizeAcres,
        cowCount = state.cowCount,
        buffaloCount = state.buffaloCount,
        transitionStartDate = LocalDate.now(),
        organicKnowledgeLevel = KnowledgeLevel.BEGINNER
    )
}
