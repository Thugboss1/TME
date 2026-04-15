// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import ic2.api.reactor.IReactor;
import com.zuxelus.energycontrol.crossmod.IC2ReactorHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.item.Item;

public class ItemThermometer extends Item
{
    public ItemThermometer() {
        this.func_77656_e(102);
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    protected boolean canTakeDamage(final ItemStack itemstack, final int i) {
        return true;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (!(player instanceof EntityPlayerMP)) {
            return EnumActionResult.PASS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_190926_b()) {
            return EnumActionResult.PASS;
        }
        if (!this.canTakeDamage(stack, 2)) {
            return EnumActionResult.PASS;
        }
        IReactor reactor = IC2ReactorHelper.getReactorAround(world, pos);
        if (reactor == null) {
            reactor = IC2ReactorHelper.getReactor3x3(world, pos);
        }
        if (reactor != null) {
            this.messagePlayer(player, reactor);
            this.damage(stack, 1, player);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    protected void messagePlayer(final EntityPlayer player, final IReactor reactor) {
        player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.ec.Thermo", new Object[] { reactor.getHeat() }));
    }
    
    protected void damage(final ItemStack stack, final int i, final EntityPlayer player) {
        stack.func_77972_a(10, (EntityLivingBase)player);
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return false;
    }
}
