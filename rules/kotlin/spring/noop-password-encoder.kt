import org.springframework.context.annotation.Bean
import org.springframework.security.core.userdetails.User
import org.springframework.security.crypto.factory.PasswordEncoderFactories
import org.springframework.security.crypto.password.NoOpPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder

class PasswordConfig {
    @Bean
    // ruleid: kotlin-spring-plaintext-password-encoder
    fun encoder(): PasswordEncoder = NoOpPasswordEncoder.getInstance()

    // ruleid: kotlin-spring-plaintext-password-encoder
    fun admin() = User.withDefaultPasswordEncoder().username("admin").password("x").roles("ADMIN").build()

    @Bean
    // ok: kotlin-spring-plaintext-password-encoder
    fun goodEncoder(): PasswordEncoder = PasswordEncoderFactories.createDelegatingPasswordEncoder()

    // ok: kotlin-spring-plaintext-password-encoder
    fun cal() = java.util.Calendar.getInstance()
}
