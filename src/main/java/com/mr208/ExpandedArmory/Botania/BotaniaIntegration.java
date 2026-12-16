package com.mr208.ExpandedArmory.Botania;

import ckathode.weaponmod.entity.projectile.MaterialRegistry;
import com.mr208.ExpandedArmory.CustomMaterials;
import com.mr208.ExpandedArmory.ExpandedArmory;
import com.mr208.ExpandedArmory.Util.AccessHelper;
import com.mr208.ExpandedArmory.WeaponBuilder;
import com.mr208.ExpandedArmory.WeaponCollection;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.ShapedOreRecipe;
import vazkii.botania.common.item.ModItems;

import static com.mr208.ExpandedArmory.ExArmRef.MOD_ID;

public class BotaniaIntegration {

    public static WeaponCollection manasteelWeapons;
    public static Item crowbarManasteel;

    public static void initBotania() {
        if (ExpandedArmory.instance.config().enableManaSteel) initManasteel();
    }

    private static void initManasteel() {
        Item.ToolMaterial manaSteel = AccessHelper.getMaterialSafely("MANASTEEL");
        if (manaSteel == null) return;

        MaterialRegistry.registerCustomProjectileMaterial(new CustomMaterials(manaSteel, 0x7DC3E5FF));
        ItemStack manasteelIS = new ItemStack(ModItems.manaResource, 1, 0);
        if (manaSteel.customCraftingMaterial == null)
            manaSteel.setRepairItem(manasteelIS);

        manasteelWeapons = new WeaponBuilder("manasteel", manaSteel, "ingotManasteel")
                .withMelee(BotanicalItemMelee::new)
                .withFlail(BotanicalItemFlail::new)
                .withMusket(BotanicalItemMusket::new)
                .registerWithRecipes("livingwoodTwig", "ingotManasteel");

        if (Loader.isModLoaded("Railcraft")) {
            crowbarManasteel = new BotanicalItemCrowbar(manaSteel, "manasteel",
                    "ingotManasteel").setTextureName(MOD_ID + ":manasteel/crowbar.manasteel");
            GameRegistry.registerItem(crowbarManasteel, "crowbar.manasteel", MOD_ID);
            GameRegistry.addRecipe(new ShapedOreRecipe(new ItemStack(crowbarManasteel).copy(), " d#", "d#d", "#d ",
                    'd', "dyeRed", '#', "ingotManasteel"));
        }
    }

}
