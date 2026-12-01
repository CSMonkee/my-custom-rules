import java.math.BigDecimal

fun fees(amount: Double, rate: Float, raw: String) {
    // ruleid: kotlin-bigdecimal-from-double
    val a = BigDecimal.valueOf(amount)
    // ruleid: kotlin-bigdecimal-from-double
    val b = BigDecimal.valueOf(rate)
    // ok: kotlin-bigdecimal-from-double
    val c = BigDecimal(raw)
    // ok: kotlin-bigdecimal-from-double
    val d = BigDecimal.valueOf(amount)
    // ok: kotlin-bigdecimal-from-double
    val e = BigDecimal("0.10")
}
