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
public final class FarmerProgressMapper_Factory implements Factory<FarmerProgressMapper> {
  @Override
  public FarmerProgressMapper get() {
    return newInstance();
  }

  public static FarmerProgressMapper_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FarmerProgressMapper newInstance() {
    return new FarmerProgressMapper();
  }

  private static final class InstanceHolder {
    static final FarmerProgressMapper_Factory INSTANCE = new FarmerProgressMapper_Factory();
  }
}
