import org.springframework.context.annotation.Bean
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer
import org.springframework.security.config.annotation.web.invoke
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain

class WebSecurity {
    @Bean
    fun browserChain(http: HttpSecurity): SecurityFilterChain {
        http {
            authorizeHttpRequests { authorize(anyRequest, authenticated) }
            formLogin { }
            // ruleid: kotlin-spring-csrf-disabled-with-session-login
            csrf { disable() }
        }
        return http.build()
    }

    @Bean
    fun legacyChain(http: HttpSecurity): SecurityFilterChain {
        http.oauth2Login { }
        // ruleid: kotlin-spring-csrf-disabled-with-session-login
        http.csrf { it.disable() }
        return http.build()
    }

    @Bean
    fun refChain(http: HttpSecurity): SecurityFilterChain {
        // ruleid: kotlin-spring-csrf-disabled-with-session-login
        http.csrf(AbstractHttpConfigurer<*, *>::disable)
            .formLogin { it.loginPage("/login") }
        return http.build()
    }

    @Bean
    fun statelessApi(http: HttpSecurity): SecurityFilterChain {
        http {
            securityMatcher("/api/**")
            // ok: kotlin-spring-csrf-disabled-with-session-login
            csrf { disable() }
            sessionManagement { sessionCreationPolicy = SessionCreationPolicy.STATELESS }
            oauth2ResourceServer { jwt { } }
        }
        return http.build()
    }

    @Bean
    fun protectedBrowserChain(http: HttpSecurity): SecurityFilterChain {
        http {
            formLogin { }
            // ok: kotlin-spring-csrf-disabled-with-session-login
            csrf { ignoringRequestMatchers("/webhooks/**") }
        }
        return http.build()
    }

    @Bean
    fun exprChain(http: ServerHttpSecurity) = http {
        formLogin { }
        // ruleid: kotlin-spring-csrf-disabled-with-session-login
        csrf { disable() }
    }

    fun configure(http: HttpSecurity) {
        http.formLogin()
        // ruleid: kotlin-spring-csrf-disabled-with-session-login
        http.csrf().disable()
    }
}
