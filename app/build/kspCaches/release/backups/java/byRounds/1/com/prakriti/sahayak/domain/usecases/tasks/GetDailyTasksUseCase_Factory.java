package com.prakriti.sahayak.domain.usecases.tasks;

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
public final class GetDailyTasksUseCase_Factory implements Factory<GetDailyTasksUseCase> {
  private final Provider<TaskRepository> taskRepositoryProvider;

  public GetDailyTasksUseCase_Factory(Provider<TaskRepository> taskRepositoryProvider) {
    this.taskRepositoryProvider = taskRepositoryProvider;
  }

  @Override
  public GetDailyTasksUseCase get() {
    return newInstance(taskRepositoryProvider.get());
  }

  public static GetDailyTasksUseCase_Factory create(
      javax.inject.Provider<TaskRepository> taskRepositoryProvider) {
    return new GetDailyTasksUseCase_Factory(Providers.asDaggerProvider(taskRepositoryProvider));
  }

  public static GetDailyTasksUseCase_Factory create(
      Provider<TaskRepository> taskRepositoryProvider) {
    return new GetDailyTasksUseCase_Factory(taskRepositoryProvider);
  }

  public static GetDailyTasksUseCase newInstance(TaskRepository taskRepository) {
    return new GetDailyTasksUseCase(taskRepository);
  }
}
