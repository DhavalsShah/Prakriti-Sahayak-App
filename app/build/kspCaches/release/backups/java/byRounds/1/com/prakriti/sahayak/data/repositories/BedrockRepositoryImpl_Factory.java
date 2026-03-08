package com.prakriti.sahayak.data.repositories;

import com.prakriti.sahayak.data.remote.bedrock.BedrockService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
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
public final class BedrockRepositoryImpl_Factory implements Factory<BedrockRepositoryImpl> {
  private final Provider<BedrockService> bedrockServiceProvider;

  public BedrockRepositoryImpl_Factory(Provider<BedrockService> bedrockServiceProvider) {
    this.bedrockServiceProvider = bedrockServiceProvider;
  }

  @Override
  public BedrockRepositoryImpl get() {
    return newInstance(bedrockServiceProvider.get());
  }

  public static BedrockRepositoryImpl_Factory create(
      javax.inject.Provider<BedrockService> bedrockServiceProvider) {
    return new BedrockRepositoryImpl_Factory(Providers.asDaggerProvider(bedrockServiceProvider));
  }

  public static BedrockRepositoryImpl_Factory create(
      Provider<BedrockService> bedrockServiceProvider) {
    return new BedrockRepositoryImpl_Factory(bedrockServiceProvider);
  }

  public static BedrockRepositoryImpl newInstance(BedrockService bedrockService) {
    return new BedrockRepositoryImpl(bedrockService);
  }
}
