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
public final class AIInsightMapper_Factory implements Factory<AIInsightMapper> {
  @Override
  public AIInsightMapper get() {
    return newInstance();
  }

  public static AIInsightMapper_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static AIInsightMapper newInstance() {
    return new AIInsightMapper();
  }

  private static final class InstanceHolder {
    static final AIInsightMapper_Factory INSTANCE = new AIInsightMapper_Factory();
  }
}
