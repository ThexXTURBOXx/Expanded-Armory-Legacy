package com.mr208.ExpandedArmory;

import ckathode.weaponmod.BalkonsWeaponMod;
import ckathode.weaponmod.item.MeleeCompBattleaxe;
import ckathode.weaponmod.item.MeleeCompBoomerang;
import ckathode.weaponmod.item.MeleeCompHalberd;
import ckathode.weaponmod.item.MeleeCompKnife;
import ckathode.weaponmod.item.MeleeCompSpear;
import ckathode.weaponmod.item.MeleeCompWarhammer;
import ckathode.weaponmod.item.MeleeComponent;
import com.mr208.ExpandedArmory.Items.ExArmItemFlail;
import com.mr208.ExpandedArmory.Items.ExArmItemMelee;
import com.mr208.ExpandedArmory.Items.ExArmItemMusket;
import com.mr208.ExpandedArmory.WeaponBuilder.FlailWeaponFactory;
import com.mr208.ExpandedArmory.WeaponBuilder.MeleeWeaponFactory;
import com.mr208.ExpandedArmory.WeaponBuilder.MusketWeaponFactory;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.ShapedOreRecipe;
import org.jetbrains.annotations.NotNull;

import static com.mr208.ExpandedArmory.ExArmRef.MOD_ID;

public class RegisterItems {

    public static WeaponCollection registerRegularWeapon(String itemName, Item.ToolMaterial material,
                                                         String repairItem) {
        return registerRegularWeapon(MOD_ID, itemName, material, repairItem);
    }

    public static WeaponCollection registerRegularWeapon(String modId, String itemName,
                                                         Item.ToolMaterial material, String repairItem) {
        return registerCustomWeapon(modId, itemName, material, repairItem,
                ExArmItemMelee::new,
                ExArmItemFlail::new,
                ExArmItemMusket::new);
    }

    public static WeaponCollection registerCustomWeapon(String itemName, Item.ToolMaterial material, String repairItem,
                                                        MeleeWeaponFactory meleeFactory,
                                                        FlailWeaponFactory flailFactory,
                                                        MusketWeaponFactory musketFactory) {
        return registerCustomWeapon(MOD_ID, itemName, material, repairItem, meleeFactory, flailFactory, musketFactory);
    }

    public static WeaponCollection registerCustomWeapon(String modId, String itemName,
                                                        Item.ToolMaterial material, String repairItem,
                                                        MeleeWeaponFactory meleeFactory,
                                                        FlailWeaponFactory flailFactory,
                                                        MusketWeaponFactory musketFactory) {
        Item battleaxe = null, boomerang = null, flail = null, halberd = null, katana = null, knife = null,
                musketWithBayonet = null, spear = null, warhammer = null;

        if (BalkonsWeaponMod.instance.modConfig.isEnabled("battleaxe") && meleeFactory != null) {
            battleaxe = meleeFactory.create(modId, "battleaxe." + itemName,
                    new MeleeCompBattleaxe(material), repairItem);
            if (battleaxe != null) battleaxe.setTextureName(modId + ":" + itemName + "/battleaxe." + itemName);
        }

        if (BalkonsWeaponMod.instance.modConfig.isEnabled("boomerang") && meleeFactory != null) {
            boomerang = meleeFactory.create(modId, "boomerang." + itemName,
                    new MeleeCompBoomerang(material), repairItem);
            if (boomerang != null) boomerang.setTextureName(modId + ":" + itemName + "/boomerang." + itemName);
        }

        if (BalkonsWeaponMod.instance.modConfig.isEnabled("flail") && flailFactory != null) {
            flail = flailFactory.create(modId, "flail." + itemName, material, repairItem);
            if (flail != null) flail.setTextureName(modId + ":" + itemName + "/flail." + itemName);
        }

        if (BalkonsWeaponMod.instance.modConfig.isEnabled("halberd") && meleeFactory != null) {
            halberd = meleeFactory.create(modId, "halberd." + itemName, new MeleeCompHalberd(material), repairItem);
            if (halberd != null) {
                halberd.setTextureName(modId + ":" + itemName + "/halberd." + itemName);
                ExpandedArmory.proxy.registerLongWeapon(halberd);
            }
        }

        if (BalkonsWeaponMod.instance.modConfig.isEnabled("katana") && meleeFactory != null) {
            katana = meleeFactory.create(modId, "katana." + itemName,
                    new MeleeComponent(MeleeComponent.MeleeSpecs.KATANA, material), repairItem);
            if (katana != null) katana.setTextureName(modId + ":" + itemName + "/katana." + itemName);
        }

        if (BalkonsWeaponMod.instance.modConfig.isEnabled("knife") && meleeFactory != null) {
            knife = meleeFactory.create(modId, "knife." + itemName, new MeleeCompKnife(material), repairItem);
            if (knife != null) {
                knife.setTextureName(modId + ":" + itemName + "/knife." + itemName);

                if (BalkonsWeaponMod.instance.modConfig.isEnabled("musket") && musketFactory != null) {
                    musketWithBayonet = musketFactory.create(modId, "musketbayonet." + itemName,
                            new MeleeCompKnife(material), knife, repairItem);
                    if (musketWithBayonet != null)
                        musketWithBayonet.setTextureName(modId + ":" + itemName + "/musketbayonet." + itemName);
                }
            }
        }

        if (BalkonsWeaponMod.instance.modConfig.isEnabled("spear") && meleeFactory != null) {
            spear = meleeFactory.create(modId, "spear." + itemName, new MeleeCompSpear(material), repairItem);
            if (spear != null) {
                spear.setTextureName(modId + ":" + itemName + "/spear." + itemName);
                ExpandedArmory.proxy.registerLongWeapon(spear);
            }
        }

        if (BalkonsWeaponMod.instance.modConfig.isEnabled("warhammer") && meleeFactory != null) {
            warhammer = meleeFactory.create(modId, "warhammer." + itemName,
                    new MeleeCompWarhammer(material), repairItem);
            if (warhammer != null) warhammer.setTextureName(modId + ":" + itemName + "/warhammer." + itemName);
        }

        return new WeaponCollection(
                battleaxe, boomerang, flail, halberd, katana, knife, musketWithBayonet, spear, warhammer);
    }

