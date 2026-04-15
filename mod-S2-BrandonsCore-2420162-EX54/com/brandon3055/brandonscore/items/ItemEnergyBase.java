// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.items;

import com.brandon3055.brandonscore.lib.EnergyContainerWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.brandonscore.utils.InfoHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import cofh.redstoneflux.api.IEnergyContainerItem;

public class ItemEnergyBase extends ItemBCore implements IEnergyContainerItem
{
    private int capacity;
    private int receive;
    private int extract;
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)this));
            final ItemStack stack = new ItemStack((Item)this);
            this.setEnergy(stack, this.getCapacity(stack));
            subItems.add((Object)stack);
        }
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return oldStack.func_77973_b() != newStack.func_77973_b();
    }
    
    public void setEnergyStats(final int capacity, final int receive, final int extract) {
        this.capacity = capacity;
        this.receive = receive;
        this.extract = extract;
    }
    
    public int getCapacity(final ItemStack stack) {
        return this.capacity;
    }
    
    public int getMaxReceive(final ItemStack stack) {
        return this.receive;
    }
    
    public int getMaxExtract(final ItemStack stack) {
        return this.extract;
    }
    
    public int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        int energy = ItemNBTHelper.getInteger(container, "Energy", 0);
        final int energyReceived = Math.min(this.getCapacity(container) - energy, Math.min(this.getMaxReceive(container), maxReceive));
        if (!simulate) {
            energy += energyReceived;
            ItemNBTHelper.setInteger(container, "Energy", energy);
        }
        return energyReceived;
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        int energy = ItemNBTHelper.getInteger(container, "Energy", 0);
        final int energyExtracted = Math.min(energy, Math.min(this.getMaxExtract(container), maxExtract));
        if (!simulate) {
            energy -= energyExtracted;
            ItemNBTHelper.setInteger(container, "Energy", energy);
        }
        return energyExtracted;
    }
    
    public int getEnergyStored(final ItemStack container) {
        return ItemNBTHelper.getInteger(container, "Energy", 0);
    }
    
    public int getMaxEnergyStored(final ItemStack container) {
        return this.getCapacity(container);
    }
    
    public void setEnergy(final ItemStack container, int energy) {
        if (energy > this.getCapacity(container)) {
            energy = this.getCapacity(container);
        }
        else if (energy < 0) {
            energy = 0;
        }
        ItemNBTHelper.setInteger(container, "Energy", energy);
    }
    
    public void modifyEnergy(final ItemStack container, final int modify) {
        int energy = ItemNBTHelper.getInteger(container, "Energy", 0);
        energy += modify;
        if (energy > this.getCapacity(container)) {
            energy = this.getCapacity(container);
        }
        else if (energy < 0) {
            energy = 0;
        }
        ItemNBTHelper.setInteger(container, "Energy", energy);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return this.getEnergyStored(stack) != this.getMaxEnergyStored(stack);
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - this.getEnergyStored(stack) / (double)this.getMaxEnergyStored(stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        InfoHelper.addEnergyInfo(stack, tooltip);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new EnergyContainerWrapper(stack);
    }
}
