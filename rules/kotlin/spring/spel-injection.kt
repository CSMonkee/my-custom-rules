import jakarta.servlet.http.HttpServletRequest
import org.springframework.expression.spel.standard.SpelExpressionParser
import org.springframework.expression.spel.support.SimpleEvaluationContext
import org.springframework.web.bind.annotation.*

@RestController
class RulesController {
    private val parser = SpelExpressionParser()

    @GetMapping("/eval")
    fun eval(@RequestParam expr: String): Any? {
        // ruleid: kotlin-spring-spel-injection
        return parser.parseExpression(expr).value
    }

    @PostMapping("/filter/{field}")
    fun filter(@PathVariable("field") field: String, @RequestBody body: FilterRequest): Any? {
        val e = "amount > " + body.threshold
        // ruleid: kotlin-spring-spel-injection
        val a = parser.parseExpression(e)
        // ruleid: kotlin-spring-spel-injection
        return SpelExpressionParser().parseExpression("#root.$field").getValue(body)
    }

    @GetMapping("/legacy")
    fun legacy(request: HttpServletRequest): Any? {
        val q = request.getParameter("q")
        // ruleid: kotlin-spring-spel-injection
        return parser.parseExpression(q).value
    }

    @GetMapping("/safe")
    fun safe(@RequestParam name: String): Any? {
        val ctx = SimpleEvaluationContext.forReadOnlyDataBinding().build()
        ctx.setVariable("name", name)
        // ok: kotlin-spring-spel-injection
        return parser.parseExpression("#name.toUpperCase()").getValue(ctx)
    }
}

@RestController
class UnitController(private val parser: SpelExpressionParser) {
    @PostMapping("/rule")
    fun save(@RequestParam rule: String) {
        // ruleid: kotlin-spring-spel-injection
        parser.parseExpression(rule)
    }
}
