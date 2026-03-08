package com.prakriti.sahayak;

import com.prakriti.sahayak.data.remote.speech.SpeechRecognitionService;
import com.prakriti.sahayak.data.remote.speech.TextToSpeechService;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;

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
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
  private final Provider<SpeechRecognitionService> speechRecognitionServiceProvider;

  private final Provider<TextToSpeechService> textToSpeechServiceProvider;

  public MainActivity_MembersInjector(
      Provider<SpeechRecognitionService> speechRecognitionServiceProvider,
      Provider<TextToSpeechService> textToSpeechServiceProvider) {
    this.speechRecognitionServiceProvider = speechRecognitionServiceProvider;
    this.textToSpeechServiceProvider = textToSpeechServiceProvider;
  }

  public static MembersInjector<MainActivity> create(
      Provider<SpeechRecognitionService> speechRecognitionServiceProvider,
      Provider<TextToSpeechService> textToSpeechServiceProvider) {
    return new MainActivity_MembersInjector(speechRecognitionServiceProvider, textToSpeechServiceProvider);
  }

  public static MembersInjector<MainActivity> create(
      javax.inject.Provider<SpeechRecognitionService> speechRecognitionServiceProvider,
      javax.inject.Provider<TextToSpeechService> textToSpeechServiceProvider) {
    return new MainActivity_MembersInjector(Providers.asDaggerProvider(speechRecognitionServiceProvider), Providers.asDaggerProvider(textToSpeechServiceProvider));
  }

  @Override
  public void injectMembers(MainActivity instance) {
    injectSpeechRecognitionService(instance, speechRecognitionServiceProvider.get());
    injectTextToSpeechService(instance, textToSpeechServiceProvider.get());
  }

  @InjectedFieldSignature("com.prakriti.sahayak.MainActivity.speechRecognitionService")
  public static void injectSpeechRecognitionService(MainActivity instance,
      SpeechRecognitionService speechRecognitionService) {
    instance.speechRecognitionService = speechRecognitionService;
  }

  @InjectedFieldSignature("com.prakriti.sahayak.MainActivity.textToSpeechService")
  public static void injectTextToSpeechService(MainActivity instance,
      TextToSpeechService textToSpeechService) {
    instance.textToSpeechService = textToSpeechService;
  }
}
