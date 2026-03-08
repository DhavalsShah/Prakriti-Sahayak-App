package com.prakriti.sahayak.presentation.farm;

import com.prakriti.sahayak.domain.usecases.onboarding.GetFarmerProfileUseCase;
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
public final class MyFarmViewModel_Factory implements Factory<MyFarmViewModel> {
  private final Provider<GetFarmerProfileUseCase> getFarmerProfileUseCaseProvider;

  private final Provider<SaveFarmerProfileUseCase> saveFarmerProfileUseCaseProvider;

  public MyFarmViewModel_Factory(Provider<GetFarmerProfileUseCase> getFarmerProfileUseCaseProvider,
      Provider<SaveFarmerProfileUseCase> saveFarmerProfileUseCaseProvider) {
    this.getFarmerProfileUseCaseProvider = getFarmerProfileUseCaseProvider;
    this.saveFarmerProfileUseCaseProvider = saveFarmerProfileUseCaseProvider;
  }

  @Override
  public MyFarmViewModel get() {
    return newInstance(getFarmerProfileUseCaseProvider.get(), saveFarmerProfileUseCaseProvider.get());
  }

  public static MyFarmViewModel_Factory create(
      javax.inject.Provider<GetFarmerProfileUseCase> getFarmerProfileUseCaseProvider,
      javax.inject.Provider<SaveFarmerProfileUseCase> saveFarmerProfileUseCaseProvider) {
    return new MyFarmViewModel_Factory(Providers.asDaggerProvider(getFarmerProfileUseCaseProvider), Providers.asDaggerProvider(saveFarmerProfileUseCaseProvider));
  }

  public static MyFarmViewModel_Factory create(
      Provider<GetFarmerProfileUseCase> getFarmerProfileUseCaseProvider,
      Provider<SaveFarmerProfileUseCase> saveFarmerProfileUseCaseProvider) {
    return new MyFarmViewModel_Factory(getFarmerProfileUseCaseProvider, saveFarmerProfileUseCaseProvider);
  }

  public static MyFarmViewModel newInstance(GetFarmerProfileUseCase getFarmerProfileUseCase,
      SaveFarmerProfileUseCase saveFarmerProfileUseCase) {
    return new MyFarmViewModel(getFarmerProfileUseCase, saveFarmerProfileUseCase);
  }
}
