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
public final class SaveFarmerProfileUseCase_Factory implements Factory<SaveFarmerProfileUseCase> {
  private final Provider<OnboardingRepository> repositoryProvider;

  public SaveFarmerProfileUseCase_Factory(Provider<OnboardingRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SaveFarmerProfileUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static SaveFarmerProfileUseCase_Factory create(
      javax.inject.Provider<OnboardingRepository> repositoryProvider) {
    return new SaveFarmerProfileUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static SaveFarmerProfileUseCase_Factory create(
      Provider<OnboardingRepository> repositoryProvider) {
    return new SaveFarmerProfileUseCase_Factory(repositoryProvider);
  }

  public static SaveFarmerProfileUseCase newInstance(OnboardingRepository repository) {
    return new SaveFarmerProfileUseCase(repository);
  }
}
