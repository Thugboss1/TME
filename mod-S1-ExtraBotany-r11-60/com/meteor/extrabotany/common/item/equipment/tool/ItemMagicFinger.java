// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.PotionEffect;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.mana.ManaItemHandler;
import vazkii.botania.common.block.tile.mana.TilePool;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.meteor.extrabotany.api.item.IAdvancementRequired;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemMagicFinger extends ItemMod implements IAdvancementRequired
{
    public ItemMagicFinger() {
        super("magicfinger");
        this.func_77625_d(1);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te instanceof TilePool) {
            final TilePool p = (TilePool)te;
            if (!p.isFull()) {
                final int manaToUse = Math.min(10000, p.manaCap - p.getCurrentMana());
                if (ManaItemHandler.requestManaExact(player.func_184586_b(hand), player, manaToUse, true)) {
                    p.recieveMana(manaToUse);
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        target.func_70690_d(new PotionEffect(ModPotions.healreverse, 60));
        return true;
    }
    
    @Override
    public ResourceLocation getRequiredAdvancementId(final ItemStack stack) {
        return LibAdvancements.MAGIC_FINGER_GET_ID;
    }
}
