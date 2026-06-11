import android.util.Log
import io.ktor.client.*
import io.ktor.client.plugins.logging.* import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import constants.ApiConstants
import com.example.greentasty.core.network.BuildConfig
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