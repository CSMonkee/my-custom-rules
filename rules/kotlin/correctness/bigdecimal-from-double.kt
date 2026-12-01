import java.math.BigDecimal

fun fees(amount: Double, rate: Float, raw: String) {
    // ruleid: kotlin-bigdecimal-from-double
    val a = BigDecimal(amount)
    // ruleid: kotlin-bigdecimal-from-double
    val b = BigDecimal(rate)
    // ok: kotlin-bigdecimal-from-double
    val c = BigDecimal(raw)
    // ok: kotlin-bigdecimal-from-double
    val d = BigDecimal.valueOf(amount)
    // ok: kotlin-bigdecimal-from-double
    val e = BigDecimal("0.10")
}
