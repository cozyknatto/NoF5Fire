package app.kotzi.nof5fire.client

import net.fabricmc.loader.api.FabricLoader
import java.nio.file.Files
import java.nio.file.Path

object NoF5FireConfig {
    private val configPath: Path = FabricLoader.getInstance().configDir.resolve("nof5fire.txt")

    var enabled: Boolean = true
        private set

    fun load() {
        if (Files.exists(configPath)) {
            try {
                val content = Files.readString(configPath).trim()
                enabled = content.toBooleanStrictOrNull() ?: true
            } catch (e: Exception) {
                enabled = true
            }
        }
    }

    fun save() {
        try {
            Files.writeString(configPath, enabled.toString())
        } catch (e: Exception) {
            // Ignore save errors
        }
    }

    fun toggle(): Boolean {
        enabled = !enabled
        save()
        return enabled
    }
}
