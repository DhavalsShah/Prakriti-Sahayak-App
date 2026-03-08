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
public final class ProgressMapper_Factory implements Factory<ProgressMapper> {
  @Override
  public ProgressMapper get() {
    return newInstance();
  }

  public static ProgressMapper_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ProgressMapper newInstance() {
    return new ProgressMapper();
  }

  private static final class InstanceHolder {
    static final ProgressMapper_Factory INSTANCE = new ProgressMapper_Factory();
  }
}
