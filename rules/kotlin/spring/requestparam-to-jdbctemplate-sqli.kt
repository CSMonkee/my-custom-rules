import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.web.bind.annotation.*

@RestController
class AccountController(private val jdbc: JdbcTemplate) {

    @GetMapping("/accounts")
    fun search(@RequestParam iban: String): List<Map<String, Any>> {
        val sql = "SELECT * FROM accounts WHERE iban = '" + iban + "'"
        // ruleid: kotlin-spring-requestparam-to-jdbctemplate-sqli
        return jdbc.queryForList(sql)
    }

    @GetMapping("/accounts/{owner}")
    fun byOwner(@PathVariable owner: String): List<Map<String, Any>> {
        // ruleid: kotlin-spring-requestparam-to-jdbctemplate-sqli
        return jdbc.queryForList("SELECT * FROM accounts WHERE owner = '$owner'")
    }

    @GetMapping("/accounts/safe")
    fun searchSafe(@RequestParam iban: String): List<Map<String, Any>> {
        // ok: kotlin-spring-requestparam-to-jdbctemplate-sqli
        return jdbc.queryForList("SELECT * FROM accounts WHERE iban = ?", iban)
    }

    @GetMapping("/accounts/count")
    fun count(@RequestParam limit: Int): List<Map<String, Any>> {
        // ok: kotlin-spring-requestparam-to-jdbctemplate-sqli
        return jdbc.queryForList("SELECT * FROM accounts LIMIT " + limit)
    }
}
