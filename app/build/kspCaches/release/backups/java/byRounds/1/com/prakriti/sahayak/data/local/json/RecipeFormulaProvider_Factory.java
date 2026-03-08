package com.prakriti.sahayak.data.local.json;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class RecipeFormulaProvider_Factory implements Factory<RecipeFormulaProvider> {
  private final Provider<Context> contextProvider;

  public RecipeFormulaProvider_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public RecipeFormulaProvider get() {
    return newInstance(contextProvider.get());
  }

  public static RecipeFormulaProvider_Factory create(
      javax.inject.Provider<Context> contextProvider) {
    return new RecipeFormulaProvider_Factory(Providers.asDaggerProvider(contextProvider));
  }

  public static RecipeFormulaProvider_Factory create(Provider<Context> contextProvider) {
    return new RecipeFormulaProvider_Factory(contextProvider);
  }

  public static RecipeFormulaProvider newInstance(Context context) {
    return new RecipeFormulaProvider(context);
  }
}
