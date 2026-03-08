package com.prakriti.sahayak.domain.usecases.timeline;

import com.prakriti.sahayak.domain.repositories.TimelineRepository;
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
public final class UpdateTimelineUseCase_Factory implements Factory<UpdateTimelineUseCase> {
  private final Provider<TimelineRepository> repositoryProvider;

  public UpdateTimelineUseCase_Factory(Provider<TimelineRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public UpdateTimelineUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static UpdateTimelineUseCase_Factory create(
      javax.inject.Provider<TimelineRepository> repositoryProvider) {
    return new UpdateTimelineUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static UpdateTimelineUseCase_Factory create(
      Provider<TimelineRepository> repositoryProvider) {
    return new UpdateTimelineUseCase_Factory(repositoryProvider);
  }

  public static UpdateTimelineUseCase newInstance(TimelineRepository repository) {
    return new UpdateTimelineUseCase(repository);
  }
}
