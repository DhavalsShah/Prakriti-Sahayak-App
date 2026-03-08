package com.prakriti.sahayak.presentation.timeline;

import com.prakriti.sahayak.domain.usecases.timeline.GetTimelineUseCase;
import com.prakriti.sahayak.domain.usecases.timeline.UpdateTimelineUseCase;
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
public final class TimelineViewModel_Factory implements Factory<TimelineViewModel> {
  private final Provider<GetTimelineUseCase> getTimelineUseCaseProvider;

  private final Provider<UpdateTimelineUseCase> updateTimelineUseCaseProvider;

  public TimelineViewModel_Factory(Provider<GetTimelineUseCase> getTimelineUseCaseProvider,
      Provider<UpdateTimelineUseCase> updateTimelineUseCaseProvider) {
    this.getTimelineUseCaseProvider = getTimelineUseCaseProvider;
    this.updateTimelineUseCaseProvider = updateTimelineUseCaseProvider;
  }

  @Override
  public TimelineViewModel get() {
    return newInstance(getTimelineUseCaseProvider.get(), updateTimelineUseCaseProvider.get());
  }

  public static TimelineViewModel_Factory create(
      javax.inject.Provider<GetTimelineUseCase> getTimelineUseCaseProvider,
      javax.inject.Provider<UpdateTimelineUseCase> updateTimelineUseCaseProvider) {
    return new TimelineViewModel_Factory(Providers.asDaggerProvider(getTimelineUseCaseProvider), Providers.asDaggerProvider(updateTimelineUseCaseProvider));
  }

  public static TimelineViewModel_Factory create(
      Provider<GetTimelineUseCase> getTimelineUseCaseProvider,
      Provider<UpdateTimelineUseCase> updateTimelineUseCaseProvider) {
    return new TimelineViewModel_Factory(getTimelineUseCaseProvider, updateTimelineUseCaseProvider);
  }

  public static TimelineViewModel newInstance(GetTimelineUseCase getTimelineUseCase,
      UpdateTimelineUseCase updateTimelineUseCase) {
    return new TimelineViewModel(getTimelineUseCase, updateTimelineUseCase);
  }
}
