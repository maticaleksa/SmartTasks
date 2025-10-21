package com.example.network_commons.di


import android.annotation.SuppressLint
import com.example.network_commons.BuildConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import java.security.SecureRandom
import java.security.cert.X509Certificate
import javax.inject.Qualifier
import javax.inject.Singleton
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

@Qualifier
annotation class ApiBaseUrl

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    @ApiBaseUrl
    fun provideBaseUrl(): String = "https://demo4779416.mockable.io/"

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        explicitNulls = false
        encodeDefaults = true
    }


    @Provides
    @Singleton
    fun provideHttpClient(
        json: Json,
        @ApiBaseUrl baseUrl: String
    ): HttpClient = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(json)
        }

        install(HttpTimeout) {
            requestTimeoutMillis = 30_000
            connectTimeoutMillis = 30_000
        }
        install(Logging) {
            level = LogLevel.INFO
        }
        engine {
            config {
                if (BuildConfig.DEBUG) {
                    acceptAllCertsDebug()
                }
            }
        }
        defaultRequest {
            url {
                if (host.isEmpty()) {
                    protocol = URLProtocol.HTTPS
                    host = baseUrl.removePrefix("https://").removePrefix("http://")
                }
            }
            contentType(ContentType.Application.Json)
            headers.append("Accept", "application/json")
        }
    }
}

internal fun OkHttpClient.Builder.acceptAllCertsDebug(): OkHttpClient.Builder {
    val trustAll =
        @SuppressLint("CustomX509TrustManager")
        object : X509TrustManager {
            @SuppressLint("TrustAllX509TrustManager")
            override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {
            }

            @SuppressLint("TrustAllX509TrustManager")
            override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {
            }

            override fun getAcceptedIssuers(): Array<X509Certificate> = emptyArray()
        }
    val ssl = SSLContext.getInstance("TLS")
    ssl.init(null, arrayOf<TrustManager>(trustAll), SecureRandom())
    sslSocketFactory(ssl.socketFactory, trustAll)
    hostnameVerifier { _, _ -> true }
    return this
}
