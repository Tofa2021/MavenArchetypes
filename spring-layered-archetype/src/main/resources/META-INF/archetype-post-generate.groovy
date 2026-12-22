import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.nio.file.StandardCopyOption

Path projectPath = Paths.get(request.outputDirectory, request.artifactId)

if (Files.exists(projectPath)) {
    Files.walk(projectPath).withCloseable { stream ->
        stream.filter { Files.isRegularFile(it) && it.fileName.toString() == '.gitkeep' }
                .forEach { Files.delete(it) }
    }

    Path rawGitignore = projectPath.resolve("gitignore")
    if (Files.exists(rawGitignore)) {
        Files.move(rawGitignore, projectPath.resolve(".gitignore"), StandardCopyOption.REPLACE_EXISTING)
    }
}
