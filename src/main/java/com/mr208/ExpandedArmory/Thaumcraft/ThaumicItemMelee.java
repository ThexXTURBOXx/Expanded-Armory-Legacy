package com.mr208.ExpandedArmory.Thaumcraft;

import ckathode.weaponmod.item.MeleeComponent;
import com.mr208.ExpandedArmory.Items.ExArmItemMelee;
import net.minecraft.item.EnumRarity;
import thaumcraft.api.IRepairable;

public class ThaumicItemMelee extends ExArmItemMelee implements IRepairable {

    public ThaumicItemMelee(String modId, String id, MeleeComponent meleeComponent, String repairMaterial) {
        this(modId, id, meleeComponent, repairMaterial, EnumRarity.uncommon);
    }

    public ThaumicItemMelee(String modId, String id, MeleeComponent meleeComponent, String repairMaterial,
                            EnumRarity rarity) {
        super(modId, id, meleeComponent, repairMaterial, rarity);
    }

}
