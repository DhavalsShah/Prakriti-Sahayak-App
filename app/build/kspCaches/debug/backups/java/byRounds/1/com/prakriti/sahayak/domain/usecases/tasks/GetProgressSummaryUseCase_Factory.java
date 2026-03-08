package com.prakriti.sahayak.domain.usecases.tasks;

import com.prakriti.sahayak.data.progress.ProgressTracker;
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
public final class GetProgressSummaryUseCase_Factory implements Factory<GetProgressSummaryUseCase> {
  private final Provider<ProgressTracker> progressTrackerProvider;

  public GetProgressSummaryUseCase_Factory(Provider<ProgressTracker> progressTrackerProvider) {
    this.progressTrackerProvider = progressTrackerProvider;
  }

  @Override
  public GetProgressSummaryUseCase get() {
    return newInstance(progressTrackerProvider.get());
  }

  public static GetProgressSummaryUseCase_Factory create(
      javax.inject.Provider<ProgressTracker> progressTrackerProvider) {
    return new GetProgressSummaryUseCase_Factory(Providers.asDaggerProvider(progressTrackerProvider));
  }

  public static GetProgressSummaryUseCase_Factory create(
      Provider<ProgressTracker> progressTrackerProvider) {
    return new GetProgressSummaryUseCase_Factory(progressTrackerProvider);
  }

  public static GetProgressSummaryUseCase newInstance(ProgressTracker progressTracker) {
    return new GetProgressSummaryUseCase(progressTracker);
  }
}
