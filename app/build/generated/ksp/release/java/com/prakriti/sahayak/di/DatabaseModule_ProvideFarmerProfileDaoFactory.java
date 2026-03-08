package com.prakriti.sahayak.di;

import com.prakriti.sahayak.data.local.database.AppDatabase;
import com.prakriti.sahayak.data.local.database.FarmerProfileDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideFarmerProfileDaoFactory implements Factory<FarmerProfileDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideFarmerProfileDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public FarmerProfileDao get() {
    return provideFarmerProfileDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideFarmerProfileDaoFactory create(
      javax.inject.Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideFarmerProfileDaoFactory(Providers.asDaggerProvider(databaseProvider));
  }

  public static DatabaseModule_ProvideFarmerProfileDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideFarmerProfileDaoFactory(databaseProvider);
  }

  public static FarmerProfileDao provideFarmerProfileDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideFarmerProfileDao(database));
  }
}
