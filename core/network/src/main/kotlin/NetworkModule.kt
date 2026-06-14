import android.util.Log
import com.example.greentasty.core.database.TokenStorage
import com.example.greentasty.core.network.BuildConfig
import constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single


@ComponentScan("com.example.greentasty.core.network")
@Module
class NetworkModule {

    @Single
    fun provideHttpClient(): HttpClient {
        return HttpClient {
            expectSuccess = true  //caughts 4xx,5xx
            install(ContentNegotiation) {
                json(
                    Json {
                        prettyPrint = true
                        isLenient = true
                        ignoreUnknownKeys = true
                    }
                )
            }

            install(HttpTimeout) {
                requestTimeoutMillis = 15000
                connectTimeoutMillis = 15000
            }

            install(Logging) {
                level = if (BuildConfig.DEBUG) LogLevel.ALL else LogLevel.INFO // respect privacy
                logger = object: Logger {
                    override fun log(message: String) {
                        Log.d("Ktor", message)
                    }
                }
            }

           install(DefaultRequest) {
                contentType(ContentType.Application.Json)
                url {
                    protocol = URLProtocol.HTTPS
                    host = ApiConstants.HOST
                }
            }
        }
    }
}