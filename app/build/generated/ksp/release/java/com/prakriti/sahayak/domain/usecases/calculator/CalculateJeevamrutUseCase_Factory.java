package com.prakriti.sahayak.domain.usecases.calculator;

import com.prakriti.sahayak.domain.repositories.CalculatorRepository;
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
public final class CalculateJeevamrutUseCase_Factory implements Factory<CalculateJeevamrutUseCase> {
  private final Provider<CalculatorRepository> repositoryProvider;

  public CalculateJeevamrutUseCase_Factory(Provider<CalculatorRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CalculateJeevamrutUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static CalculateJeevamrutUseCase_Factory create(
      javax.inject.Provider<CalculatorRepository> repositoryProvider) {
    return new CalculateJeevamrutUseCase_Factory(Providers.asDaggerProvider(repositoryProvider));
  }

  public static CalculateJeevamrutUseCase_Factory create(
      Provider<CalculatorRepository> repositoryProvider) {
    return new CalculateJeevamrutUseCase_Factory(repositoryProvider);
  }

  public static CalculateJeevamrutUseCase newInstance(CalculatorRepository repository) {
    return new CalculateJeevamrutUseCase(repository);
  }
}
