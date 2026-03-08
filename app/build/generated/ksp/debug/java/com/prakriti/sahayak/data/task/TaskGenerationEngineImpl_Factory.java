package com.prakriti.sahayak.data.task;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class TaskGenerationEngineImpl_Factory implements Factory<TaskGenerationEngineImpl> {
  @Override
  public TaskGenerationEngineImpl get() {
    return newInstance();
  }

  public static TaskGenerationEngineImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static TaskGenerationEngineImpl newInstance() {
    return new TaskGenerationEngineImpl();
  }

  private static final class InstanceHolder {
    static final TaskGenerationEngineImpl_Factory INSTANCE = new TaskGenerationEngineImpl_Factory();
  }
}
