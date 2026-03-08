package com.prakriti.sahayak.di;

import android.content.Context;
import com.prakriti.sahayak.data.local.json.RecipeFormulaProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class UseCaseModule_ProvideRecipeFormulaProviderFactory implements Factory<RecipeFormulaProvider> {
  private final Provider<Context> contextProvider;

  public UseCaseModule_ProvideRecipeFormulaProviderFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public RecipeFormulaProvider get() {
    return provideRecipeFormulaProvider(contextProvider.get());
  }

  public static UseCaseModule_ProvideRecipeFormulaProviderFactory create(
      javax.inject.Provider<Context> contextProvider) {
    return new UseCaseModule_ProvideRecipeFormulaProviderFactory(Providers.asDaggerProvider(contextProvider));
  }

  public static UseCaseModule_ProvideRecipeFormulaProviderFactory create(
      Provider<Context> contextProvider) {
    return new UseCaseModule_ProvideRecipeFormulaProviderFactory(contextProvider);
  }

  public static RecipeFormulaProvider provideRecipeFormulaProvider(Context context) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideRecipeFormulaProvider(context));
  }
}
