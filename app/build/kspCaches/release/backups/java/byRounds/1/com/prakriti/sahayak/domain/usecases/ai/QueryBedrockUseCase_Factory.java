package com.prakriti.sahayak.domain.usecases.ai;

import com.prakriti.sahayak.domain.repositories.BedrockRepository;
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
public final class QueryBedrockUseCase_Factory implements Factory<QueryBedrockUseCase> {
  private final Provider<BedrockRepository> repositoryProvider;

  public QueryBedrockUseCase_Factory(Provider<BedrockRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public QueryBedrockUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static QueryBedrockUseCase_Factory create(
      javax.inject.Provider<BedrockRepository> repositoryProvider) {
    return new QueryBedrockUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static QueryBedrockUseCase_Factory create(Provider<BedrockRepository> repositoryProvider) {
    return new QueryBedrockUseCase_Factory(repositoryProvider);
  }

  public static QueryBedrockUseCase newInstance(BedrockRepository repository) {
    return new QueryBedrockUseCase(repository);
  }
}
