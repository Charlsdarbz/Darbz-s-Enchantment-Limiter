package org.darbz.EnchantLimiter.Commands

import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.darbz.EnchantLimiter.EnchantLimiter.Companion.instance

class ReloadConfig : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        cmd: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        instance.enchantmentsConfig.reloadConfig()
        sender.sendMessage("§aEnchantLimiter config reloaded!")
        return true
    }
}
