package com.prakriti.sahayak.di

import aws.sdk.kotlin.services.bedrockruntime.BedrockRuntimeClient
import aws.smithy.kotlin.runtime.auth.awscredentials.Credentials
import aws.smithy.kotlin.runtime.auth.awscredentials.CredentialsProvider
import aws.smithy.kotlin.runtime.client.ProtocolRequestInterceptorContext
import aws.smithy.kotlin.runtime.http.interceptors.HttpInterceptor
import aws.smithy.kotlin.runtime.http.request.HttpRequest
import com.prakriti.sahayak.BuildConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for providing network-related dependencies
 * 
 * This module provides AWS Bedrock Runtime Client with Bearer Token authentication.
 * Credentials are loaded from BuildConfig (which reads from local.properties).
 */
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    
    @Provides
    @Singleton
    fun provideBedrockRuntimeClient(): BedrockRuntimeClient {
        val bearerToken = BuildConfig.BEDROCK_BEARER_TOKEN
        val region = BuildConfig.AWS_REGION
        
        return BedrockRuntimeClient {
            this.region = region
            
            // Disable AWS signature authentication since we're using Bearer Token
            credentialsProvider = object : CredentialsProvider {
                override suspend fun resolve(attributes: aws.smithy.kotlin.runtime.collections.Attributes): Credentials {
                    // Return empty credentials to bypass IAM signing
                    return Credentials(
                        accessKeyId = "",
                        secretAccessKey = ""
                    )
                }
            }
            
            // Add HTTP interceptor to replace Authorization header with Bearer Token
            interceptors.add(object : HttpInterceptor {
                override suspend fun modifyBeforeTransmit(
                    context: ProtocolRequestInterceptorContext<Any, HttpRequest>
                ): HttpRequest {
                    val request = context.protocolRequest
                    
                    // Remove any existing Authorization header and add Bearer token
                    val newHeaders = aws.smithy.kotlin.runtime.http.Headers {
                        // Copy all headers except Authorization
                        request.headers.entries().forEach { (key, values) ->
                            if (key.lowercase() != "authorization") {
                                values.forEach { value ->
                                    append(key, value)
                                }
                            }
                        }
                        // Add our Bearer token
                        append("Authorization", "Bearer $bearerToken")
                    }
                    
                    return HttpRequest(
                        method = request.method,
                        url = request.url,
                        headers = newHeaders,
                        body = request.body
                    )
                }
            })
        }
    }
}
