package com.prakriti.sahayak.domain.usecases.tasks;

import com.prakriti.sahayak.data.progress.ProgressTracker;
import com.prakriti.sahayak.domain.repositories.TaskRepository;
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
public final class CompleteTaskUseCase_Factory implements Factory<CompleteTaskUseCase> {
  private final Provider<TaskRepository> taskRepositoryProvider;

  private final Provider<ProgressTracker> progressTrackerProvider;

  public CompleteTaskUseCase_Factory(Provider<TaskRepository> taskRepositoryProvider,
      Provider<ProgressTracker> progressTrackerProvider) {
    this.taskRepositoryProvider = taskRepositoryProvider;
    this.progressTrackerProvider = progressTrackerProvider;
  }

  @Override
  public CompleteTaskUseCase get() {
    return newInstance(taskRepositoryProvider.get(), progressTrackerProvider.get());
  }

  public static CompleteTaskUseCase_Factory create(
      javax.inject.Provider<TaskRepository> taskRepositoryProvider,
      javax.inject.Provider<ProgressTracker> progressTrackerProvider) {
    return new CompleteTaskUseCase_Factory(Providers.asDaggerProvider(taskRepositoryProvider), Providers.asDaggerProvider(progressTrackerProvider));
  }

  public static CompleteTaskUseCase_Factory create(Provider<TaskRepository> taskRepositoryProvider,
      Provider<ProgressTracker> progressTrackerProvider) {
    return new CompleteTaskUseCase_Factory(taskRepositoryProvider, progressTrackerProvider);
  }

  public static CompleteTaskUseCase newInstance(TaskRepository taskRepository,
      ProgressTracker progressTracker) {
    return new CompleteTaskUseCase(taskRepository, progressTracker);
  }
}
