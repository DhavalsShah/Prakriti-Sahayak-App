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
public final class FarmerProfileMapper_Factory implements Factory<FarmerProfileMapper> {
  @Override
  public FarmerProfileMapper get() {
    return newInstance();
  }

  public static FarmerProfileMapper_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FarmerProfileMapper newInstance() {
    return new FarmerProfileMapper();
  }

  private static final class InstanceHolder {
    static final FarmerProfileMapper_Factory INSTANCE = new FarmerProfileMapper_Factory();
  }
}
