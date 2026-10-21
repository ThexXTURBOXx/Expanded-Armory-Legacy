package com.mr208.ExpandedArmory.Items;

import ckathode.weaponmod.item.ItemMusket;
import ckathode.weaponmod.item.MeleeComponent;
import com.mr208.ExpandedArmory.IWeaponMaterialCheck;
import java.util.Objects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import org.jetbrains.annotations.NotNull;

public class ExArmItemMusket extends ItemMusket implements IWeaponMaterialCheck {

    private final int materialID;
    private final String repairMaterial;
    private final EnumRarity itemRarity;

    public ExArmItemMusket(String modId, String id, MeleeComponent meleeComponent, Item bayonetItem,
                           String repairMaterial) {
        this(modId, id, meleeComponent, bayonetItem, repairMaterial, EnumRarity.common);
    }

    public ExArmItemMusket(String modId, String id, MeleeComponent meleeComponent, Item bayonetItem,
                           String repairMaterial, EnumRarity rarity) {
        super(modId, id, meleeComponent, bayonetItem);
        this.materialID = meleeComponent.weaponMaterial.ordinal();
        this.repairMaterial = repairMaterial;
        this.itemRarity = rarity;
    }

    @Override
    public int getMaterialID() {
        return materialID;
    }

    public void applyEntityEffects(@NotNull ItemStack weapon, @NotNull EntityLivingBase victim,
                                   @NotNull EntityLivingBase attacker) {
    }

    @Override
    public boolean hitEntity(@NotNull ItemStack weapon, @NotNull EntityLivingBase victim,
                             @NotNull EntityLivingBase attacker) {
        applyEntityEffects(weapon, victim, attacker);
        return super.hitEntity(weapon, victim, attacker);
    }

    @Override
    public boolean getIsRepairable(ItemStack itemToBeRepaired, ItemStack repairMaterial) {
        for (int ores : OreDictionary.getOreIDs(repairMaterial)) {
            if (Objects.equals(OreDictionary.getOreName(ores), this.repairMaterial)) return true;
        }
        return super.getIsRepairable(itemToBeRepaired, repairMaterial);
    }

    @Override
    public EnumRarity getRarity(ItemStack par1) {
        return itemRarity;
    }

}
