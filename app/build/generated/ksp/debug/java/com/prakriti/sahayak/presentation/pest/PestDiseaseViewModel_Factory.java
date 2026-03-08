package com.prakriti.sahayak.presentation.pest;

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
public final class PestDiseaseViewModel_Factory implements Factory<PestDiseaseViewModel> {
  private final Provider<BedrockRepository> bedrockRepositoryProvider;

  public PestDiseaseViewModel_Factory(Provider<BedrockRepository> bedrockRepositoryProvider) {
    this.bedrockRepositoryProvider = bedrockRepositoryProvider;
  }

  @Override
  public PestDiseaseViewModel get() {
    return newInstance(bedrockRepositoryProvider.get());
  }

  public static PestDiseaseViewModel_Factory create(
      javax.inject.Provider<BedrockRepository> bedrockRepositoryProvider) {
    return new PestDiseaseViewModel_Factory(Providers.asDaggerProvider(bedrockRepositoryProvider));
  }

  public static PestDiseaseViewModel_Factory create(
      Provider<BedrockRepository> bedrockRepositoryProvider) {
    return new PestDiseaseViewModel_Factory(bedrockRepositoryProvider);
  }

  public static PestDiseaseViewModel newInstance(BedrockRepository bedrockRepository) {
    return new PestDiseaseViewModel(bedrockRepository);
  }
}
