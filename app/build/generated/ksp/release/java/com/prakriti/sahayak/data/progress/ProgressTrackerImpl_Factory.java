package com.prakriti.sahayak.data.progress;

import com.prakriti.sahayak.data.local.database.AchievementDao;
import com.prakriti.sahayak.data.local.database.DailyTaskDao;
import com.prakriti.sahayak.data.local.database.FarmerProgressDao;
import com.prakriti.sahayak.data.mappers.AchievementMapper;
import com.prakriti.sahayak.data.mappers.DailyTaskMapper;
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
public final class ProgressTrackerImpl_Factory implements Factory<ProgressTrackerImpl> {
  private final Provider<FarmerProgressDao> farmerProgressDaoProvider;

  private final Provider<DailyTaskDao> dailyTaskDaoProvider;

  private final Provider<AchievementDao> achievementDaoProvider;

  private final Provider<AchievementMapper> achievementMapperProvider;

  private final Provider<DailyTaskMapper> dailyTaskMapperProvider;

  public ProgressTrackerImpl_Factory(Provider<FarmerProgressDao> farmerProgressDaoProvider,
      Provider<DailyTaskDao> dailyTaskDaoProvider, Provider<AchievementDao> achievementDaoProvider,
      Provider<AchievementMapper> achievementMapperProvider,
      Provider<DailyTaskMapper> dailyTaskMapperProvider) {
    this.farmerProgressDaoProvider = farmerProgressDaoProvider;
    this.dailyTaskDaoProvider = dailyTaskDaoProvider;
    this.achievementDaoProvider = achievementDaoProvider;
    this.achievementMapperProvider = achievementMapperProvider;
    this.dailyTaskMapperProvider = dailyTaskMapperProvider;
  }

  @Override
  public ProgressTrackerImpl get() {
    return newInstance(farmerProgressDaoProvider.get(), dailyTaskDaoProvider.get(), achievementDaoProvider.get(), achievementMapperProvider.get(), dailyTaskMapperProvider.get());
  }

  public static ProgressTrackerImpl_Factory create(
      javax.inject.Provider<FarmerProgressDao> farmerProgressDaoProvider,
      javax.inject.Provider<DailyTaskDao> dailyTaskDaoProvider,
      javax.inject.Provider<AchievementDao> achievementDaoProvider,
      javax.inject.Provider<AchievementMapper> achievementMapperProvider,
      javax.inject.Provider<DailyTaskMapper> dailyTaskMapperProvider) {
    return new ProgressTrackerImpl_Factory(Providers.asDaggerProvider(farmerProgressDaoProvider), Providers.asDaggerProvider(dailyTaskDaoProvider), Providers.asDaggerProvider(achievementDaoProvider), Providers.asDaggerProvider(achievementMapperProvider), Providers.asDaggerProvider(dailyTaskMapperProvider));
  }

  public static ProgressTrackerImpl_Factory create(
      Provider<FarmerProgressDao> farmerProgressDaoProvider,
      Provider<DailyTaskDao> dailyTaskDaoProvider, Provider<AchievementDao> achievementDaoProvider,
      Provider<AchievementMapper> achievementMapperProvider,
      Provider<DailyTaskMapper> dailyTaskMapperProvider) {
    return new ProgressTrackerImpl_Factory(farmerProgressDaoProvider, dailyTaskDaoProvider, achievementDaoProvider, achievementMapperProvider, dailyTaskMapperProvider);
  }

  public static ProgressTrackerImpl newInstance(FarmerProgressDao farmerProgressDao,
      DailyTaskDao dailyTaskDao, AchievementDao achievementDao, AchievementMapper achievementMapper,
      DailyTaskMapper dailyTaskMapper) {
    return new ProgressTrackerImpl(farmerProgressDao, dailyTaskDao, achievementDao, achievementMapper, dailyTaskMapper);
  }
}
