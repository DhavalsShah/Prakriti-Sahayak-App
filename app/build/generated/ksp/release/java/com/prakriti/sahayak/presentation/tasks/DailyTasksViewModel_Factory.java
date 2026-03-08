package com.prakriti.sahayak.presentation.tasks;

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
public final class DailyTasksViewModel_Factory implements Factory<DailyTasksViewModel> {
  @Override
  public DailyTasksViewModel get() {
    return newInstance();
  }

  public static DailyTasksViewModel_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static DailyTasksViewModel newInstance() {
    return new DailyTasksViewModel();
  }

  private static final class InstanceHolder {
    static final DailyTasksViewModel_Factory INSTANCE = new DailyTasksViewModel_Factory();
  }
}
