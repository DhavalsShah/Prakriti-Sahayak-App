package com.prakriti.sahayak.data.repositories;

import com.prakriti.sahayak.data.local.database.FarmerProfileDao;
import com.prakriti.sahayak.data.mappers.FarmerProfileMapper;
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
public final class OnboardingRepositoryImpl_Factory implements Factory<OnboardingRepositoryImpl> {
  private final Provider<FarmerProfileDao> farmerProfileDaoProvider;

  private final Provider<FarmerProfileMapper> mapperProvider;

  public OnboardingRepositoryImpl_Factory(Provider<FarmerProfileDao> farmerProfileDaoProvider,
      Provider<FarmerProfileMapper> mapperProvider) {
    this.farmerProfileDaoProvider = farmerProfileDaoProvider;
    this.mapperProvider = mapperProvider;
  }

  @Override
  public OnboardingRepositoryImpl get() {
    return newInstance(farmerProfileDaoProvider.get(), mapperProvider.get());
  }

  public static OnboardingRepositoryImpl_Factory create(
      javax.inject.Provider<FarmerProfileDao> farmerProfileDaoProvider,
      javax.inject.Provider<FarmerProfileMapper> mapperProvider) {
    return new OnboardingRepositoryImpl_Factory(Providers.asDaggerProvider(farmerProfileDaoProvider), Providers.asDaggerProvider(mapperProvider));
  }

  public static OnboardingRepositoryImpl_Factory create(
      Provider<FarmerProfileDao> farmerProfileDaoProvider,
      Provider<FarmerProfileMapper> mapperProvider) {
    return new OnboardingRepositoryImpl_Factory(farmerProfileDaoProvider, mapperProvider);
  }

  public static OnboardingRepositoryImpl newInstance(FarmerProfileDao farmerProfileDao,
      FarmerProfileMapper mapper) {
    return new OnboardingRepositoryImpl(farmerProfileDao, mapper);
  }
}
