package com.prakriti.sahayak.di

import android.content.Context
import com.prakriti.sahayak.data.remote.speech.SpeechRecognitionService
import com.prakriti.sahayak.data.remote.speech.TextToSpeechService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for providing speech-related services.
 * Provides SpeechRecognitionService and TextToSpeechService as singletons.
 */
@Module
@InstallIn(SingletonComponent::class)
object SpeechModule {
    
    @Provides
    @Singleton
    fun provideSpeechRecognitionService(
        @ApplicationContext context: Context
    ): SpeechRecognitionService {
        return SpeechRecognitionService(context)
    }
    
    @Provides
    @Singleton
    fun provideTextToSpeechService(
        @ApplicationContext context: Context
    ): TextToSpeechService {
        return TextToSpeechService(context)
    }
}
