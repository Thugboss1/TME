// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.items;

import com.zeitheron.hammercore.utils.energy.IPowerStorage;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import com.zeitheron.hammercore.internal.capabilities.ItemCapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.command.CommandTimeToTicks;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.math.MathHelper;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.energy.IPowerContainerItem;
import net.minecraft.item.Item;

public class ItemFEBase extends Item implements IPowerContainerItem
{
    protected int maxFE;
    protected int maxExtract;
    protected int maxReceive;
    protected int durabilityRGB;
    
    public ItemFEBase(final int maxFE) {
        this.durabilityRGB = 16720418;
        this.maxFE = maxFE;
        this.func_77625_d(1);
        this.func_77656_e(255);
    }
    
    public int getMaxFE() {
        return this.maxFE;
    }
    
    public int getMaxExtract() {
        return this.maxExtract;
    }
    
    public int getMaxReceive() {
        return this.maxReceive;
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        final float damage = Math.max(0.0f, (stack.func_77958_k() - stack.func_77952_i()) / (float)stack.func_77958_k());
        int target = (int)(damage * 255.0f);
        target |= (target << 16 | target << 8);
        return MathHelper.func_180188_d(target, this.durabilityRGB);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (!this.func_194125_a(tab)) {
            return;
        }
        ItemStack stack = new ItemStack((Item)this);
        subItems.add((Object)stack);
        this.setFE(stack, 0);
        stack = new ItemStack((Item)this);
        subItems.add((Object)stack);
        this.setFE(stack, this.maxFE);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        final int fe = this.getEnergyStored(stack);
        tooltip.add(I18n.func_135052_a("info.hammercore:energy_stored", new Object[0]) + ": " + CommandTimeToTicks.fancyFormat(fe));
    }
    
    public ItemCapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        final ItemCapabilityProvider provider = new ItemCapabilityProvider();
        provider.putCapability((net.minecraftforge.common.capabilities.Capability<ItemEnergyHolder>)CapabilityEnergy.ENERGY, new ItemEnergyHolder(stack));
        return provider;
    }
    
    public void setFE(final ItemStack stack, final int fe) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74768_a("EnergyStored", fe);
        stack.func_77964_b(com.zeitheron.hammercore.utils.math.MathHelper.clip((int)(256.0 - fe / (double)this.maxFE * 255.0), 0, this.func_77612_l()));
    }
    
    public int receiveEnergy(final ItemStack stack, final int maxReceive, final boolean simulate) {
        if (this.maxReceive <= 0) {
            return 0;
        }
        final int energy = this.getEnergyStored(stack);
        final int energyReceived = Math.min(this.maxFE - energy, Math.min(this.maxReceive, maxReceive));
        if (!simulate) {
            this.setFE(stack, energy + energyReceived);
        }
        return energyReceived;
    }
    
    public int extractEnergy(final ItemStack stack, final int maxExtract, final boolean simulate) {
        if (this.maxExtract <= 0) {
            return 0;
        }
        final int energy = this.getEnergyStored(stack);
        final int energyExtracted = Math.min(energy, Math.min(this.maxExtract, maxExtract));
        if (!simulate) {
            this.setFE(stack, energy - energyExtracted);
        }
        return energyExtracted;
    }
    
    public int getEnergyStored(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return stack.func_77978_p().func_74762_e("EnergyStored");
    }
    
    public int getMaxEnergyStored(final ItemStack stack) {
        return this.maxFE;
    }
    
    public class ItemEnergyHolder implements IEnergyStorage, IPowerStorage
    {
        public final ItemStack stack;
        
        public ItemEnergyHolder(final ItemStack stack) {
            this.stack = stack;
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            return ItemFEBase.this.receiveEnergy(this.stack, maxReceive, simulate);
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            return ItemFEBase.this.extractEnergy(this.stack, maxExtract, simulate);
        }
        
        public int getEnergyStored() {
            return ItemFEBase.this.getEnergyStored(this.stack);
        }
        
        public int getMaxEnergyStored() {
            return ItemFEBase.this.maxFE;
        }
        
        public boolean canExtract() {
            return ItemFEBase.this.maxExtract > 0;
        }
        
        public boolean canReceive() {
            return ItemFEBase.this.maxReceive > 0;
        }
    }
}
