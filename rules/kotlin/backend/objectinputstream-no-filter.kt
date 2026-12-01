import java.io.ObjectInputFilter
import java.io.ObjectInputStream

fun load(bytes: ByteArray, input: java.io.InputStream): Any? {
    // ruleid: kotlin-objectinputstream-without-filter
    val a = ObjectInputStream(bytes.inputStream()).readObject()

    val ois = ObjectInputStream(input)
    // ruleid: kotlin-objectinputstream-without-filter
    val b = ois.readObject()

    // ruleid: kotlin-objectinputstream-without-filter
    val c = ObjectInputStream(input).use { it.readObject() }

    val safe = ObjectInputStream(input)
    safe.setObjectInputFilter(ObjectInputFilter.Config.createFilter("com.n26.dto.*;!*"))
    // ok: kotlin-objectinputstream-without-filter
    val d = safe.readObject()

    val custom = AllowListObjectInputStream(input)
    // ok: kotlin-objectinputstream-without-filter
    return custom.readObject()
}
