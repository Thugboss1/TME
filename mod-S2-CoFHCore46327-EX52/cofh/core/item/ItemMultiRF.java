// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item;

import cofh.redstoneflux.util.EnergyContainerItemWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.init.CoreEnchantments;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.enchantment.Enchantment;
import cofh.core.util.helpers.EnergyHelper;
import net.minecraft.item.ItemStack;
import cofh.api.item.IMultiModeItem;
import cofh.redstoneflux.api.IEnergyContainerItem;
import cofh.api.item.IColorableItem;

public abstract class ItemMultiRF extends ItemMulti implements IColorableItem, IEnchantableItem, IEnergyContainerItem, IMultiModeItem
{
    public static final int CAPACITY_MIN = 10000;
    public static final int CAPACITY_MAX = 10000000;
    public static final int XFER_MIN = 100;
    public static final int XFER_MAX = 1000000;
    
    public ItemMultiRF(final String modName) {
        super(modName);
    }
    
    public ItemStack setDefaultTag(final ItemStack stack, final int energy) {
        return EnergyHelper.setDefaultEnergyTag(stack, energy);
    }
    
    public boolean canApplyAtEnchantingTable(final ItemStack stack, final Enchantment enchantment) {
        return !EnumEnchantmentType.BREAKABLE.equals((Object)enchantment.field_77351_y) && super.canApplyAtEnchantingTable(stack, enchantment);
    }
    
    @Override
    public boolean func_77645_m() {
        return true;
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return super.shouldCauseReequipAnimation(oldStack, newStack, slotChanged) && (slotChanged || this.getEnergyStored(oldStack) > 0 != this.getEnergyStored(newStack) > 0);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return !ItemMulti.isCreative(stack) && this.getEnergyStored(stack) > 0;
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        return 13635600;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            this.setDefaultTag(stack, 0);
        }
        return MathHelper.clamp(1.0 - stack.func_77978_p().func_74762_e("Energy") / (double)this.getMaxEnergyStored(stack), 0.0, 1.0);
    }
    
    protected abstract int getCapacity(final ItemStack p0);
    
    protected abstract int getReceive(final ItemStack p0);
    
    @Override
    public boolean canEnchant(final ItemStack stack, final Enchantment enchantment) {
        return !ItemMulti.isCreative(stack) && enchantment == CoreEnchantments.holding;
    }
    
    public int receiveEnergy(final ItemStack container, final int maxReceive, final boolean simulate) {
        if (container.func_77978_p() == null) {
            this.setDefaultTag(container, 0);
        }
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int receive = Math.min(maxReceive, Math.min(this.getMaxEnergyStored(container) - stored, this.getReceive(container)));
        if (!simulate && !ItemMulti.isCreative(container)) {
            stored += receive;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return receive;
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        if (container.func_77978_p() == null) {
            this.setDefaultTag(container, 0);
        }
        if (ItemMulti.isCreative(container)) {
            return maxExtract;
        }
        int stored = Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
        final int extract = Math.min(maxExtract, stored);
        if (!simulate) {
            stored -= extract;
            container.func_77978_p().func_74768_a("Energy", stored);
        }
        return extract;
    }
    
    public int getEnergyStored(final ItemStack container) {
        if (container.func_77978_p() == null) {
            this.setDefaultTag(container, 0);
        }
        return Math.min(container.func_77978_p().func_74762_e("Energy"), this.getMaxEnergyStored(container));
    }
    
    public int getMaxEnergyStored(final ItemStack container) {
        return this.getCapacity(container);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new EnergyContainerItemWrapper(stack, (IEnergyContainerItem)this);
    }
}
