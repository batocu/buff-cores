package com.example.buffcores;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class CoreUseListener implements Listener {

    private final CoreItemManager itemManager;

    public CoreUseListener(CoreItemManager itemManager) {
        this.itemManager = itemManager;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }

        Action action = event.getAction();
        if (action != Action.RIGHT_CLICK_AIR && action != Action.RIGHT_CLICK_BLOCK) {
            return;
        }

        ItemStack item = event.getItem();
        String coreType = itemManager.getCoreType(item);
        if (coreType == null) {
            return;
        }

        event.setCancelled(true);
        Player player = event.getPlayer();

        item.setAmount(item.getAmount() - 1);

        PotionEffect effect;
        Component message;
        Particle particle;

        switch (coreType) {
            case "strength" -> {
                effect = new PotionEffect(
                        PotionEffectType.STRENGTH,
                        PotionEffect.INFINITE_DURATION,
                        1,
                        false,
                        true,
                        true
                );
                message = Component.text("Kuvvet Özü tüketildi! Sınırsız Kuvvet II aktif.", NamedTextColor.RED);
                particle = Particle.FLAME;
            }
            case "speed" -> {
                effect = new PotionEffect(
                        PotionEffectType.SPEED,
                        PotionEffect.INFINITE_DURATION,
                        1,
                        false,
                        true,
                        true
                );
                message = Component.text("Hız Özü tüketildi! Sınırsız Hız II aktif.", NamedTextColor.AQUA);
                particle = Particle.CLOUD;
            }
            case "invisibility" -> {
                effect = new PotionEffect(
                        PotionEffectType.INVISIBILITY,
                        PotionEffect.INFINITE_DURATION,
                        0,
                        false,
                        false,
                        true
                );
                message = Component.text("Görünmezlik Özü tüketildi! Sınırsız Görünmezlik aktif.", NamedTextColor.LIGHT_PURPLE);
                particle = Particle.PORTAL;
            }
            default -> {
                return;
            }
        }

        player.addPotionEffect(effect);
        player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.2f);
        player.getWorld().spawnParticle(particle, player.getLocation().add(0, 1, 0), 30, 0.4, 0.6, 0.4, 0.02);
        player.sendMessage(message);
    }
}
