package com.example.buffcores;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ShapedRecipe;

public class CraftRecipeManager {

    private final BuffCoresPlugin plugin;
    private final CoreItemManager itemManager;

    public CraftRecipeManager(BuffCoresPlugin plugin, CoreItemManager itemManager) {
        this.plugin = plugin;
        this.itemManager = itemManager;
    }

    public void registerRecipes() {
        registerStrengthRecipe();
        registerSpeedRecipe();
        registerInvisibilityRecipe();
    }

    private void registerStrengthRecipe() {
        NamespacedKey key = new NamespacedKey(plugin, "strength_core_recipe");
        ShapedRecipe recipe = new ShapedRecipe(key, itemManager.createStrengthCore());
        recipe.shape(
                "BWB",
                "NHN",
                "BDB"
        );
        recipe.setIngredient('B', Material.BLAZE_ROD);
        recipe.setIngredient('W', Material.WITHER_SKELETON_SKULL);
        recipe.setIngredient('N', Material.NETHERITE_INGOT);
        recipe.setIngredient('H', Material.HEART_OF_THE_SEA);
        recipe.setIngredient('D', Material.DRAGON_BREATH);
        Bukkit.addRecipe(recipe);
    }

    private void registerSpeedRecipe() {
        NamespacedKey key = new NamespacedKey(plugin, "speed_core_recipe");
        ShapedRecipe recipe = new ShapedRecipe(key, itemManager.createSpeedCore());
        recipe.shape(
                "WEW",
                "DSD",
                "UCU"
        );
        recipe.setIngredient('W', Material.WIND_CHARGE);
        recipe.setIngredient('E', Material.ELYTRA);
        recipe.setIngredient('D', Material.DIAMOND_BLOCK);
        recipe.setIngredient('S', Material.NETHER_STAR);
        recipe.setIngredient('U', Material.SUGAR_BLOCK);
        recipe.setIngredient('C', Material.END_CRYSTAL);
        Bukkit.addRecipe(recipe);
    }

    private void registerInvisibilityRecipe() {
        NamespacedKey key = new NamespacedKey(plugin, "invisibility_core_recipe");
        ShapedRecipe recipe = new ShapedRecipe(key, itemManager.createInvisibilityCore());
        recipe.shape(
                "EAE",
                "CSC",
                "PDP"
        );
        recipe.setIngredient('E', Material.ECHO_SHARD);
        recipe.setIngredient('A', Material.AMETHYST_BLOCK);
        recipe.setIngredient('C', Material.ENDER_CHEST);
        recipe.setIngredient('S', Material.NETHER_STAR);
        recipe.setIngredient('P', Material.PHANTOM_MEMBRANE);
        recipe.setIngredient('D', Material.DRAGON_BREATH);
        Bukkit.addRecipe(recipe);
    }
}
