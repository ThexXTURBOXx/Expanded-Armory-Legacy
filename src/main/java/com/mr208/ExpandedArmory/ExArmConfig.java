package com.mr208.ExpandedArmory;

import ckathode.weaponmod.network.MsgConfig.Synced;
import cpw.mods.fml.client.event.ConfigChangedEvent;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.Configuration;

public class ExArmConfig {

    final Configuration config;

    // General Alloys and Metals
    @Synced
    public boolean enableBronze;
    @Synced
    public boolean enableSteel;
    @Synced
    public boolean enableNetherite;

    // Flaxbeard's Steampower
    @Synced
    public boolean enableFSP;
    @Synced
    public boolean enableBrass;
    @Synced
    public boolean enableGildedIron;

    // Thaumcraft
    @Synced
    public boolean enableThaumcraftWeapons;
    @Synced
    public boolean enableThaumium;
    @Synced
    public boolean enableVoidMetal;

    // Applied Energistics 2
    @Synced
    public boolean enableAEWeapons;
    @Synced
    public boolean enableCertusQuartz;
    @Synced
    public boolean enableNetherQuartz;

    // Botania
    @Synced
    public boolean enableBotania;
    @Synced
    public boolean enableManaSteel;
    @Synced
    public boolean enableTerraSteel;
    @Synced
    public boolean enableElementium;

    // SimpleOres
    @Synced
    public boolean enableAdamantium;
    @Synced
    public boolean enableOnyx;

    // Fusion
    @Synced
    public boolean enableThyrium;
    @Synced
    public boolean enableSinisite;

    // Netherrocks
    @Synced
    public boolean enableMalachite;
    @Synced
    public boolean enableAshstone;
    @Synced
    public boolean enableDragonstone;
    @Synced
    public boolean enableArgonite;

    // Only required for config syncing
    ExArmConfig() {
        config = null;
    }

    public ExArmConfig(final Configuration configuration) {
        config = configuration;
    }

    public void init() {
        syncConfig(true);
        FMLCommonHandler.instance().bus().register(this);
    }

    public void syncConfig(boolean load) {
        if (config == null) return; // Probably temporary synced config - do not sync!

        if (load) config.load();

        // Generic Metals
        // config.setCategoryComment("Generic Metals","These Weapons will only load if there is the ingot form of the
        // Metal in question available in the OreDictionary");
        enableBronze = config.getBoolean("Bronze Weapons", "Bronze", true,
                "Enable Bronze Weapons?");
        enableSteel = config.getBoolean("2. Steel Weapons", "Steel", true,
                "Enable Steel Weapons?");
        enableNetherite = config.getBoolean("3. Netherite Weapons", "Netherite", true,
                "Enable Netherite Weapons?");


        // Applied Energistics 2
        enableAEWeapons = config.getBoolean("1. Enable AE2 Weapons", "AE2", true,
                "Enables Certus and Nether Quartz weapons if enabled below");
        enableCertusQuartz = config.getBoolean("2. Certus Quartz Weapons", "AE2", true,
                "Enable Certus Quartz Weapons?");
        enableNetherQuartz = config.getBoolean("3. NetherQuartz Weapons", "AE2", true,
                "Enable Nether Quartz Weapons?");

        // Flaxbeard's Steampower
        enableFSP = config.getBoolean("1. Enable FSP Weapons", "FSP", true,
                "Enables Brass and Gilded Iron Weapons if enabled below");
        enableBrass = config.getBoolean("2. Brass Weapons", "FSP", true,
                "Enable Brass Weapons?");
        enableGildedIron = config.getBoolean("3. Gilded Iron Weapons", "FSP", true,
                "Enable Gilded Iron?");


        // Thaumcraft!
        enableThaumcraftWeapons = config.getBoolean("1. Enable Thaumcraft Support", "Thaumcraft", true,
                "Enables Thaumium and Void Metal weapons if enabled below. ");
        enableThaumium = config.getBoolean("2. Thaumium Weapons", "Thaumcraft", true,
                "Enable Thaumium Weapons?");
        enableVoidMetal = config.getBoolean("3. Void Metal Weapons", "Thaumcraft", true,
                "Enable Void Metal Weapons?");

        // Botania
        enableBotania = config.getBoolean("1. Enable Botania Support", "Botania", true,
                "Enables Manasteel, Terrasteel, and Elementium if enabled below");
        enableManaSteel = config.getBoolean("2. Manasteel Weapons", "Botania", true,
                "Enable Manasteel Weapons?");

        // Simple Ores
        enableAdamantium = config.getBoolean("Enable Adamantium Weapons", "Simple Ores 2", true,
                "Enables Adamantium Weapons for Simple Ores 2");
        enableOnyx = config.getBoolean("Enable Onyx Weapons", "Simple Ores", true,
                "Enables Onyx Weapons for Simple Ores 2");

        // Fusion
        enableThyrium = config.getBoolean("Enable Thyrium Weapons", "Fusion", true,
                "Enables Thyrium Weapons for Fusion");
        enableSinisite = config.getBoolean("Enable Sinisite Weapons", "Fusion", true,
                "Enables Sinisite Weapons for Fusion");

        // Netherrocks
        enableMalachite = config.getBoolean("Enable Malachite Weapons", "Netherrocks", true,
                "Enables Malachite Weapons for Netherrocks");
        enableAshstone = config.getBoolean("Enable Ashsstone Weapons", "Netherrocks", true,
                "Enables Ashstone Weapons for Netherrocks");
        enableDragonstone = config.getBoolean("Enable Dragonstone Weapons", "Netherrocks", true,
                "Enables Dragonstone Weapons for Netherrocks");
        enableArgonite = config.getBoolean("Enable Argonite Weapons", "Netherrocks", true,
                "Enables Argonite Weapons for Netherrocks");

        if (config.hasChanged()) config.save();
    }

    @SubscribeEvent
    public void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent e) {
        if (ExArmRef.MOD_ID.equals(e.modID)) {
            syncConfig(false);
        }
    }

}
