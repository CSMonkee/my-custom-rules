import javax.crypto.Cipher

fun ciphers() {
    // ruleid: kotlin-cipher-implicit-ecb-mode
    val a = Cipher.getInstance("AES")
    // ruleid: kotlin-cipher-implicit-ecb-mode
    val b = Cipher.getInstance("DESede", "BC")
    // ruleid: kotlin-cipher-implicit-ecb-mode
    encrypt(Cipher.getInstance("AES"))
    // ok: kotlin-cipher-implicit-ecb-mode
    val c = Cipher.getInstance("AES/GCM/NoPadding")
    // ok: kotlin-cipher-implicit-ecb-mode
    val d = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding")
    // ok: kotlin-cipher-implicit-ecb-mode
    val e = Cipher.getInstance(transformation)
}
