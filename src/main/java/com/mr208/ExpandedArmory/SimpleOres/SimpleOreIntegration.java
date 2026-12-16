package com.mr208.ExpandedArmory.SimpleOres;

import ckathode.weaponmod.entity.projectile.MaterialRegistry;
import com.mr208.ExpandedArmory.CustomMaterials;
import com.mr208.ExpandedArmory.ExpandedArmory;
import com.mr208.ExpandedArmory.RegisterItems;
import com.mr208.ExpandedArmory.Util.AccessHelper;
import com.mr208.ExpandedArmory.WeaponCollection;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class SimpleOreIntegration {

    public static WeaponCollection adamantiumWeapons;
    public static Item.ToolMaterial adamantium;

    public static WeaponCollection onyxWeapons;
    public static Item.ToolMaterial onyx;

    public static WeaponCollection thyriumWeapons;
    public static Item.ToolMaterial thyrium;

    public static WeaponCollection sinisiteWeapons;
    public static Item.ToolMaterial sinisite;

    public static WeaponCollection malachiteWeapons;
    public static Item.ToolMaterial malachite;

    public static WeaponCollection ashstoneWeapons;
    public static Item.ToolMaterial ashstone;

    public static WeaponCollection dragonstoneWeapons;
    public static Item.ToolMaterial dragonstone;

    public static WeaponCollection argoniteWeapons;
    public static Item.ToolMaterial argonite;

    public static void initSimpleMods() {
        if (Loader.isModLoaded("simpleores")) {
            if (ExpandedArmory.instance.config().enableAdamantium) initAdamantium();
            if (ExpandedArmory.instance.config().enableOnyx) initOnyx();
        }

        if (Loader.isModLoaded("fusion")) {
            if (ExpandedArmory.instance.config().enableThyrium) initThyrium();
            if (ExpandedArmory.instance.config().enableSinisite) initSinisite();
        }

        if (Loader.isModLoaded("netherrocks")) {
            if (ExpandedArmory.instance.config().enableMalachite) initMalachite();
            if (ExpandedArmory.instance.config().enableAshstone) initAshstone();
            if (ExpandedArmory.instance.config().enableDragonstone) initDragonstone();
            if (ExpandedArmory.instance.config().enableArgonite) initArgonite();
        }
    }

    public static void initAdamantium() {
        adamantium = AccessHelper.getMaterialSafely("ADAMANTIUM");
        if (adamantium == null) return;

        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(adamantium, 0x158020FF));

        Item ingotAdamantium = GameRegistry.findItem("simpleores", "adamantium_ingot");

        if (adamantium.getRepairItemStack() == null) {
            adamantium.setRepairItem(new ItemStack(ingotAdamantium));
        }

        adamantiumWeapons = RegisterItems.registerRegularWeapon("adamantium", adamantium, "ingotAdamantium");
        RegisterItems.createWeaponRecipes(adamantiumWeapons, "stickWood", "ingotAdamantium");
    }

    public static void initOnyx() {
        onyx = AccessHelper.getMaterialSafely("ONYX");
        if (onyx == null) return;

        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(onyx, 0x363636FF));

        Item ingotOnyx = GameRegistry.findItem("simpleores", "onyx_gem");

        if (onyx.getRepairItemStack() == null) {
            onyx.setRepairItem(new ItemStack(ingotOnyx));
        }

        onyxWeapons = RegisterItems.registerRegularWeapon("onyx", onyx, "gemOnyx");
        RegisterItems.createWeaponRecipes(onyxWeapons, "stickWood", "gemOnyx");
    }

    public static void initThyrium() {
        thyrium = AccessHelper.getMaterialSafely("THYRIUM");
        if (thyrium == null) return;

        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(thyrium, 0x64d6b7FF));

        Item ingotThyrium = GameRegistry.findItem("fusion", "thyrium_ingot");

        if (thyrium.getRepairItemStack() == null) {
            thyrium.setRepairItem(new ItemStack(ingotThyrium));
        }

        thyriumWeapons = RegisterItems.registerRegularWeapon("thyrium", thyrium, "ingotThyrium");
        RegisterItems.createWeaponRecipes(thyriumWeapons, "stickWood", "ingotThyrium");
    }

    public static void initSinisite() {
        sinisite = AccessHelper.getMaterialSafely("SINISITE");
        if (sinisite == null) return;

        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(sinisite, 0x171770FF));

        Item ingotSinisite = GameRegistry.findItem("fusion", "sinisite_ingot");

        if (sinisite.getRepairItemStack() == null) {
            sinisite.setRepairItem(new ItemStack(ingotSinisite));
        }

        sinisiteWeapons = RegisterItems.registerRegularWeapon("sinisite", sinisite, "ingotSinisite");
        RegisterItems.createWeaponRecipes(sinisiteWeapons, "stickWood", "ingotSinisite");
    }

    public static void initMalachite() {
        malachite = AccessHelper.getMaterialSafely("MALACHITE");
        if (malachite == null) return;

        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(malachite, 0x08ba5cFF));

        Item ingotMalachite = GameRegistry.findItem("netherrocks", "malachite_ingot");

        if (malachite.getRepairItemStack() == null) {
            malachite.setRepairItem(new ItemStack(ingotMalachite));
        }

        malachiteWeapons = RegisterItems.registerRegularWeapon("malachite", malachite, "ingotMalachite");
        RegisterItems.createWeaponRecipes(malachiteWeapons, "stickWood", "ingotMalachite");
    }

    public static void initAshstone() {
        ashstone = AccessHelper.getMaterialSafely("ASHSTONE");
        if (ashstone == null) return;

        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(ashstone, 0x7c7c7cFF));

        Item ingotAshstone = GameRegistry.findItem("netherrocks", "ashstone_gem");

        if (ashstone.getRepairItemStack() == null) {
            ashstone.setRepairItem(new ItemStack(ingotAshstone));
        }

        ashstoneWeapons = RegisterItems.registerRegularWeapon("ashstone", ashstone, "gemAshstone");
        RegisterItems.createWeaponRecipes(ashstoneWeapons, "stickWood", "gemAshstone");
    }

    public static void initDragonstone() {
        dragonstone = AccessHelper.getMaterialSafely("DRAGONSTONE");
        if (dragonstone == null) return;

        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(dragonstone, 0x661714FF));

        Item ingotDragonstone = GameRegistry.findItem("netherrocks", "dragonstone_gem");

        if (dragonstone.getRepairItemStack() == null) {
            dragonstone.setRepairItem(new ItemStack(ingotDragonstone));
        }

        dragonstoneWeapons = RegisterItems.registerRegularWeapon("dragonstone", dragonstone, "gemDragonstone");
        RegisterItems.createWeaponRecipes(dragonstoneWeapons, "stickWood", "gemDragonstone");
    }

    public static void initArgonite() {
        argonite = AccessHelper.getMaterialSafely("ARGONITE");
        if (argonite == null) return;

        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(argonite, 0x1b0044FF));

        Item ingotArgonite = GameRegistry.findItem("netherrocks", "argonite_ingot");

        if (argonite.getRepairItemStack() == null) {
            argonite.setRepairItem(new ItemStack(ingotArgonite));
        }

        argoniteWeapons = RegisterItems.registerRegularWeapon("argonite", argonite, "ingotArgonite");
        RegisterItems.createWeaponRecipes(argoniteWeapons, "stickWood", "ingotArgonite");
    }

}
