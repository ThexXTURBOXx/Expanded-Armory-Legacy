package com.mr208.ExpandedArmory;

import ckathode.weaponmod.network.MsgConfig;
import com.mr208.ExpandedArmory.AE2.AE2Integration;
import com.mr208.ExpandedArmory.Botania.BotaniaIntegration;
import com.mr208.ExpandedArmory.FSP.FSPIntegration;
import com.mr208.ExpandedArmory.Items.GenericIntegration;
import com.mr208.ExpandedArmory.Items.ItemIngot;
import com.mr208.ExpandedArmory.Proxy.EACommonProxy;
import com.mr208.ExpandedArmory.SimpleOres.SimpleOreIntegration;
import com.mr208.ExpandedArmory.Thaumcraft.ThaumcraftIntegration;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLConstructionEvent;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import makamys.mclib.core.MCLib;
import makamys.mclib.core.MCLibModules;
import net.minecraftforge.common.config.Configuration;
import org.apache.logging.log4j.Logger;

import static com.mr208.ExpandedArmory.ExArmRef.MOD_ID;
import static com.mr208.ExpandedArmory.ExArmRef.MOD_NAME;
import static com.mr208.ExpandedArmory.ExArmRef.MOD_VER;
import static com.mr208.ExpandedArmory.ExArmRef.UPDATE_JSON;

@Mod(modid = MOD_ID, name = MOD_NAME, version = MOD_VER,
        acceptedMinecraftVersions = "@MC_RANGE@", guiFactory = "com.mr208.ExpandedArmory.ExArmConfigGui$GuiFactory",
        dependencies = "required-after:Forge;required-after:weaponmod@@BWM_VERSION_RANGE@;" +
                       "after:Botania;after:appliedenergistics2;after:Thaumcraft;after:simpleores;after:fusion;" +
                       "after:netherrocks;after:Steamcraft;after:Railcraft;after:etfuturum;after:netheriteplus;" +
                       "after:ThermalFoundation")
public class ExpandedArmory {

    @Mod.Instance(MOD_ID)
    public static ExpandedArmory instance;
    public static Logger modLog;

    @SidedProxy(clientSide = "com.mr208.ExpandedArmory.Proxy.EAClientProxy",
            serverSide = "com.mr208.ExpandedArmory.Proxy.EACommonProxy",
            modId = MOD_ID)
    public static EACommonProxy proxy;

    @Deprecated // Use config() instead to profit from config syncing
    public ExArmConfig modConfig;
    private ExArmConfig syncedConfig;

    private boolean setupMCLib = false;

    public ExpandedArmory() {
        instance = this;
        MsgConfig.registerConfig(MOD_ID, () -> modConfig, ExArmConfig::new, this::setSyncedConfig);
    }

    public ExArmConfig config() {
        return syncedConfig != null ? syncedConfig : modConfig;
    }

    public void setSyncedConfig(ExArmConfig syncedConfig) {
        if (syncedConfig == null) {
            this.syncedConfig = null;
        } else {
            if (modConfig == null)
                throw new IllegalStateException("Local config has not been initialized");
            this.syncedConfig = syncedConfig;
        }
    }

    @Mod.EventHandler
    public void constructMod(FMLConstructionEvent event) {
        try {
            MCLib.init();
            setupMCLib = true;
        } catch (Throwable ignored) {
        }
    }

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        modLog = event.getModLog();

        if (setupMCLib) {
            try {
                MCLibModules.updateCheckAPI.submitModTask(MOD_ID, MOD_VER, UPDATE_JSON);
            } catch (Throwable t) {
                modLog.warn("Could not execute update checker.", t);
            }
        } else {
            modLog.warn("Cannot setup MCLib - update checker won't work.");
        }

        modConfig = new ExArmConfig(new Configuration(event.getSuggestedConfigurationFile()));
        modConfig.init();

        if (config().enableFSP && Loader.isModLoaded("Steamcraft"))
            FSPIntegration.preInitFSP();
        GenericIntegration.preInitGI();

        ItemIngot.registerOreDictionary();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        if (config().enableBotania && Loader.isModLoaded("Botania"))
            BotaniaIntegration.initBotania();
        if (config().enableAEWeapons && Loader.isModLoaded("appliedenergistics2"))
            AE2Integration.initAE2();
        if (config().enableThaumcraftWeapons && Loader.isModLoaded("Thaumcraft"))
            ThaumcraftIntegration.initThaumcraft();
        if (config().enableFSP && Loader.isModLoaded("Steamcraft"))
            FSPIntegration.initFSP();
        if (config().enableSteel)
            GenericIntegration.initSteel();
        if (config().enableBronze)
            GenericIntegration.initBronze();
        if (config().enableNetherite)
            GenericIntegration.initNetherite();
        SimpleOreIntegration.initSimpleMods();
    }

}
