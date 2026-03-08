package com.prakriti.sahayak.presentation.onboarding;

import com.prakriti.sahayak.data.remote.location.LocationService;
import com.prakriti.sahayak.domain.usecases.onboarding.SaveFarmerProfileUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class OnboardingViewModel_Factory implements Factory<OnboardingViewModel> {
  private final Provider<LocationService> locationServiceProvider;

  private final Provider<SaveFarmerProfileUseCase> saveFarmerProfileUseCaseProvider;

  public OnboardingViewModel_Factory(Provider<LocationService> locationServiceProvider,
      Provider<SaveFarmerProfileUseCase> saveFarmerProfileUseCaseProvider) {
    this.locationServiceProvider = locationServiceProvider;
    this.saveFarmerProfileUseCaseProvider = saveFarmerProfileUseCaseProvider;
  }

  @Override
  public OnboardingViewModel get() {
    return newInstance(locationServiceProvider.get(), saveFarmerProfileUseCaseProvider.get());
  }

  public static OnboardingViewModel_Factory create(
      javax.inject.Provider<LocationService> locationServiceProvider,
      javax.inject.Provider<SaveFarmerProfileUseCase> saveFarmerProfileUseCaseProvider) {
    return new OnboardingViewModel_Factory(Providers.asDaggerProvider(locationServiceProvider), Providers.asDaggerProvider(saveFarmerProfileUseCaseProvider));
  }

  public static OnboardingViewModel_Factory create(
      Provider<LocationService> locationServiceProvider,
      Provider<SaveFarmerProfileUseCase> saveFarmerProfileUseCaseProvider) {
    return new OnboardingViewModel_Factory(locationServiceProvider, saveFarmerProfileUseCaseProvider);
  }

  public static OnboardingViewModel newInstance(LocationService locationService,
      SaveFarmerProfileUseCase saveFarmerProfileUseCase) {
    return new OnboardingViewModel(locationService, saveFarmerProfileUseCase);
  }
}
