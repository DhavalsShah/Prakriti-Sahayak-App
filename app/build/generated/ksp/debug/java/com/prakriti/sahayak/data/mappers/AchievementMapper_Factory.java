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
public final class AchievementMapper_Factory implements Factory<AchievementMapper> {
  @Override
  public AchievementMapper get() {
    return newInstance();
  }

  public static AchievementMapper_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static AchievementMapper newInstance() {
    return new AchievementMapper();
  }

  private static final class InstanceHolder {
    static final AchievementMapper_Factory INSTANCE = new AchievementMapper_Factory();
  }
}
