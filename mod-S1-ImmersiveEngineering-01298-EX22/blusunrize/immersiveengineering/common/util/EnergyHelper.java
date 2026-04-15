// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxConnection;
import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxProvider;
import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxReceiver;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import blusunrize.immersiveengineering.api.energy.immersiveflux.IFluxContainerItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.HashMap;

public class EnergyHelper
{
    static HashMap<Item, Boolean> reverseInsertion;
    
    public static boolean isFluxItem(final ItemStack stack) {
        return !stack.func_190926_b() && (stack.func_77973_b() instanceof IFluxContainerItem || stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null));
    }
    
    public static int getEnergyStored(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() instanceof IFluxContainerItem) {
            return ((IFluxContainerItem)stack.func_77973_b()).getEnergyStored(stack);
        }
        if (stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            return ((IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)).getEnergyStored();
        }
        return 0;
    }
    
    public static int getMaxEnergyStored(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() instanceof IFluxContainerItem) {
            return ((IFluxContainerItem)stack.func_77973_b()).getMaxEnergyStored(stack);
        }
        if (stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            return ((IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)).getMaxEnergyStored();
        }
        return 0;
    }
    
    public static int insertFlux(final ItemStack stack, final int energy, final boolean simulate) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() instanceof IFluxContainerItem) {
            return ((IFluxContainerItem)stack.func_77973_b()).receiveEnergy(stack, energy, simulate);
        }
        if (stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            return ((IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)).receiveEnergy(energy, simulate);
        }
        return 0;
    }
    
    public static int extractFlux(final ItemStack stack, final int energy, final boolean simulate) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() instanceof IFluxContainerItem) {
            return ((IFluxContainerItem)stack.func_77973_b()).extractEnergy(stack, energy, simulate);
        }
        if (stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            return ((IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)).extractEnergy(energy, simulate);
        }
        return 0;
    }
    
    public static int forceExtractFlux(final ItemStack stack, final int energy, final boolean simulate) {
        if (stack.func_190926_b()) {
            return 0;
        }
        final Boolean b = EnergyHelper.reverseInsertion.get(stack.func_77973_b());
        if (b == Boolean.TRUE) {
            final int stored = getEnergyStored(stack);
            insertFlux(stack, -energy, simulate);
            return stored - getEnergyStored(stack);
        }
        int drawn = extractFlux(stack, energy, simulate);
        if (b == null) {
            final int stored2 = getEnergyStored(stack);
            insertFlux(stack, -energy, simulate);
            drawn = stored2 - getEnergyStored(stack);
            EnergyHelper.reverseInsertion.put(stack.func_77973_b(), (drawn > 0) ? Boolean.TRUE : Boolean.FALSE);
        }
        return drawn;
    }
    
    public static boolean isFluxReceiver(final TileEntity tile, final EnumFacing facing) {
        return tile != null && ((tile instanceof IFluxReceiver && ((IFluxReceiver)tile).canConnectEnergy(facing)) || (tile.hasCapability(CapabilityEnergy.ENERGY, facing) && ((IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, facing)).canReceive()));
    }
    
    public static int insertFlux(final TileEntity tile, final EnumFacing facing, final int energy, final boolean simulate) {
        if (tile == null) {
            return 0;
        }
        if (tile instanceof IFluxReceiver && ((IFluxReceiver)tile).canConnectEnergy(facing)) {
            return ((IFluxReceiver)tile).receiveEnergy(facing, energy, simulate);
        }
        if (tile.hasCapability(CapabilityEnergy.ENERGY, facing)) {
            return ((IEnergyStorage)tile.getCapability(CapabilityEnergy.ENERGY, facing)).receiveEnergy(energy, simulate);
        }
        return 0;
    }
    
    static {
        EnergyHelper.reverseInsertion = new HashMap<Item, Boolean>();
    }
    
    public interface IIEInternalFluxHandler extends IIEInternalFluxConnector, IFluxReceiver, IFluxProvider
    {
        @Nonnull
        FluxStorage getFluxStorage();
        
        default void postEnergyTransferUpdate(final int energy, final boolean simulate) {
        }
        
        default int extractEnergy(@Nullable final EnumFacing fd, final int amount, final boolean simulate) {
            if (((TileEntity)this).func_145831_w().field_72995_K || this.getEnergySideConfig(fd) != IEEnums.SideConfig.OUTPUT) {
                return 0;
            }
            final int r = this.getFluxStorage().extractEnergy(amount, simulate);
            this.postEnergyTransferUpdate(-r, simulate);
            return r;
        }
        
        default int getEnergyStored(@Nullable final EnumFacing fd) {
            return this.getFluxStorage().getEnergyStored();
        }
        
        default int getMaxEnergyStored(@Nullable final EnumFacing fd) {
            return this.getFluxStorage().getMaxEnergyStored();
        }
        
        default int receiveEnergy(@Nullable final EnumFacing fd, final int amount, final boolean simulate) {
            if (((TileEntity)this).func_145831_w().field_72995_K || this.getEnergySideConfig(fd) != IEEnums.SideConfig.INPUT) {
                return 0;
            }
            final int r = this.getFluxStorage().receiveEnergy(amount, simulate);
            this.postEnergyTransferUpdate(r, simulate);
            return r;
        }
    }
    
    public interface IIEInternalFluxConnector extends IFluxConnection
    {
        @Nonnull
        IEEnums.SideConfig getEnergySideConfig(@Nullable final EnumFacing p0);
        
        default boolean canConnectEnergy(@Nullable final EnumFacing fd) {
            return this.getEnergySideConfig(fd) != IEEnums.SideConfig.NONE;
        }
        
        IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing p0);
    }
    
    public static class IEForgeEnergyWrapper implements IEnergyStorage
    {
        final IIEInternalFluxConnector fluxHandler;
        public final EnumFacing side;
        
        public IEForgeEnergyWrapper(final IIEInternalFluxConnector fluxHandler, final EnumFacing side) {
            this.fluxHandler = fluxHandler;
            this.side = side;
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            if (this.fluxHandler instanceof IIEInternalFluxHandler) {
                return ((IIEInternalFluxHandler)this.fluxHandler).receiveEnergy(this.side, maxReceive, simulate);
            }
            return 0;
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            if (this.fluxHandler instanceof IIEInternalFluxHandler) {
                return ((IIEInternalFluxHandler)this.fluxHandler).extractEnergy(this.side, maxExtract, simulate);
            }
            return 0;
        }
        
        public int getEnergyStored() {
            if (this.fluxHandler instanceof IIEInternalFluxHandler) {
                return ((IIEInternalFluxHandler)this.fluxHandler).getEnergyStored(this.side);
            }
            return 0;
        }
        
        public int getMaxEnergyStored() {
            if (this.fluxHandler instanceof IIEInternalFluxHandler) {
                return ((IIEInternalFluxHandler)this.fluxHandler).getMaxEnergyStored(this.side);
            }
            return 0;
        }
        
        public boolean canExtract() {
            return this.fluxHandler instanceof IIEInternalFluxHandler && ((IIEInternalFluxHandler)this.fluxHandler).getFluxStorage().getLimitExtract() > 0;
        }
        
        public boolean canReceive() {
            return this.fluxHandler instanceof IIEInternalFluxHandler && ((IIEInternalFluxHandler)this.fluxHandler).getFluxStorage().getLimitReceive() > 0;
        }
        
        public static IEForgeEnergyWrapper[] getDefaultWrapperArray(final IIEInternalFluxConnector handler) {
            return new IEForgeEnergyWrapper[] { new IEForgeEnergyWrapper(handler, EnumFacing.DOWN), new IEForgeEnergyWrapper(handler, EnumFacing.UP), new IEForgeEnergyWrapper(handler, EnumFacing.NORTH), new IEForgeEnergyWrapper(handler, EnumFacing.SOUTH), new IEForgeEnergyWrapper(handler, EnumFacing.WEST), new IEForgeEnergyWrapper(handler, EnumFacing.EAST) };
        }
    }
    
    public interface IIEEnergyItem extends IFluxContainerItem
    {
        default int receiveEnergy(final ItemStack container, final int energy, final boolean simulate) {
            return ItemNBTHelper.insertFluxItem(container, energy, this.getMaxEnergyStored(container), simulate);
        }
        
        default int extractEnergy(final ItemStack container, final int energy, final boolean simulate) {
            return ItemNBTHelper.extractFluxFromItem(container, energy, simulate);
        }
        
        default int getEnergyStored(final ItemStack container) {
            return ItemNBTHelper.getFluxStoredInItem(container);
        }
    }
    
    public static class ItemEnergyStorage implements IEnergyStorage
    {
        ItemStack stack;
        IIEEnergyItem ieEnergyItem;
        
        public ItemEnergyStorage(final ItemStack item) {
            assert item.func_77973_b() instanceof IIEEnergyItem;
            this.stack = item;
            this.ieEnergyItem = (IIEEnergyItem)item.func_77973_b();
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            return this.ieEnergyItem.receiveEnergy(this.stack, maxReceive, simulate);
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            return this.ieEnergyItem.extractEnergy(this.stack, maxExtract, simulate);
        }
        
        public int getEnergyStored() {
            return this.ieEnergyItem.getEnergyStored(this.stack);
        }
        
        public int getMaxEnergyStored() {
            return this.ieEnergyItem.getMaxEnergyStored(this.stack);
        }
        
        public boolean canExtract() {
            return true;
        }
        
        public boolean canReceive() {
            return true;
        }
    }
}
