import android.util.Log
import org.slf4j.LoggerFactory
import timber.log.Timber

class LoginViewModel {
    private val logger = LoggerFactory.getLogger(LoginViewModel::class.java)

    fun login(username: String, password: String, user: User, card: Card, accessToken: String) {
        // ruleid: kotlin-log-sensitive-data
        Log.d(TAG, "login $username / $password")
        // ruleid: kotlin-log-sensitive-data
        Log.i(TAG, "card=" + card.cardNumber)
        // ruleid: kotlin-log-sensitive-data
        Timber.d("token %s", accessToken)
        // ruleid: kotlin-log-sensitive-data
        logger.info("Transfer from {}", user.iban)
        // ruleid: kotlin-log-sensitive-data
        Log.e(TAG, "pin ${user.pin} rejected")
        // ruleid: kotlin-log-sensitive-data
        println("refresh=${user.refreshToken}")

        // ok: kotlin-log-sensitive-data
        Log.d(TAG, "login $username")
        // ok: kotlin-log-sensitive-data
        Log.d(TAG, "password rejected")
        // ok: kotlin-log-sensitive-data
        Log.d(TAG, "iban ${mask(user.iban)}")
        // ok: kotlin-log-sensitive-data
        Log.d(TAG, "has pin: ${user.hasPin}")
        // ok: kotlin-log-sensitive-data
        Log.d(TAG, "token length ${accessToken.length}")
        // ok: kotlin-log-sensitive-data
        logger.info("iban {}", user.iban.takeLast(4))
        // ok: kotlin-log-sensitive-data
        Log.d(TAG, "mapping=$mapping spin=$spin")
        // ok: kotlin-log-sensitive-data
        cache.put(KEY, password)
    }
}

fun presence(pin: String?, e: Exception, rejectedPin: Throwable) {
    // ok: kotlin-log-sensitive-data
    Log.v(TAG, "hasPin=${pin != null}")
    // ok: kotlin-log-sensitive-data
    Log.w(TAG, "Submitted PIN was rejected", rejectedPin)
}
