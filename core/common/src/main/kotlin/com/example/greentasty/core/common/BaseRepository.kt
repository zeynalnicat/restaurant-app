package com.example.greentasty.core.common

import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException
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
        } catch (e: SerializationException) {

            throw AppException.SerializationException(cause = e)
        } catch (e: SocketTimeoutException) {

            throw AppException.TimeoutException(
                timeoutType = AppException.TimeoutException.TimeoutType.SOCKET,
                cause = e
            )
        }

        catch (e: ConnectTimeoutException) {

            throw AppException.TimeoutException(
                timeoutType = AppException.TimeoutException.TimeoutType.CONNECT,
                cause = e
            )
        } catch (e: IOException) {

            e.printStackTrace()
            throw AppException.NoInternetException(cause = e)
        } catch (e: Exception) {
            throw AppException.UnknownException(cause = e)
        }
    }
}

