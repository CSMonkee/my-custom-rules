import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.servlet.config.annotation.CorsRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

class WebConfig : WebMvcConfigurer {
    override fun addCorsMappings(registry: CorsRegistry) {
        // ruleid: kotlin-spring-cors-any-origin-with-credentials
        registry.addMapping("/**").allowedOriginPatterns("*").allowCredentials(true)
        // ruleid: kotlin-spring-cors-any-origin-with-credentials
        registry.addMapping("/v2/**").allowCredentials(true).allowedOriginPatterns("*")
        // ok: kotlin-spring-cors-any-origin-with-credentials
        registry.addMapping("/public/**").allowedOriginPatterns("*").allowCredentials(false)
        // ok: kotlin-spring-cors-any-origin-with-credentials
        registry.addMapping("/app/**").allowedOrigins("https://app.n26.com").allowCredentials(true)
    }
}

fun corsConfig(): CorsConfiguration {
    val config = CorsConfiguration()
    config.allowedOriginPatterns = listOf("*")
    // ruleid: kotlin-spring-cors-any-origin-with-credentials
    config.allowCredentials = true
    return config
}

fun corsConfig2() = CorsConfiguration().apply {
    addAllowedOriginPattern("*")
    // ruleid: kotlin-spring-cors-any-origin-with-credentials
    allowCredentials = true
}

fun corsConfigSafe(): CorsConfiguration {
    val config = CorsConfiguration()
    config.allowedOrigins = listOf("https://app.n26.com")
    // ok: kotlin-spring-cors-any-origin-with-credentials
    config.allowCredentials = true
    return config
}
