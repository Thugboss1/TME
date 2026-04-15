// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.compat.baubles;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.util.ResourceLocation;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraft.nbt.NBTBase;
import baubles.api.cap.BaublesCapabilities;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import com.buuz135.industrial.proxy.event.MeatFeederTickHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import baubles.api.IBauble;

public class MeatFeederBauble implements IBauble, ICapabilitySerializable<NBTTagCompound>
{
    public BaubleType getBaubleType(final ItemStack itemStack) {
        return BaubleType.HEAD;
    }
    
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
        if (player instanceof EntityPlayer) {
            MeatFeederTickHandler.meatTick(itemstack, (EntityPlayer)player);
        }
    }
    
    public void onEquipped(final ItemStack itemstack, final EntityLivingBase player) {
    }
    
    public void onUnequipped(final ItemStack itemstack, final EntityLivingBase player) {
    }
    
    public boolean canEquip(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
    
    public boolean canUnequip(final ItemStack itemstack, final EntityLivingBase player) {
        return true;
    }
    
    public boolean willAutoSync(final ItemStack itemstack, final EntityLivingBase player) {
        return false;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == BaublesCapabilities.CAPABILITY_ITEM_BAUBLE;
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((capability == BaublesCapabilities.CAPABILITY_ITEM_BAUBLE) ? this : null);
    }
    
    public NBTTagCompound serializeNBT() {
        return new NBTTagCompound();
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
    }
    
    public static class Event
    {
        @SubscribeEvent
        public void onAttachCapability(final AttachCapabilitiesEvent<ItemStack> event) {
            if (((ItemStack)event.getObject()).func_77973_b().equals(ItemRegistry.meatFeederItem)) {
                event.addCapability(new ResourceLocation("industrialforegoing", "meat_feeder"), (ICapabilityProvider)new MeatFeederBauble());
            }
        }
    }
}
