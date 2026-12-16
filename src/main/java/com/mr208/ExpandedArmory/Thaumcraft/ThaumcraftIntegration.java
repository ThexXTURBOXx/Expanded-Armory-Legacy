package com.mr208.ExpandedArmory.Thaumcraft;

import ckathode.weaponmod.entity.projectile.MaterialRegistry;
import com.mr208.ExpandedArmory.CustomMaterials;
import com.mr208.ExpandedArmory.ExpandedArmory;
import com.mr208.ExpandedArmory.WeaponBuilder;
import com.mr208.ExpandedArmory.WeaponCollection;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import thaumcraft.api.ThaumcraftApi;

public class ThaumcraftIntegration {

    public static WeaponCollection thaumiumWeapons;
    public static WeaponCollection voidMetalWeapons;

    public static void initThaumcraft() {
        if (ExpandedArmory.instance.config().enableThaumium) initThaumium();
        if (ExpandedArmory.instance.config().enableVoidMetal) initVoidMetal();
    }

    private static void initVoidMetal() {
        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(ThaumcraftApi.toolMatVoid, 0x2F1346FF));
        Item voidItem = GameRegistry.findItem("Thaumcraft", "ItemResource");

        if (ThaumcraftApi.toolMatVoid.getRepairItemStack() == null) {
            ThaumcraftApi.toolMatVoid.setRepairItem(new ItemStack(voidItem, 1, 16));
        }

        voidMetalWeapons = new WeaponBuilder("void", ThaumcraftApi.toolMatVoid, "ingotVoid")
                .withMelee(VoidItemMelee::new)
                .withFlail(VoidItemFlail::new)
                .withMusket(VoidItemMusket::new)
                .registerWithRecipes("stickWood", "ingotVoid");
    }

    private static void initThaumium() {
        MaterialRegistry.registerCustomProjectileMaterial(
                new CustomMaterials(ThaumcraftApi.toolMatThaumium, 0x46367dFF));
        Item thaumItem = GameRegistry.findItem("Thaumcraft", "ItemResource");

        if (ThaumcraftApi.toolMatThaumium.customCraftingMaterial == null) {
            ThaumcraftApi.toolMatThaumium.setRepairItem(new ItemStack(thaumItem, 1, 2));
        }

        thaumiumWeapons = new WeaponBuilder("thaumium", ThaumcraftApi.toolMatThaumium, "ingotThaumium")
                .withMelee(ThaumicItemMelee::new)
                .withFlail(ThaumicItemFlail::new)
                .withMusket(ThaumicItemMusket::new)
                .registerWithRecipes("stickWood", "ingotThaumium");
    }

}
