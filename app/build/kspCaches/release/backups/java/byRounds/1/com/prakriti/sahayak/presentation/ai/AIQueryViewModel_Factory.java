package com.prakriti.sahayak.presentation.ai;

import com.prakriti.sahayak.domain.usecases.ai.QueryBedrockUseCase;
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
public final class AIQueryViewModel_Factory implements Factory<AIQueryViewModel> {
  private final Provider<QueryBedrockUseCase> queryBedrockUseCaseProvider;

  public AIQueryViewModel_Factory(Provider<QueryBedrockUseCase> queryBedrockUseCaseProvider) {
    this.queryBedrockUseCaseProvider = queryBedrockUseCaseProvider;
  }

  @Override
  public AIQueryViewModel get() {
    return newInstance(queryBedrockUseCaseProvider.get());
  }

  public static AIQueryViewModel_Factory create(
      javax.inject.Provider<QueryBedrockUseCase> queryBedrockUseCaseProvider) {
    return new AIQueryViewModel_Factory(Providers.asDaggerProvider(queryBedrockUseCaseProvider));
  }

  public static AIQueryViewModel_Factory create(
      Provider<QueryBedrockUseCase> queryBedrockUseCaseProvider) {
    return new AIQueryViewModel_Factory(queryBedrockUseCaseProvider);
  }

  public static AIQueryViewModel newInstance(QueryBedrockUseCase queryBedrockUseCase) {
    return new AIQueryViewModel(queryBedrockUseCase);
  }
}
