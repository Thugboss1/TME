// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import mekanism.common.integration.forgeenergy.ForgeEnergyItemWrapper;
import mekanism.common.integration.tesla.TeslaItemWrapper;
import mekanism.common.capabilities.ItemCapabilityWrapper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.integration.ic2.IC2ItemManager;
import ic2.api.item.IElectricItemManager;
import mekanism.common.integration.redstoneflux.RFIntegration;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraftforge.fml.common.Optional;
import cofh.redstoneflux.api.IEnergyContainerItem;
import ic2.api.item.ISpecialElectricItem;
import mekanism.api.energy.IEnergizedItem;

@Optional.InterfaceList({ @Optional.Interface(iface = "ic2.api.item.ISpecialElectricItem", modid = "ic2"), @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyContainerItem", modid = "redstoneflux"), @Optional.Interface(iface = "ic2.api.item.ISpecialElectricItem", modid = "ic2") })
public class ItemEnergized extends ItemMekanism implements IEnergizedItem, ISpecialElectricItem, IEnergyContainerItem
{
    public double MAX_ELECTRICITY;
    
    public ItemEnergized(final double maxElectricity) {
        this.MAX_ELECTRICITY = maxElectricity;
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        return 1.0 - this.getEnergy(stack) / this.getMaxEnergy(stack);
    }
    
    public int getRGBDurabilityForDisplay(@Nonnull final ItemStack stack) {
        return MathHelper.func_181758_c(Math.max(0.0f, (float)(1.0 - this.getDurabilityForDisplay(stack))) / 3.0f, 1.0f, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        list.add(EnumColor.AQUA + LangUtils.localize("tooltip.storedEnergy") + ": " + EnumColor.GREY + MekanismUtils.getEnergyDisplay(this.getEnergy(itemstack), this.getMaxEnergy(itemstack)));
    }
    
    public ItemStack getUnchargedItem() {
        return new ItemStack((Item)this);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tabs, @Nonnull final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(tabs)) {
            return;
        }
        final ItemStack discharged = new ItemStack((Item)this);
        list.add((Object)discharged);
        final ItemStack charged = new ItemStack((Item)this);
        this.setEnergy(charged, ((IEnergizedItem)charged.func_77973_b()).getMaxEnergy(charged));
        list.add((Object)charged);
    }
    
    @Override
    public double getEnergy(final ItemStack itemStack) {
        return ItemDataUtils.getDouble(itemStack, "energyStored");
    }
    
    @Override
    public void setEnergy(final ItemStack itemStack, final double amount) {
        ItemDataUtils.setDouble(itemStack, "energyStored", Math.max(Math.min(amount, this.getMaxEnergy(itemStack)), 0.0));
    }
    
    @Override
    public double getMaxEnergy(final ItemStack itemStack) {
        return this.MAX_ELECTRICITY;
    }
    
    @Override
    public double getMaxTransfer(final ItemStack itemStack) {
        return this.getMaxEnergy(itemStack) * 0.005;
    }
    
    @Override
    public boolean canReceive(final ItemStack itemStack) {
        return this.getMaxEnergy(itemStack) - this.getEnergy(itemStack) > 0.0;
    }
    
    @Override
    public boolean canSend(final ItemStack itemStack) {
        return this.getEnergy(itemStack) > 0.0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int receiveEnergy(final ItemStack theItem, final int energy, final boolean simulate) {
        if (this.canReceive(theItem)) {
            final double energyNeeded = this.getMaxEnergy(theItem) - this.getEnergy(theItem);
            final double toReceive = Math.min(RFIntegration.fromRF(energy), energyNeeded);
            if (!simulate) {
                this.setEnergy(theItem, this.getEnergy(theItem) + toReceive);
            }
            return RFIntegration.toRF(toReceive);
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int extractEnergy(final ItemStack theItem, final int energy, final boolean simulate) {
        if (this.canSend(theItem)) {
            final double energyRemaining = this.getEnergy(theItem);
            final double toSend = Math.min(RFIntegration.fromRF(energy), energyRemaining);
            if (!simulate) {
                this.setEnergy(theItem, this.getEnergy(theItem) - toSend);
            }
            return RFIntegration.toRF(toSend);
        }
        return 0;
    }
    
    public int getEnergyStored(final ItemStack theItem) {
        return RFIntegration.toRF(this.getEnergy(theItem));
    }
    
    public int getMaxEnergyStored(final ItemStack theItem) {
        return RFIntegration.toRF(this.getMaxEnergy(theItem));
    }
    
    @Optional.Method(modid = "ic2")
    public IElectricItemManager getManager(final ItemStack itemStack) {
        return (IElectricItemManager)IC2ItemManager.getManager(this);
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound nbt) {
        return (ICapabilityProvider)new ItemCapabilityWrapper(stack, new ItemCapabilityWrapper.ItemCapability[] { new TeslaItemWrapper(), new ForgeEnergyItemWrapper() });
    }
}
