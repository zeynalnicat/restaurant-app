import com.yourapp.core.data.network.NetworkException
import kotlinx.coroutines.CancellationException
import org.apache.http.conn.ConnectTimeoutException
import java.io.IOException
import java.net.SocketTimeoutException

// still some exceptions are missing, will be extended after implementing Ktor client

abstract class BaseRepository {

    protected suspend fun <T> safeCall(block: suspend () -> T): T {
        try {
            return block()
        } catch (e: CancellationException) {
            throw e
        } catch (e: NetworkException.SerializationException) {
            throw NetworkException.SerializationException(cause = e)
        } catch (e: SocketTimeoutException) {
            throw NetworkException.TimeoutException(
                timeoutType = NetworkException.TimeoutException.TimeoutType.SOCKET,
                cause = e
            )
        } catch (e: ConnectTimeoutException) {
            throw NetworkException.TimeoutException(
                timeoutType = NetworkException.TimeoutException.TimeoutType.CONNECT,
                cause = e
            )
        } catch (e: IOException) {
            throw NetworkException.NoInternetException(cause = e)
        } catch (e: Exception) {
            throw NetworkException.UnknownException(cause = e)
        }
    }
}

