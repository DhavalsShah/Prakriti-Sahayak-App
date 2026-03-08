package com.prakriti.sahayak.data.repositories;

import com.prakriti.sahayak.data.local.database.DailyTaskDao;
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
public final class TaskRepositoryImpl_Factory implements Factory<TaskRepositoryImpl> {
  private final Provider<DailyTaskDao> dailyTaskDaoProvider;

  private final Provider<DailyTaskMapper> mapperProvider;

  public TaskRepositoryImpl_Factory(Provider<DailyTaskDao> dailyTaskDaoProvider,
      Provider<DailyTaskMapper> mapperProvider) {
    this.dailyTaskDaoProvider = dailyTaskDaoProvider;
    this.mapperProvider = mapperProvider;
  }

  @Override
  public TaskRepositoryImpl get() {
    return newInstance(dailyTaskDaoProvider.get(), mapperProvider.get());
  }

  public static TaskRepositoryImpl_Factory create(
      javax.inject.Provider<DailyTaskDao> dailyTaskDaoProvider,
      javax.inject.Provider<DailyTaskMapper> mapperProvider) {
    return new TaskRepositoryImpl_Factory(Providers.asDaggerProvider(dailyTaskDaoProvider), Providers.asDaggerProvider(mapperProvider));
  }

  public static TaskRepositoryImpl_Factory create(Provider<DailyTaskDao> dailyTaskDaoProvider,
      Provider<DailyTaskMapper> mapperProvider) {
    return new TaskRepositoryImpl_Factory(dailyTaskDaoProvider, mapperProvider);
  }

  public static TaskRepositoryImpl newInstance(DailyTaskDao dailyTaskDao, DailyTaskMapper mapper) {
    return new TaskRepositoryImpl(dailyTaskDao, mapper);
  }
}
