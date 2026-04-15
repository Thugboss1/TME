// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.baubles;

import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import thaumcraft.api.items.RechargeHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagInt;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aura.AuraHelper;
import thaumcraft.api.capabilities.IPlayerWarp;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.BaubleType;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import thaumcraft.api.items.IRechargable;
import baubles.api.IBauble;
import com.verdantartifice.thaumicwonders.common.items.base.ItemTW;

public class ItemCleansingCharm extends ItemTW implements IBauble, IRechargable
{
    protected static final int VIS_CAPACITY = 200;
    protected static final int MAX_PROGRESS = 72000;
    protected static final int ENERGY_PER_VIS = 359;
    
    public ItemCleansingCharm() {
        super("cleansing_charm");
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    public int getMaxCharge(final ItemStack stack, final EntityLivingBase player) {
        return 200;
    }
    
    public IRechargable.EnumChargeDisplay showInHud(final ItemStack stack, final EntityLivingBase player) {
        return IRechargable.EnumChargeDisplay.NORMAL;
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.CHARM;
    }
    
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase elb) {
        if (elb != null && elb instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)elb;
            final IPlayerWarp warp = ThaumcraftCapabilities.getWarp(player);
            if (warp.get(IPlayerWarp.EnumWarpType.NORMAL) > 0) {
                if (this.hasEnergy(itemstack)) {
                    this.incrementProgress(itemstack);
                    final int progress = this.getProgress(itemstack);
                    if (progress % 60 == 0) {
                        AuraHelper.polluteAura(player.field_70170_p, player.func_180425_c(), 0.1f, true);
                    }
                    if (progress >= 72000) {
                        ThaumcraftApi.internalMethods.addWarpToPlayer(player, -1, IPlayerWarp.EnumWarpType.NORMAL);
                        this.setProgress(itemstack, 0);
                    }
                }
                this.consumeEnergy(itemstack, (EntityLivingBase)player);
            }
        }
    }
    
    protected void incrementProgress(final ItemStack stack) {
        this.setProgress(stack, this.getProgress(stack) + 1);
    }
    
    protected int getProgress(final ItemStack stack) {
        if (stack.func_77942_o()) {
            return stack.func_77978_p().func_74762_e("progress");
        }
        return 0;
    }
    
    protected void setProgress(final ItemStack stack, final int progress) {
        stack.func_77983_a("progress", (NBTBase)new NBTTagInt(progress));
    }
    
    protected void consumeEnergy(final ItemStack stack, final EntityLivingBase player) {
        int energy = this.getEnergy(stack);
        if (energy > 0) {
            --energy;
        }
        else if (RechargeHelper.consumeCharge(stack, player, 1)) {
            energy = 359;
        }
        this.setEnergy(stack, energy);
    }
    
    protected int getEnergy(final ItemStack stack) {
        if (stack.func_77942_o()) {
            return stack.func_77978_p().func_74762_e("energy");
        }
        return 0;
    }
    
    protected void setEnergy(final ItemStack stack, final int energy) {
        stack.func_77983_a("energy", (NBTBase)new NBTTagInt(energy));
    }
    
    protected boolean hasEnergy(final ItemStack stack) {
        return this.getEnergy(stack) > 0 || RechargeHelper.getCharge(stack) > 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        final int percent = (int)(this.getProgress(stack) / 72000.0 * 100.0);
        tooltip.add(I18n.func_135052_a("item.thaumicwonders.cleansing_charm.tooltip.progress", new Object[] { percent }));
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.RARE;
    }
}
