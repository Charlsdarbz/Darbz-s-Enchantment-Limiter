package org.darbz.EnchantLimiter.EnchantLimterPlayer

import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent
import org.bukkit.scheduler.BukkitRunnable
import org.darbz.EnchantLimiter.EnchantLimiter.Companion.instance

class OnConnect : Listener {

    @EventHandler
    fun onConnect(event: PlayerJoinEvent) {
        val player = event.player

        object : BukkitRunnable() {
            override fun run() {
                if (!player.isOnline) {
                    cancel()
                    return
                }

                for (item in player.inventory.contents) {
                    if (item == null || item.type.isAir) continue

                    for ((enchant, level) in item.enchantments.toMap()) {
                        if (!instance.enchantmentsConfig.isEnchantLimitedInWorld(
                                enchant,
                                player.world.name
                            )
                        ) continue

                        val maxLevel = instance.enchantmentsConfig
                            .getMaxEnchantLevel(enchant)
                            ?: continue

                        if (maxLevel <= 0) {
                            item.removeEnchantment(enchant)
                        } else if (level > maxLevel) {
                            item.removeEnchantment(enchant)
                            item.addUnsafeEnchantment(enchant, maxLevel)
                        }
                    }
                }
            }
        }.runTaskTimer(instance, 0L, 40L)
    }
}
