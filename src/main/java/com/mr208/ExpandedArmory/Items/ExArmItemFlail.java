package com.mr208.ExpandedArmory.Items;

import ckathode.weaponmod.item.ItemFlail;
import ckathode.weaponmod.item.MeleeCompNone;
import ckathode.weaponmod.item.MeleeComponent;
import com.mr208.ExpandedArmory.IWeaponMaterialCheck;
import java.util.Objects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import org.jetbrains.annotations.NotNull;

public class ExArmItemFlail extends ItemFlail implements IWeaponMaterialCheck {

    private final int materialID;
    private final String repairMaterial;

    public ExArmItemFlail(String modId, String id, ToolMaterial toolMaterial, String repairMaterial) {
        this(modId, id, new MeleeCompNone(toolMaterial), repairMaterial);
    }

    public ExArmItemFlail(String modId, String id, MeleeComponent meleeComponent, String repairMaterial) {
        super(modId, id, meleeComponent);
        this.materialID = meleeComponent.weaponMaterial.ordinal();
        this.repairMaterial = repairMaterial;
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

}
