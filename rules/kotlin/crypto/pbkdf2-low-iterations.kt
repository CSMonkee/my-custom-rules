import javax.crypto.spec.PBEKeySpec

private const val ITERATIONS = 1000
private const val STRONG_ITERATIONS = 600_000

fun derive(pw: CharArray, salt: ByteArray, iterations: Int) {
    // ruleid: kotlin-pbkdf2-low-iteration-count
    val a = PBEKeySpec(pw, salt, 10000, 256)
    // ruleid: kotlin-pbkdf2-low-iteration-count
    val b = PBEKeySpec(pw, salt, ITERATIONS, 256)
    // ok: kotlin-pbkdf2-low-iteration-count
    val c = PBEKeySpec(pw, salt, 600000, 256)
    // ok: kotlin-pbkdf2-low-iteration-count
    val d = PBEKeySpec(pw, salt, STRONG_ITERATIONS, 256)
    // ok: kotlin-pbkdf2-low-iteration-count
    val e = PBEKeySpec(pw, salt, iterations, 256)
    // ok: kotlin-pbkdf2-low-iteration-count
    val f = PBEKeySpec(pw)
}
