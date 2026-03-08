package com.prakriti.sahayak.presentation.calculator;

import com.prakriti.sahayak.domain.usecases.calculator.CalculateJeevamrutUseCase;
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
public final class CalculatorViewModel_Factory implements Factory<CalculatorViewModel> {
  private final Provider<CalculateJeevamrutUseCase> calculateJeevamrutUseCaseProvider;

  public CalculatorViewModel_Factory(
      Provider<CalculateJeevamrutUseCase> calculateJeevamrutUseCaseProvider) {
    this.calculateJeevamrutUseCaseProvider = calculateJeevamrutUseCaseProvider;
  }

  @Override
  public CalculatorViewModel get() {
    return newInstance(calculateJeevamrutUseCaseProvider.get());
  }

  public static CalculatorViewModel_Factory create(
      javax.inject.Provider<CalculateJeevamrutUseCase> calculateJeevamrutUseCaseProvider) {
    return new CalculatorViewModel_Factory(Providers.asDaggerProvider(calculateJeevamrutUseCaseProvider));
  }

  public static CalculatorViewModel_Factory create(
      Provider<CalculateJeevamrutUseCase> calculateJeevamrutUseCaseProvider) {
    return new CalculatorViewModel_Factory(calculateJeevamrutUseCaseProvider);
  }

  public static CalculatorViewModel newInstance(
      CalculateJeevamrutUseCase calculateJeevamrutUseCase) {
    return new CalculatorViewModel(calculateJeevamrutUseCase);
  }
}
