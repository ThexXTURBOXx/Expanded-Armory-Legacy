package com.mr208.ExpandedArmory.Items;


import ckathode.weaponmod.BalkonsWeaponMod;
import ckathode.weaponmod.entity.projectile.MaterialRegistry;
import com.mr208.ExpandedArmory.CustomMaterials;
import com.mr208.ExpandedArmory.Railcraft.RailcraftIntegration;
import com.mr208.ExpandedArmory.RegisterItems;
import com.mr208.ExpandedArmory.WeaponCollection;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameRegistry;
import ganymedes01.etfuturum.recipes.SmithingTableRecipes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import org.jetbrains.annotations.Nullable;

public class GenericIntegration {

    public static ItemIngot ingotBronze;
    public static WeaponCollection bronzeWeapons;

    public static ItemIngot ingotSteel;
    public static WeaponCollection steelWeapons;

    public static ItemIngot ingotNetherite;
    public static WeaponCollection netheriteWeapons;

    public static void preInitGI() {
        GameRegistry.registerItem(ingotBronze = new ItemIngot("ingotBronze"), "ingotBronze");
        GameRegistry.registerItem(ingotSteel = new ItemIngot("ingotSteel"), "ingotSteel");
        GameRegistry.registerItem(ingotNetherite = new ItemIngot("ingotNetherite"), "ingotNetherite");

        if (Loader.isModLoaded("Railcraft")) RailcraftIntegration.preInit();
    }

    public static void initBronze() {
        Item.ToolMaterial bronzeMaterial = getBronzeMaterial();
        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(bronzeMaterial, 0xE3A55CFF));
        if (bronzeMaterial.customCraftingMaterial == null)
            bronzeMaterial.setRepairItem(new ItemStack(ingotBronze, 1, 0));
        bronzeWeapons = RegisterItems.registerRegularWeapon("bronze", bronzeMaterial, "ingotBronze");
        RegisterItems.createWeaponRecipes(bronzeWeapons, "stickWood", "ingotBronze");
    }


    public static void initSteel() {
        Item.ToolMaterial steelMaterial = getSteelMaterial();
        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(steelMaterial, 0x9d9d9dFF));
        if (steelMaterial.customCraftingMaterial == null) steelMaterial.setRepairItem(new ItemStack(ingotSteel, 1, 0));
        steelWeapons = RegisterItems.registerRegularWeapon("steel", steelMaterial, "ingotSteel");
        RegisterItems.createWeaponRecipes(steelWeapons, "stickWood", "ingotSteel");
    }


    public static void initNetherite() {
        Item.ToolMaterial netheriteMaterial = getNetheriteMaterial();
        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(netheriteMaterial, 0x4d4d4dFF));
        if (netheriteMaterial.customCraftingMaterial == null)
            netheriteMaterial.setRepairItem(new ItemStack(ingotNetherite, 1, 0));
        netheriteWeapons = RegisterItems.registerRegularWeapon("netherite", netheriteMaterial, "ingotNetherite");
        createNetheriteRecipes(netheriteWeapons, null, "ingotNetherite");

        // Fix for NetheritePlus+
        if (Loader.isModLoaded("netheriteplus"))
            for (ItemStack is : OreDictionary.getOres("NetheriteIngot"))
                OreDictionary.registerOre("ingotNetherite", is);
    }

    private static void createNetheriteRecipes(WeaponCollection weapons, @Nullable Object templateItem,
                                               Object netheriteItem) {
        // Battleaxe
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("battleaxe") && weapons.battleaxe != null)
            createNetheriteRecipe(weapons.battleaxe, templateItem, netheriteItem, BalkonsWeaponMod.battleaxeDiamond);
        // Boomerang
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("boomerang") && weapons.boomerang != null)
            createNetheriteRecipe(weapons.boomerang, templateItem, netheriteItem, BalkonsWeaponMod.boomerangDiamond);
        // Flail
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("flail") && weapons.flail != null)
            createNetheriteRecipe(weapons.flail, templateItem, netheriteItem, BalkonsWeaponMod.flailDiamond);
        // Halberd
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("halberd") && weapons.halberd != null)
            createNetheriteRecipe(weapons.halberd, templateItem, netheriteItem, BalkonsWeaponMod.halberdDiamond);
        // Katana
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("katana") && weapons.katana != null)
            createNetheriteRecipe(weapons.katana, templateItem, netheriteItem, BalkonsWeaponMod.katanaDiamond);
        // Knife
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("knife") && weapons.knife != null) {
            createNetheriteRecipe(weapons.knife, templateItem, netheriteItem, BalkonsWeaponMod.knifeDiamond);
            // Musket with Bayonet
            if (BalkonsWeaponMod.instance.modConfig.isEnabled("musket") && weapons.musketWithBayonet != null)
                GameRegistry.addShapelessRecipe(new ItemStack(weapons.musketWithBayonet),
                        weapons.knife, BalkonsWeaponMod.musket);
        }
        // Spear
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("spear") && weapons.spear != null)
            createNetheriteRecipe(weapons.spear, templateItem, netheriteItem, BalkonsWeaponMod.spearDiamond);
        // Warhammer
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("warhammer") && weapons.warhammer != null)
            createNetheriteRecipe(weapons.warhammer, templateItem, netheriteItem, BalkonsWeaponMod.warhammerDiamond);
    }

    private static void createNetheriteRecipe(Item result, @Nullable Object templateItem,
                                              Object netheriteItem, Item weaponItem) {
        if (Loader.isModLoaded("etfuturum")) {
            SmithingTableRecipes.getInstance().addRecipe(new ItemStack(result),
                    netheriteItem, new ItemStack(weaponItem, 1, OreDictionary.WILDCARD_VALUE));
        } else {
            if (templateItem != null) {
                GameRegistry.addRecipe(new ShapelessOreRecipe(new ItemStack(result),
                        templateItem, netheriteItem, new ItemStack(weaponItem)));
            } else {
                GameRegistry.addRecipe(new ShapelessOreRecipe(new ItemStack(result),
                        netheriteItem, new ItemStack(weaponItem)));
            }
        }
    }


    private static Item.ToolMaterial getBronzeMaterial() {
        if (Loader.isModLoaded("fusion")) return Item.ToolMaterial.valueOf("BRONZE");
        if (Loader.isModLoaded("ThermalFoundation")) return Item.ToolMaterial.valueOf("TF:BRONZE");
        return EnumHelper.addToolMaterial("EA|BRONZE", 2, 500, 6f, 2f, 15);
    }

    private static Item.ToolMaterial getSteelMaterial() {
        if (Loader.isModLoaded("fusion")) return Item.ToolMaterial.valueOf("STEEL");
        if (Loader.isModLoaded("Railcraft")) return Item.ToolMaterial.valueOf("RAILCRAFT_STEEL");
        return EnumHelper.addToolMaterial("EA|STEEL", 2, 500, 7f, 2f, 9);
    }

    private static Item.ToolMaterial getNetheriteMaterial() {
        if (Loader.isModLoaded("etfuturum")) return Item.ToolMaterial.valueOf("Netherite_Tool");
        if (Loader.isModLoaded("netheriteplus")) return Item.ToolMaterial.valueOf("netheriteToolMaterial");
        return EnumHelper.addToolMaterial("EA|NETHERITE", 4, 2031, 9f, 4f, 15);
    }

}