package com.mr208.ExpandedArmory;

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
import org.apache.logging.log4j.Logger;

import static com.mr208.ExpandedArmory.ExArmRef.MOD_ID;
import static com.mr208.ExpandedArmory.ExArmRef.MOD_NAME;
import static com.mr208.ExpandedArmory.ExArmRef.MOD_VER;
import static com.mr208.ExpandedArmory.ExArmRef.UPDATE_JSON;

@Mod(modid = MOD_ID, name = MOD_NAME, version = MOD_VER,
        acceptedMinecraftVersions = "@MC_RANGE@",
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

    private boolean setupMCLib = false;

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

        ExArmConfig.init(event.getSuggestedConfigurationFile());
        if (ExArmConfig.enableFSP && Loader.isModLoaded("Steamcraft"))
            FSPIntegration.preInitFSP();
        GenericIntegration.preInitGI();

        ItemIngot.registerOreDictionary();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        if (ExArmConfig.enableBotania && Loader.isModLoaded("Botania"))
            BotaniaIntegration.initBotania();
        if (ExArmConfig.enableAEWeapons && Loader.isModLoaded("appliedenergistics2"))
            AE2Integration.initAE2();
        if (ExArmConfig.enableThaumcraftWeapons && Loader.isModLoaded("Thaumcraft"))
            ThaumcraftIntegration.initThaumcraft();
        if (ExArmConfig.enableFSP && Loader.isModLoaded("Steamcraft"))
            FSPIntegration.initFSP();
        if (ExArmConfig.enableSteel)
            GenericIntegration.initSteel();
        if (ExArmConfig.enableBronze)
            GenericIntegration.initBronze();
        if (ExArmConfig.enableNetherite)
            GenericIntegration.initNetherite();
        SimpleOreIntegration.initSimpleMods();
    }

}
