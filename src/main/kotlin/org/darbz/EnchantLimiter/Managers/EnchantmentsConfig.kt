package org.darbz.EnchantLimiter.Managers

import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.enchantments.Enchantment
import org.bukkit.plugin.java.JavaPlugin
import java.io.File
import java.io.IOException

class EnchantmentsConfig(private val plugin: JavaPlugin) {
    private lateinit var enchantmentsConfig: YamlConfiguration
    private lateinit var enchantmentsFile: File


    fun loadConfig() {
        enchantmentsFile = File(plugin.dataFolder, "banned-enchants.yml")

        if (!enchantmentsFile.exists()) {
            plugin.dataFolder.mkdirs()
            plugin.saveResource("banned-enchants.yml", false)
        }

        enchantmentsConfig = YamlConfiguration.loadConfiguration(enchantmentsFile)
    }

    private fun saveConfig() {
        try {
            enchantmentsConfig.save(enchantmentsFile)
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    fun reloadConfig() {
        enchantmentsConfig = YamlConfiguration.loadConfiguration(enchantmentsFile)
    }


    fun getMaxEnchantLevel(enchant: Enchantment): Int? {
        val key = enchant.key.key.lowercase()
        return if (enchantmentsConfig.contains("limited-enchants.$key.max-enchant")) {
            enchantmentsConfig.getInt("limited-enchants.$key.max-enchant")
        } else {
            null
        }
    }

    fun isEnchantLimitedInWorld(
        enchant: Enchantment,
        worldName: String
    ): Boolean {
        val key = enchant.key.key.lowercase()

        if (!enchantmentsConfig.contains("limited-enchants.$key.limit-in-world")) {
            return true
        }

        val value = enchantmentsConfig.getString("limited-enchants.$key.limit-in-world")
            ?: return true

        return value.equals("all", ignoreCase = true)
                || value.equals(worldName, ignoreCase = true)
    }




}