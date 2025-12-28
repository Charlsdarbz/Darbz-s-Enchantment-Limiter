package org.darbz.EnchantLimiter

import org.bukkit.enchantments.Enchantment
import org.bukkit.plugin.java.JavaPlugin
import org.darbz.EnchantLimiter.Commands.ReloadConfig
import org.darbz.EnchantLimiter.Managers.EnchantmentsConfig
import org.darbz.EnchantLimiter.EnchantLimterPlayer.OnConnect
import java.io.File

class EnchantLimiter : JavaPlugin() {
    companion object {
        @JvmStatic
        lateinit var instance: EnchantLimiter
    }
    lateinit var enchantmentsConfig: EnchantmentsConfig
    override fun onEnable() {
        instance = this


        if (!dataFolder.exists()) {
            dataFolder.mkdirs()
        }

        saveResourceIfMissing("banned-enchants.yml")

        enchantmentsConfig = EnchantmentsConfig(this)
        enchantmentsConfig.loadConfig()
        server.pluginManager.registerEvents(OnConnect(), this)
        server.getPluginCommand("enchantlimiter-rlc")?.setExecutor(ReloadConfig())
    }


    override fun onDisable() {
        // Plugin shutdown logic
    }

    private fun saveResourceIfMissing(name: String) {
        val file = File(dataFolder, name)
        if (!file.exists()) {
            saveResource(name, false)
        }
    }
}
