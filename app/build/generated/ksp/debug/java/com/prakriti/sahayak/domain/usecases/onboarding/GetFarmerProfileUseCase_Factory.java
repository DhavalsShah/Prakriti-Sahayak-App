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
public final class GetFarmerProfileUseCase_Factory implements Factory<GetFarmerProfileUseCase> {
  private final Provider<OnboardingRepository> repositoryProvider;

  public GetFarmerProfileUseCase_Factory(Provider<OnboardingRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetFarmerProfileUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetFarmerProfileUseCase_Factory create(
      javax.inject.Provider<OnboardingRepository> repositoryProvider) {
    return new GetFarmerProfileUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static GetFarmerProfileUseCase_Factory create(
      Provider<OnboardingRepository> repositoryProvider) {
    return new GetFarmerProfileUseCase_Factory(repositoryProvider);
  }

  public static GetFarmerProfileUseCase newInstance(OnboardingRepository repository) {
    return new GetFarmerProfileUseCase(repository);
  }
}
