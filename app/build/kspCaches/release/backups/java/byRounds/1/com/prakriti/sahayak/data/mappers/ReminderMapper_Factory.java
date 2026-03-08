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
public final class ReminderMapper_Factory implements Factory<ReminderMapper> {
  @Override
  public ReminderMapper get() {
    return newInstance();
  }

  public static ReminderMapper_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ReminderMapper newInstance() {
    return new ReminderMapper();
  }

  private static final class InstanceHolder {
    static final ReminderMapper_Factory INSTANCE = new ReminderMapper_Factory();
  }
}
