import java.io.File
import java.nio.file.Path
import java.nio.file.Paths
import java.util.UUID
import org.springframework.core.io.FileSystemResource
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile

@RestController
class StatementController(private val baseDir: Path) {

    @GetMapping("/statements/{name}")
    fun download(@PathVariable name: String): FileSystemResource {
        // ruleid: kotlin-spring-path-traversal
        return FileSystemResource(File("/data/statements", name))
    }

    @GetMapping("/export")
    fun export(@RequestParam("file") file: String): ByteArray {
        // ruleid: kotlin-spring-path-traversal
        val p = Paths.get("/data/export", file)
        return p.toFile().readBytes()
    }

    @PostMapping("/upload")
    fun upload(@RequestParam("doc") doc: MultipartFile): String {
        // ruleid: kotlin-spring-path-traversal
        val target = baseDir.resolve(doc.originalFilename)
        doc.transferTo(target)
        return "ok"
    }

    @GetMapping("/byid/{id}")
    fun byId(@PathVariable id: Long): ByteArray {
        // ok: kotlin-spring-path-traversal
        return File("/data/statements", "$id.pdf").readBytes()
    }

    @GetMapping("/basename")
    fun basename(@RequestParam name: String): ByteArray {
        val safeName = Path.of(name).fileName.toString()
        // ok: kotlin-spring-path-traversal
        return File("/data/statements", safeName).readBytes()
    }

    @GetMapping("/checked")
    fun checked(@RequestParam name: String): ByteArray {
        // ok: kotlin-spring-path-traversal
        val p = baseDir.resolve(name).normalize()
        if (!p.startsWith(baseDir)) throw IllegalArgumentException("bad path")
        return p.toFile().readBytes()
    }

    @PostMapping("/upload2")
    fun upload2(@RequestParam("doc") doc: MultipartFile): String {
        // ok: kotlin-spring-path-traversal
        doc.transferTo(baseDir.resolve(UUID.randomUUID().toString()))
        return "ok"
    }
}

@RestController
class DeleteController {
    @DeleteMapping("/files")
    fun delete(@RequestParam name: String) {
        // ruleid: kotlin-spring-path-traversal
        File("/data/tmp/$name").delete()
    }

    @DeleteMapping("/files2")
    fun deleteChecked(@RequestParam name: String) {
        // ok: kotlin-spring-path-traversal
        val f = File("/data/tmp", name).canonicalFile
        require(f.path.startsWith("/data/tmp/"))
        f.delete()
    }
}
