package com.prakriti.sahayak.data.mappers;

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
public final class DailyTaskMapper_Factory implements Factory<DailyTaskMapper> {
  @Override
  public DailyTaskMapper get() {
    return newInstance();
  }

  public static DailyTaskMapper_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static DailyTaskMapper newInstance() {
    return new DailyTaskMapper();
  }

  private static final class InstanceHolder {
    static final DailyTaskMapper_Factory INSTANCE = new DailyTaskMapper_Factory();
  }
}
