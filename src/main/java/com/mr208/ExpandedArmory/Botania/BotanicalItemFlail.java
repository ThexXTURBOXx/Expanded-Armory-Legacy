package com.mr208.ExpandedArmory.Botania;

import com.mr208.ExpandedArmory.Items.ExArmItemFlail;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.api.mana.ManaItemHandler;

public class BotanicalItemFlail extends ExArmItemFlail implements IManaUsingItem {

    public static final int MANA_PER_DMG = 51;

    public BotanicalItemFlail(String modId, String id, ToolMaterial toolMaterial, String repairMaterial) {
        super(modId, id, toolMaterial, repairMaterial);
    }

    public BotanicalItemFlail(String modId, String id, ToolMaterial toolMaterial, String repairMaterial,
                              EnumRarity rarity) {
        super(modId, id, toolMaterial, repairMaterial, rarity);
    }

    @Override
    public void applyEntityEffects(@NotNull ItemStack weapon, @NotNull EntityLivingBase victim,
                                   @NotNull EntityLivingBase attacker) {
        if (usesMana(weapon)) ManaHelper.damageItem(weapon, 1, attacker, MANA_PER_DMG);
    }

    @Override
    public boolean onBlockDestroyed(ItemStack itemWeapon, World world, Block block, int x, int y, int z,
                                    EntityLivingBase player) {
        if (usesMana(itemWeapon) && block.getBlockHardness(world, x, y, z) != 0f)
            ManaHelper.damageItem(itemWeapon, 1, player, MANA_PER_DMG);
        return super.onBlockDestroyed(itemWeapon, world, block, x, y, z, player);
    }

    @Override
    public boolean usesMana(ItemStack stack) {
        return true;
    }

    @Override
    public void onUpdate(@NotNull ItemStack weapon, World world, @NotNull Entity player, int num, boolean bool) {
        super.onUpdate(weapon, world, player, num, bool);
        if (!world.isRemote && player instanceof EntityPlayer && weapon.getItemDamage() > 0 &&
            ManaItemHandler.requestManaExactForTool(weapon, (EntityPlayer) player, MANA_PER_DMG * 2, true))
            weapon.setItemDamage(weapon.getItemDamage() - 1);
    }

}
