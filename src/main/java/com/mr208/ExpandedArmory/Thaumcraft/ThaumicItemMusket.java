package com.mr208.ExpandedArmory.Thaumcraft;

import ckathode.weaponmod.item.MeleeComponent;
import com.mr208.ExpandedArmory.Items.ExArmItemMusket;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import thaumcraft.api.IRepairable;

public class ThaumicItemMusket extends ExArmItemMusket implements IRepairable {

    public ThaumicItemMusket(String modId, String id, MeleeComponent meleeComponent, Item bayonetItem,
                             String repairMaterial) {
        this(modId, id, meleeComponent, bayonetItem, repairMaterial, EnumRarity.uncommon);
    }

    public ThaumicItemMusket(String modId, String id, MeleeComponent meleeComponent, Item bayonetItem,
                             String repairMaterial, EnumRarity rarity) {
        super(modId, id, meleeComponent, bayonetItem, repairMaterial, rarity);
    }

}
