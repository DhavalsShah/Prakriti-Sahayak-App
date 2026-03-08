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
public final class TimelineMapper_Factory implements Factory<TimelineMapper> {
  @Override
  public TimelineMapper get() {
    return newInstance();
  }

  public static TimelineMapper_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static TimelineMapper newInstance() {
    return new TimelineMapper();
  }

  private static final class InstanceHolder {
    static final TimelineMapper_Factory INSTANCE = new TimelineMapper_Factory();
  }
}