    public static void createWeaponRecipes(@NotNull WeaponCollection weapons,
                                           @NotNull Object stickItem, @NotNull Object materialItem) {
        // Battleaxe
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("battleaxe") && weapons.battleaxe != null)
            GameRegistry.addRecipe(new ShapedOreRecipe(new ItemStack(weapons.battleaxe), "###", "#X#", " X ",
                    'X', stickItem, '#', materialItem));
        // Boomerang
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("boomerang") && weapons.boomerang != null)
            GameRegistry.addRecipe(new ShapedOreRecipe(new ItemStack(weapons.boomerang), "XX#", "  X", "  X",
                    'X', "plankWood", '#', materialItem));
        // Flail
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("flail") && weapons.flail != null)
            GameRegistry.addRecipe(new ShapedOreRecipe(new ItemStack(weapons.flail), "  O", " XO", "X #",
                    'X', stickItem, 'O', Items.string, '#', materialItem));
        // Halberd
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("halberd") && weapons.halberd != null)
            GameRegistry.addRecipe(new ShapedOreRecipe(new ItemStack(weapons.halberd), " ##", " X#", "X  ",
                    'X', stickItem, '#', materialItem));
        // Katana
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("katana") && weapons.katana != null)
            GameRegistry.addRecipe(new ShapedOreRecipe(new ItemStack(weapons.katana), "  #", " # ", "X  ",
                    'X', stickItem, '#', materialItem));
        // Knife
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("knife") && weapons.knife != null) {
            GameRegistry.addRecipe(new ShapedOreRecipe(new ItemStack(weapons.knife), "#X",
                    'X', stickItem, '#', materialItem));
            GameRegistry.addRecipe(new ShapedOreRecipe(new ItemStack(weapons.knife), "#", "X",
                    'X', stickItem, '#', materialItem));
            // Musket with Bayonet
            if (BalkonsWeaponMod.instance.modConfig.isEnabled("musket") && weapons.musketWithBayonet != null)
                GameRegistry.addShapelessRecipe(new ItemStack(weapons.musketWithBayonet),
                        weapons.knife, BalkonsWeaponMod.musket);
        }
        // Spear
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("spear") && weapons.spear != null)
            GameRegistry.addRecipe(new ShapedOreRecipe(weapons.spear, "  #", " X ", "X  ",
                    'X', stickItem, '#', materialItem));
        // Warhammer
        if (BalkonsWeaponMod.instance.modConfig.isEnabled("warhammer") && weapons.warhammer != null)
            GameRegistry.addRecipe(new ShapedOreRecipe(weapons.warhammer, "#X#", "#X#", " X ",
                    'X', stickItem, '#', materialItem));
    }

}
