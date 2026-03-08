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
public final class CalculationMapper_Factory implements Factory<CalculationMapper> {
  @Override
  public CalculationMapper get() {
    return newInstance();
  }

  public static CalculationMapper_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CalculationMapper newInstance() {
    return new CalculationMapper();
  }

  private static final class InstanceHolder {
    static final CalculationMapper_Factory INSTANCE = new CalculationMapper_Factory();
  }
}
