package com.prakriti.sahayak.domain.usecases.onboarding;

import com.prakriti.sahayak.domain.repositories.OnboardingRepository;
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
public final class CheckOnboardingStatusUseCase_Factory implements Factory<CheckOnboardingStatusUseCase> {
  private final Provider<OnboardingRepository> repositoryProvider;

  public CheckOnboardingStatusUseCase_Factory(Provider<OnboardingRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CheckOnboardingStatusUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static CheckOnboardingStatusUseCase_Factory create(
      javax.inject.Provider<OnboardingRepository> repositoryProvider) {
    return new CheckOnboardingStatusUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static CheckOnboardingStatusUseCase_Factory create(
      Provider<OnboardingRepository> repositoryProvider) {
    return new CheckOnboardingStatusUseCase_Factory(repositoryProvider);
  }

  public static CheckOnboardingStatusUseCase newInstance(OnboardingRepository repository) {
    return new CheckOnboardingStatusUseCase(repository);
  }
}
