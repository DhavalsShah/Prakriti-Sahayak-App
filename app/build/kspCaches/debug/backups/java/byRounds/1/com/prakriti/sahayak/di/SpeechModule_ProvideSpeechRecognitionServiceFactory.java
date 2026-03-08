package com.prakriti.sahayak.di;

import android.content.Context;
import com.prakriti.sahayak.data.remote.speech.SpeechRecognitionService;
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
public final class SpeechModule_ProvideSpeechRecognitionServiceFactory implements Factory<SpeechRecognitionService> {
  private final Provider<Context> contextProvider;

  public SpeechModule_ProvideSpeechRecognitionServiceFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SpeechRecognitionService get() {
    return provideSpeechRecognitionService(contextProvider.get());
  }

  public static SpeechModule_ProvideSpeechRecognitionServiceFactory create(
      javax.inject.Provider<Context> contextProvider) {
    return new SpeechModule_ProvideSpeechRecognitionServiceFactory(Providers.asDaggerProvider(contextProvider));
  }

  public static SpeechModule_ProvideSpeechRecognitionServiceFactory create(
      Provider<Context> contextProvider) {
    return new SpeechModule_ProvideSpeechRecognitionServiceFactory(contextProvider);
  }

  public static SpeechRecognitionService provideSpeechRecognitionService(Context context) {
    return Preconditions.checkNotNullFromProvides(SpeechModule.INSTANCE.provideSpeechRecognitionService(context));
  }
}
