// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.baubles;

import net.minecraft.entity.EntityLivingBase;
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
import net.minecraft.item.ItemStack;
import cofh.redstoneflux.api.IEnergyContainerItem;

public class EnergyBauble extends BasicBauble implements IEnergyContainerItem
{
    protected int getCapacity(final ItemStack stack) {
        return 0;
    }
    
    protected int getMaxReceive(final ItemStack stack) {
        return 0;
    }
    
    public int extractEnergy(final ItemStack container, final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored(final ItemStack stack) {
        return ItemNBTHelper.getInteger(stack, "Energy", 0);
    }
    
    public int getMaxEnergyStored(final ItemStack stack) {
        return this.getCapacity(stack);
    }
    
    public void modifyEnergy(final ItemStack stack, final int modify) {
        int energy = ItemNBTHelper.getInteger(stack, "Energy", 0);
        energy += modify;
        if (energy > this.getCapacity(stack)) {
            energy = this.getCapacity(stack);
        }
        else if (energy < 0) {
            energy = 0;
        }
        ItemNBTHelper.setInteger(stack, "Energy", energy);
    }
    
    public int receiveEnergy(final ItemStack stack, final int maxReceive, final boolean simulate) {
        int energy = ItemNBTHelper.getInteger(stack, "Energy", 0);
        final int energyReceived = Math.min(this.getCapacity(stack) - energy, Math.min(this.getMaxReceive(stack), maxReceive));
        if (!simulate) {
            energy += energyReceived;
            ItemNBTHelper.setInteger(stack, "Energy", energy);
        }
        return energyReceived;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        if (this.getMaxEnergyStored(stack) > 0) {
            return 1.0 - this.getEnergyStored(stack) / (double)this.getMaxEnergyStored(stack);
        }
        return 1.0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        if (this.getMaxEnergyStored(stack) > 0) {
            InfoHelper.addEnergyInfo(stack, (List)tooltip);
        }
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new EnergyContainerWrapper(stack);
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "Equipped", false) && this.getEnergyStored(stack) > 0;
    }
    
    @Override
    public void onEquipped(final ItemStack stack, final EntityLivingBase player) {
        ItemNBTHelper.setBoolean(stack, "Equipped", true);
        super.onEquipped(stack, player);
    }
    
    @Override
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        ItemNBTHelper.setBoolean(stack, "Equipped", false);
        super.onUnequipped(stack, player);
    }
}
