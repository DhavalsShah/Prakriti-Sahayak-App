package com.prakriti.sahayak.data.remote.bedrock;

import aws.sdk.kotlin.services.bedrockruntime.BedrockRuntimeClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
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
public final class BedrockService_Factory implements Factory<BedrockService> {
  private final Provider<BedrockRuntimeClient> clientProvider;

  public BedrockService_Factory(Provider<BedrockRuntimeClient> clientProvider) {
    this.clientProvider = clientProvider;
  }

  @Override
  public BedrockService get() {
    return newInstance(clientProvider.get());
  }

  public static BedrockService_Factory create(
      javax.inject.Provider<BedrockRuntimeClient> clientProvider) {
    return new BedrockService_Factory(Providers.asDaggerProvider(clientProvider));
  }

  public static BedrockService_Factory create(Provider<BedrockRuntimeClient> clientProvider) {
    return new BedrockService_Factory(clientProvider);
  }

  public static BedrockService newInstance(BedrockRuntimeClient client) {
    return new BedrockService(client);
  }
}
