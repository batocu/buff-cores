package com.example.buffcores;

import org.bukkit.plugin.java.JavaPlugin;

public class BuffCoresPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        CoreItemManager itemManager = new CoreItemManager(this);
        CraftRecipeManager recipeManager = new CraftRecipeManager(this, itemManager);
        recipeManager.registerRecipes();

        getServer().getPluginManager().registerEvents(new CoreUseListener(itemManager), this);
        getLogger().info("BuffCores eklentisi 1.21.11 için başarıyla yüklendi!");
    }
}
