package com.prakriti.sahayak.di;

import aws.sdk.kotlin.services.bedrockruntime.BedrockRuntimeClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class NetworkModule_ProvideBedrockRuntimeClientFactory implements Factory<BedrockRuntimeClient> {
  @Override
  public BedrockRuntimeClient get() {
    return provideBedrockRuntimeClient();
  }

  public static NetworkModule_ProvideBedrockRuntimeClientFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static BedrockRuntimeClient provideBedrockRuntimeClient() {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideBedrockRuntimeClient());
  }

  private static final class InstanceHolder {
    static final NetworkModule_ProvideBedrockRuntimeClientFactory INSTANCE = new NetworkModule_ProvideBedrockRuntimeClientFactory();
  }
}
