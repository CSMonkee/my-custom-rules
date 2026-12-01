import java.security.SecureRandom
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.IvParameterSpec

fun ivs(secret: String) {
    // ruleid: kotlin-crypto-static-iv
    val a = IvParameterSpec(ByteArray(16))
    // ruleid: kotlin-crypto-static-iv
    val b = IvParameterSpec(byteArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16))
    // ruleid: kotlin-crypto-static-iv
    val c = IvParameterSpec("0123456789abcdef".toByteArray())
    // ruleid: kotlin-crypto-static-iv
    val d = GCMParameterSpec(128, ByteArray(12))

    val zero = ByteArray(12)
    // ruleid: kotlin-crypto-static-iv
    val e = GCMParameterSpec(128, zero)

    val iv = ByteArray(12)
    SecureRandom().nextBytes(iv)
    // ok: kotlin-crypto-static-iv
    val f = GCMParameterSpec(128, iv)

    // ok: kotlin-crypto-static-iv
    val g = IvParameterSpec(cipher.iv)
    // ok: kotlin-crypto-static-iv
    val h = GCMParameterSpec(128, storedIv)
}

fun counterIv(key: ByteArray, offset: Long) {
    val iv = ByteArray(16)
    Conversions.longTo4ByteArray(iv, 12, offset / 16)
    // ok: kotlin-crypto-static-iv
    val spec = IvParameterSpec(iv)
}
