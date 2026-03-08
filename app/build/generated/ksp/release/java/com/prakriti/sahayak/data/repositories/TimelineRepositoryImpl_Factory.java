package com.prakriti.sahayak.data.repositories;

import com.prakriti.sahayak.data.local.database.TimelineDao;
import com.prakriti.sahayak.data.mappers.TimelineMapper;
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
public final class TimelineRepositoryImpl_Factory implements Factory<TimelineRepositoryImpl> {
  private final Provider<TimelineDao> timelineDaoProvider;

  private final Provider<TimelineMapper> timelineMapperProvider;

  public TimelineRepositoryImpl_Factory(Provider<TimelineDao> timelineDaoProvider,
      Provider<TimelineMapper> timelineMapperProvider) {
    this.timelineDaoProvider = timelineDaoProvider;
    this.timelineMapperProvider = timelineMapperProvider;
  }

  @Override
  public TimelineRepositoryImpl get() {
    return newInstance(timelineDaoProvider.get(), timelineMapperProvider.get());
  }

  public static TimelineRepositoryImpl_Factory create(
      javax.inject.Provider<TimelineDao> timelineDaoProvider,
      javax.inject.Provider<TimelineMapper> timelineMapperProvider) {
    return new TimelineRepositoryImpl_Factory(Providers.asDaggerProvider(timelineDaoProvider), Providers.asDaggerProvider(timelineMapperProvider));
  }

  public static TimelineRepositoryImpl_Factory create(Provider<TimelineDao> timelineDaoProvider,
      Provider<TimelineMapper> timelineMapperProvider) {
    return new TimelineRepositoryImpl_Factory(timelineDaoProvider, timelineMapperProvider);
  }

  public static TimelineRepositoryImpl newInstance(TimelineDao timelineDao,
      TimelineMapper timelineMapper) {
    return new TimelineRepositoryImpl(timelineDao, timelineMapper);
  }
}
