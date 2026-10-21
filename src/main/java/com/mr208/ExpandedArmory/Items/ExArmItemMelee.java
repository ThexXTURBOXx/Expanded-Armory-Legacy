package com.mr208.ExpandedArmory.Items;

import ckathode.weaponmod.entity.projectile.EntityMaterialProjectile;
import ckathode.weaponmod.item.ItemHitEffect;
import ckathode.weaponmod.item.ItemMelee;
import ckathode.weaponmod.item.MeleeComponent;
import com.mr208.ExpandedArmory.IWeaponMaterialCheck;
import java.util.Objects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MovingObjectPosition;
import net.minecraftforge.oredict.OreDictionary;
import org.jetbrains.annotations.NotNull;

public class ExArmItemMelee extends ItemMelee implements ItemHitEffect, IWeaponMaterialCheck {

    private final int materialID;
    private final String repairMaterial;
    private final EnumRarity itemRarity;

    public ExArmItemMelee(String modId, String id, MeleeComponent meleeComponent, String repairMaterial) {
        this(modId, id, meleeComponent, repairMaterial, EnumRarity.common);
    }

    public ExArmItemMelee(String modId, String id, MeleeComponent meleeComponent, String repairMaterial,
                          EnumRarity rarity) {
        super(modId, id, meleeComponent);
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
    public void onHitEntity(EntityMaterialProjectile entity, MovingObjectPosition mop) {
        ItemStack weapon = entity.getWeapon();
        Entity victim = mop.entityHit;
        Entity attacker = entity.getThrower();
        if (victim instanceof EntityLivingBase && attacker instanceof EntityLivingBase) {
            applyEntityEffects(weapon, (EntityLivingBase) victim, (EntityLivingBase) attacker);
        }
    }

    @Override
    public void onHitBlock(EntityMaterialProjectile entity, MovingObjectPosition mop) {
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