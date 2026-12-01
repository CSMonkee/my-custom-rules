import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator

fun mappers() {
    val m = ObjectMapper()
    // ruleid: kotlin-jackson-unsafe-polymorphic-typing
    m.enableDefaultTyping()
    // ruleid: kotlin-jackson-unsafe-polymorphic-typing
    m.activateDefaultTyping(LaissezFaireSubTypeValidator.instance, ObjectMapper.DefaultTyping.NON_FINAL)

    val ptv = BasicPolymorphicTypeValidator.builder().allowIfSubType("com.n26.").build()
    // ok: kotlin-jackson-unsafe-polymorphic-typing
    m.activateDefaultTyping(ptv, ObjectMapper.DefaultTyping.NON_FINAL)
}

// ruleid: kotlin-jackson-unsafe-polymorphic-typing
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, include = JsonTypeInfo.As.PROPERTY)
abstract class Payload

// ok: kotlin-jackson-unsafe-polymorphic-typing
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
abstract class SafePayload
