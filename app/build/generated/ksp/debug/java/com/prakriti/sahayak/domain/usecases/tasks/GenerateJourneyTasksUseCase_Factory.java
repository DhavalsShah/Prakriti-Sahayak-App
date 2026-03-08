package com.prakriti.sahayak.domain.usecases.tasks;

import com.prakriti.sahayak.data.task.TaskGenerationEngine;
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
public final class GenerateJourneyTasksUseCase_Factory implements Factory<GenerateJourneyTasksUseCase> {
  private final Provider<TaskGenerationEngine> taskGenerationEngineProvider;

  private final Provider<TaskRepository> taskRepositoryProvider;

  public GenerateJourneyTasksUseCase_Factory(
      Provider<TaskGenerationEngine> taskGenerationEngineProvider,
      Provider<TaskRepository> taskRepositoryProvider) {
    this.taskGenerationEngineProvider = taskGenerationEngineProvider;
    this.taskRepositoryProvider = taskRepositoryProvider;
  }

  @Override
  public GenerateJourneyTasksUseCase get() {
    return newInstance(taskGenerationEngineProvider.get(), taskRepositoryProvider.get());
  }

  public static GenerateJourneyTasksUseCase_Factory create(
      javax.inject.Provider<TaskGenerationEngine> taskGenerationEngineProvider,
      javax.inject.Provider<TaskRepository> taskRepositoryProvider) {
    return new GenerateJourneyTasksUseCase_Factory(Providers.asDaggerProvider(taskGenerationEngineProvider), Providers.asDaggerProvider(taskRepositoryProvider));
  }

  public static GenerateJourneyTasksUseCase_Factory create(
      Provider<TaskGenerationEngine> taskGenerationEngineProvider,
      Provider<TaskRepository> taskRepositoryProvider) {
    return new GenerateJourneyTasksUseCase_Factory(taskGenerationEngineProvider, taskRepositoryProvider);
  }

  public static GenerateJourneyTasksUseCase newInstance(TaskGenerationEngine taskGenerationEngine,
      TaskRepository taskRepository) {
    return new GenerateJourneyTasksUseCase(taskGenerationEngine, taskRepository);
  }
}
