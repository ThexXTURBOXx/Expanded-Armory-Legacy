package com.mr208.ExpandedArmory.Thaumcraft;

import com.mr208.ExpandedArmory.Items.ExArmItemFlail;
import net.minecraft.item.EnumRarity;
import thaumcraft.api.IRepairable;

public class ThaumicItemFlail extends ExArmItemFlail implements IRepairable {

    public ThaumicItemFlail(String modId, String id, ToolMaterial toolMaterial, String repairMaterial) {
        this(modId, id, toolMaterial, repairMaterial, EnumRarity.uncommon);
    }

    public ThaumicItemFlail(String modId, String id, ToolMaterial toolMaterial, String repairMaterial,
                            EnumRarity rarity) {
        super(modId, id, toolMaterial, repairMaterial, rarity);
    }

}