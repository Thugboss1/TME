// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraft.util.math.Vec3i;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.Mekanism;
import ic2.api.energy.tile.IEnergyEmitter;
import mekanism.common.util.InventoryUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.common.base.IAdvancedBoundingBlock;
import net.minecraftforge.fml.common.Optional;
import mekanism.api.IConfigCardAccess;
import mekanism.common.integration.computer.IComputerIntegration;
import cofh.redstoneflux.api.IEnergyProvider;
import cofh.redstoneflux.api.IEnergyReceiver;
import mekanism.api.energy.IStrictEnergyAcceptor;
import ic2.api.energy.tile.IEnergySink;
import net.minecraft.inventory.ISidedInventory;

@Optional.InterfaceList({ @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyProvider", modid = "redstoneflux"), @Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyReceiver", modid = "redstoneflux"), @Optional.Interface(iface = "ic2.api.energy.tile.IEnergySink", modid = "ic2") })
public class TileEntityAdvancedBoundingBlock extends TileEntityBoundingBlock implements ISidedInventory, IEnergySink, IStrictEnergyAcceptor, IEnergyReceiver, IEnergyProvider, IComputerIntegration, IConfigCardAccess.ISpecialConfigData
{
    public boolean func_191420_l() {
        final IAdvancedBoundingBlock inv = this.getInv();
        return inv == null || inv.func_191420_l();
    }
    
    public int func_70302_i_() {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return 0;
        }
        return inv.func_70302_i_();
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int i) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return ItemStack.field_190927_a;
        }
        return inv.func_70301_a(i);
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int i, final int j) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return ItemStack.field_190927_a;
        }
        return inv.func_70298_a(i, j);
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int i) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return ItemStack.field_190927_a;
        }
        return inv.func_70304_b(i);
    }
    
    public void func_70299_a(final int i, @Nonnull final ItemStack itemstack) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return;
        }
        inv.func_70299_a(i, itemstack);
    }
    
    @Nonnull
    public String func_70005_c_() {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return "null";
        }
        return inv.func_70005_c_();
    }
    
    public boolean func_145818_k_() {
        final IAdvancedBoundingBlock inv = this.getInv();
        return inv != null && inv.func_145818_k_();
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public int func_70297_j_() {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return 0;
        }
        return inv.func_70297_j_();
    }
    
    public boolean func_70300_a(@Nonnull final EntityPlayer entityplayer) {
        final IAdvancedBoundingBlock inv = this.getInv();
        return inv != null && inv.func_70300_a(entityplayer);
    }
    
    public void func_174889_b(@Nonnull final EntityPlayer player) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return;
        }
        inv.func_174889_b(player);
    }
    
    public void func_174886_c(@Nonnull final EntityPlayer player) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return;
        }
        inv.func_174886_c(player);
    }
    
    public boolean func_94041_b(final int i, @Nonnull final ItemStack itemstack) {
        final IAdvancedBoundingBlock inv = this.getInv();
        return inv != null && inv.func_94041_b(i, itemstack);
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return InventoryUtils.EMPTY;
        }
        return inv.func_180463_a(side);
    }
    
    public boolean func_180462_a(final int i, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        final IAdvancedBoundingBlock inv = this.getInv();
        return inv != null && inv.func_180462_a(i, itemstack, side);
    }
    
    public boolean func_180461_b(final int i, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        final IAdvancedBoundingBlock inv = this.getInv();
        return inv != null && inv.func_180461_b(i, itemstack, side);
    }
    
    @Optional.Method(modid = "ic2")
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing direction) {
        final IAdvancedBoundingBlock inv = this.getInv();
        return inv != null && inv.acceptsEnergyFrom(emitter, direction);
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null || !this.canReceiveEnergy(from)) {
            return 0;
        }
        return inv.receiveEnergy(from, maxReceive, simulate);
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return 0;
        }
        return inv.extractEnergy(from, maxExtract, simulate);
    }
    
    @Optional.Method(modid = "redstoneflux")
    public boolean canConnectEnergy(final EnumFacing from) {
        return this.canReceiveEnergy(from);
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getEnergyStored(final EnumFacing from) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return 0;
        }
        return inv.getEnergyStored(from);
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getMaxEnergyStored(final EnumFacing from) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return 0;
        }
        return inv.getMaxEnergyStored(from);
    }
    
    public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null || !this.canReceiveEnergy(side)) {
            return 0.0;
        }
        return inv.acceptEnergy(side, amount, simulate);
    }
    
    public boolean canReceiveEnergy(final EnumFacing side) {
        final IAdvancedBoundingBlock inv = this.getInv();
        return inv != null && inv.canBoundReceiveEnergy(this.func_174877_v(), side);
    }
    
    @Optional.Method(modid = "ic2")
    public double getDemandedEnergy() {
        final IAdvancedBoundingBlock inv = this.getInv();
        return (inv == null) ? 0.0 : inv.getDemandedEnergy();
    }
    
    @Optional.Method(modid = "ic2")
    public double injectEnergy(final EnumFacing directionFrom, final double amount, final double voltage) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null || !this.canReceiveEnergy(directionFrom)) {
            return amount;
        }
        return inv.injectEnergy(directionFrom, amount, voltage);
    }
    
    @Optional.Method(modid = "ic2")
    public int getSinkTier() {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return 0;
        }
        return inv.getSinkTier();
    }
    
    public IAdvancedBoundingBlock getInv() {
        final TileEntity tile = this.getMainTile();
        if (tile == null) {
            return null;
        }
        if (!(tile instanceof IAdvancedBoundingBlock)) {
            Mekanism.logger.error("Found tile {} instead of an IAdvancedBoundingBlock, at {}. Multiblock cannot function", (Object)tile, (Object)this.getMainPos());
            return null;
        }
        return (IAdvancedBoundingBlock)tile;
    }
    
    @Override
    public void onPower() {
        super.onPower();
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv != null) {
            inv.onPower();
        }
    }
    
    @Override
    public void onNoPower() {
        super.onNoPower();
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv != null) {
            inv.onNoPower();
        }
    }
    
    public String[] getMethods() {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return new String[0];
        }
        return inv.getMethods();
    }
    
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return new Object[0];
        }
        return inv.invoke(method, arguments);
    }
    
    public NBTTagCompound getConfigurationData(final NBTTagCompound nbtTags) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return new NBTTagCompound();
        }
        return inv.getConfigurationData(nbtTags);
    }
    
    public void setConfigurationData(final NBTTagCompound nbtTags) {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return;
        }
        inv.setConfigurationData(nbtTags);
    }
    
    public String getDataType() {
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return "null";
        }
        return inv.getDataType();
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        if (capability == Capabilities.TILE_NETWORK_CAPABILITY) {
            return super.hasCapability(capability, facing);
        }
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return super.hasCapability(capability, facing);
        }
        return inv.hasOffsetCapability(capability, facing, (Vec3i)this.field_174879_c.func_177973_b((Vec3i)this.getMainPos()));
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == Capabilities.TILE_NETWORK_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        final IAdvancedBoundingBlock inv = this.getInv();
        if (inv == null) {
            return super.getCapability(capability, facing);
        }
        return inv.getOffsetCapability(capability, facing, (Vec3i)this.field_174879_c.func_177973_b((Vec3i)this.getMainPos()));
    }
}
