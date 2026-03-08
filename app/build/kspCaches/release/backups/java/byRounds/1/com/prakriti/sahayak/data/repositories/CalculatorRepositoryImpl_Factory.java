package com.prakriti.sahayak.data.repositories;

import com.prakriti.sahayak.data.local.database.CalculationDao;
import com.prakriti.sahayak.data.local.json.RecipeFormulaProvider;
import com.prakriti.sahayak.data.mappers.CalculationMapper;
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
public final class CalculatorRepositoryImpl_Factory implements Factory<CalculatorRepositoryImpl> {
  private final Provider<CalculationDao> calculationDaoProvider;

  private final Provider<RecipeFormulaProvider> recipeFormulaProvider;

  private final Provider<CalculationMapper> calculationMapperProvider;

  public CalculatorRepositoryImpl_Factory(Provider<CalculationDao> calculationDaoProvider,
      Provider<RecipeFormulaProvider> recipeFormulaProvider,
      Provider<CalculationMapper> calculationMapperProvider) {
    this.calculationDaoProvider = calculationDaoProvider;
    this.recipeFormulaProvider = recipeFormulaProvider;
    this.calculationMapperProvider = calculationMapperProvider;
  }

  @Override
  public CalculatorRepositoryImpl get() {
    return newInstance(calculationDaoProvider.get(), recipeFormulaProvider.get(), calculationMapperProvider.get());
  }

  public static CalculatorRepositoryImpl_Factory create(
      javax.inject.Provider<CalculationDao> calculationDaoProvider,
      javax.inject.Provider<RecipeFormulaProvider> recipeFormulaProvider,
      javax.inject.Provider<CalculationMapper> calculationMapperProvider) {
    return new CalculatorRepositoryImpl_Factory(Providers.asDaggerProvider(calculationDaoProvider), Providers.asDaggerProvider(recipeFormulaProvider), Providers.asDaggerProvider(calculationMapperProvider));
  }

  public static CalculatorRepositoryImpl_Factory create(
      Provider<CalculationDao> calculationDaoProvider,
      Provider<RecipeFormulaProvider> recipeFormulaProvider,
      Provider<CalculationMapper> calculationMapperProvider) {
    return new CalculatorRepositoryImpl_Factory(calculationDaoProvider, recipeFormulaProvider, calculationMapperProvider);
  }

  public static CalculatorRepositoryImpl newInstance(CalculationDao calculationDao,
      RecipeFormulaProvider recipeFormulaProvider, CalculationMapper calculationMapper) {
    return new CalculatorRepositoryImpl(calculationDao, recipeFormulaProvider, calculationMapper);
  }
}
