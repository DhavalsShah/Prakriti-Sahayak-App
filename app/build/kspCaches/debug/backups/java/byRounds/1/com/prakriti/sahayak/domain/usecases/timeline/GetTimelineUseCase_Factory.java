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
public final class GetTimelineUseCase_Factory implements Factory<GetTimelineUseCase> {
  private final Provider<TimelineRepository> repositoryProvider;

  public GetTimelineUseCase_Factory(Provider<TimelineRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetTimelineUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetTimelineUseCase_Factory create(
      javax.inject.Provider<TimelineRepository> repositoryProvider) {
    return new GetTimelineUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static GetTimelineUseCase_Factory create(Provider<TimelineRepository> repositoryProvider) {
    return new GetTimelineUseCase_Factory(repositoryProvider);
  }

  public static GetTimelineUseCase newInstance(TimelineRepository repository) {
    return new GetTimelineUseCase(repository);
  }
}
