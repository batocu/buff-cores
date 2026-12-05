package com.example.buffcores;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class CoreItemManager {

    private final NamespacedKey coreTypeKey;

    public CoreItemManager(BuffCoresPlugin plugin) {
        this.coreTypeKey = new NamespacedKey(plugin, "core_type");
    }

    public NamespacedKey getCoreTypeKey() {
        return coreTypeKey;
    }

    public ItemStack createStrengthCore() {
        return buildCore(
                Material.BLAZE_POWDER,
                "strength",
                Component.text("Kuvvet Özü", NamedTextColor.RED, TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),
                List.of(
                        Component.text("Sağ tıkladığında yok olur ve", NamedTextColor.GRAY)
                                .decoration(TextDecoration.ITALIC, false),
                        Component.text("sınırsız Kuvvet II kazandırır.", NamedTextColor.RED)
                                .decoration(TextDecoration.ITALIC, false)
                )
        );
    }

    public ItemStack createSpeedCore() {
        return buildCore(
                Material.SUGAR,
                "speed",
                Component.text("Hız Özü", NamedTextColor.AQUA, TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),
                List.of(
                        Component.text("Sağ tıkladığında yok olur ve", NamedTextColor.GRAY)
                                .decoration(TextDecoration.ITALIC, false),
                        Component.text("sınırsız Hız II kazandırır.", NamedTextColor.AQUA)
                                .decoration(TextDecoration.ITALIC, false)
                )
        );
    }

    public ItemStack createInvisibilityCore() {
        return buildCore(
                Material.ENDER_EYE,
                "invisibility",
                Component.text("Görünmezlik Özü", NamedTextColor.DARK_PURPLE, TextDecoration.BOLD)
                        .decoration(TextDecoration.ITALIC, false),
                List.of(
                        Component.text("Sağ tıkladığında yok olur ve", NamedTextColor.GRAY)
                                .decoration(TextDecoration.ITALIC, false),
                        Component.text("sınırsız Görünmezlik kazandırır.", NamedTextColor.LIGHT_PURPLE)
                                .decoration(TextDecoration.ITALIC, false)
                )
        );
    }

    private ItemStack buildCore(Material material, String typeId, Component name, List<Component> lore) {
        ItemStack item = new ItemStack(material, 1);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(name);
        meta.lore(lore);
        meta.addEnchant(Enchantment.UNBREAKING, 1, true);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        meta.getPersistentDataContainer().set(coreTypeKey, PersistentDataType.STRING, typeId);
        item.setItemMeta(meta);
        return item;
    }

    public String getCoreType(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return null;
        }
        return item.getItemMeta().getPersistentDataContainer().get(coreTypeKey, PersistentDataType.STRING);
    }
}
