package com.prakriti.sahayak.presentation.onboarding

// Onboarding step sealed class
sealed class OnboardingStep {
    object Welcome : OnboardingStep()
    object Language : OnboardingStep()
    object Name : OnboardingStep()
    object Location : OnboardingStep()
    object LandSize : OnboardingStep()
    object Livestock : OnboardingStep()
    object FarmingType : OnboardingStep()
    object Motivation : OnboardingStep()
    object Complete : OnboardingStep()
}

// Onboarding state
data class OnboardingState(
    val currentStep: OnboardingStep = OnboardingStep.Welcome,
    val language: String = "Hindi",
    val name: String = "",
    val village: String = "",
    val district: String = "",
    val state: String = "",
    val landSizeAcres: Double = 0.0,
    val cowCount: Int = 0,
    val buffaloCount: Int = 0,
    val goatCount: Int = 0,
    val chickenCount: Int = 0,
    val farmingType: String = "",
    val motivations: Set<String> = emptySet()
)

fun OnboardingStep.getProgress(): Pair<Int, Int> {
    return when (this) {
        OnboardingStep.Welcome -> 0 to 6
        OnboardingStep.Language -> 0 to 6
        OnboardingStep.Name -> 1 to 6
        OnboardingStep.Location -> 2 to 6
        OnboardingStep.LandSize -> 3 to 6
        OnboardingStep.Livestock -> 4 to 6
        OnboardingStep.FarmingType -> 5 to 6
        OnboardingStep.Motivation -> 6 to 6
        OnboardingStep.Complete -> 6 to 6
    }
}
