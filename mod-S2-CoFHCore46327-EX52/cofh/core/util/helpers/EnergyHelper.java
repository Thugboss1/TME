// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import cofh.redstoneflux.api.IEnergyConnection;
import cofh.redstoneflux.api.IEnergyReceiver;
import cofh.redstoneflux.api.IEnergyProvider;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import cofh.redstoneflux.api.IEnergyContainerItem;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.common.capabilities.Capability;

public class EnergyHelper
{
    @CapabilityInject(IEnergyStorage.class)
    public static final Capability<IEnergyStorage> ENERGY_HANDLER;
    
    private EnergyHelper() {
    }
    
    public static void addEnergyInformation(final ItemStack stack, final List<String> list) {
        if (stack.func_77973_b() instanceof IEnergyContainerItem) {
            list.add(StringHelper.localize("info.cofh.charge") + ": " + StringHelper.getScaledNumber(stack.func_77978_p().func_74762_e("Energy")) + " / " + StringHelper.getScaledNumber(((IEnergyContainerItem)stack.func_77973_b()).getMaxEnergyStored(stack)) + " RF");
        }
    }
    
    public static int extractEnergyFromContainer(final ItemStack container, final int maxExtract, final boolean simulate) {
        return isEnergyContainerItem(container) ? ((IEnergyContainerItem)container.func_77973_b()).extractEnergy(container, maxExtract, simulate) : 0;
    }
    
    public static int insertEnergyIntoContainer(final ItemStack container, final int maxReceive, final boolean simulate) {
        return isEnergyContainerItem(container) ? ((IEnergyContainerItem)container.func_77973_b()).receiveEnergy(container, maxReceive, simulate) : 0;
    }
    
    public static int extractEnergyFromHeldContainer(final EntityPlayer player, final int maxExtract, final boolean simulate) {
        final ItemStack container = player.func_184614_ca();
        return isEnergyContainerItem(container) ? ((IEnergyContainerItem)container.func_77973_b()).extractEnergy(container, maxExtract, simulate) : 0;
    }
    
    public static int insertEnergyIntoHeldContainer(final EntityPlayer player, final int maxReceive, final boolean simulate) {
        final ItemStack container = player.func_184614_ca();
        return isEnergyContainerItem(container) ? ((IEnergyContainerItem)container.func_77973_b()).receiveEnergy(container, maxReceive, simulate) : 0;
    }
    
    public static boolean isPlayerHoldingEnergyContainerItem(final EntityPlayer player) {
        return isEnergyContainerItem(player.func_184614_ca());
    }
    
    public static boolean isEnergyContainerItem(final ItemStack container) {
        return !container.func_190926_b() && container.func_77973_b() instanceof IEnergyContainerItem;
    }
    
    public static boolean isEnergyHandler(final ItemStack stack) {
        return !stack.func_190926_b() && stack.hasCapability((Capability)EnergyHelper.ENERGY_HANDLER, (EnumFacing)null);
    }
    
    public static IEnergyStorage getEnergyHandler(final ItemStack stack) {
        return (IEnergyStorage)stack.getCapability((Capability)EnergyHelper.ENERGY_HANDLER, (EnumFacing)null);
    }
    
    public static ItemStack setDefaultEnergyTag(final ItemStack container, final int energy) {
        if (!container.func_77942_o()) {
            container.func_77982_d(new NBTTagCompound());
        }
        container.func_77978_p().func_74768_a("Energy", energy);
        return container;
    }
    
    public static int extractEnergyFromAdjacentEnergyProvider(final TileEntity tile, final EnumFacing side, final int energy, final boolean simulate) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        if (handler instanceof IEnergyProvider) {
            return ((IEnergyProvider)handler).extractEnergy(side.func_176734_d(), energy, simulate);
        }
        if (handler != null && handler.hasCapability((Capability)EnergyHelper.ENERGY_HANDLER, side.func_176734_d())) {
            return ((IEnergyStorage)handler.getCapability((Capability)EnergyHelper.ENERGY_HANDLER, side.func_176734_d())).extractEnergy(energy, simulate);
        }
        return 0;
    }
    
    public static int insertEnergyIntoAdjacentEnergyReceiver(final TileEntity tile, final EnumFacing side, final int energy, final boolean simulate) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        if (handler instanceof IEnergyReceiver) {
            return ((IEnergyReceiver)handler).receiveEnergy(side.func_176734_d(), energy, simulate);
        }
        if (handler != null && handler.hasCapability((Capability)EnergyHelper.ENERGY_HANDLER, side.func_176734_d())) {
            return ((IEnergyStorage)handler.getCapability((Capability)EnergyHelper.ENERGY_HANDLER, side.func_176734_d())).receiveEnergy(energy, simulate);
        }
        return 0;
    }
    
    public static boolean isAdjacentEnergyConnectableFromSide(final TileEntity tile, final EnumFacing side) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        return isEnergyConnectableFromSide(handler, side.func_176734_d());
    }
    
    public static boolean isEnergyConnectableFromSide(final TileEntity tile, final EnumFacing from) {
        return tile instanceof IEnergyConnection && ((IEnergyConnection)tile).canConnectEnergy(from);
    }
    
    public static boolean isAdjacentEnergyReceiverFromSide(final TileEntity tile, final EnumFacing side) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        return isEnergyReceiverFromSide(handler, side.func_176734_d());
    }
    
    public static boolean isEnergyReceiverFromSide(final TileEntity tile, final EnumFacing from) {
        return tile instanceof IEnergyReceiver && ((IEnergyReceiver)tile).canConnectEnergy(from);
    }
    
    public static boolean isAdjacentEnergyProviderFromSide(final TileEntity tile, final EnumFacing side) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        return isEnergyProviderFromSide(handler, side.func_176734_d());
    }
    
    public static boolean isEnergyProviderFromSide(final TileEntity tile, final EnumFacing from) {
        return tile instanceof IEnergyProvider && ((IEnergyProvider)tile).canConnectEnergy(from);
    }
    
    public static boolean isAdjacentEnergyHandler(final TileEntity tile, final EnumFacing side) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        return handler != null && handler.hasCapability((Capability)EnergyHelper.ENERGY_HANDLER, side.func_176734_d());
    }
    
    public static boolean canAdjacentEnergyHandlerExtract(final TileEntity tile, final EnumFacing side) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        if (handler != null && handler.hasCapability((Capability)EnergyHelper.ENERGY_HANDLER, side.func_176734_d())) {
            final IEnergyStorage storage = (IEnergyStorage)handler.getCapability((Capability)EnergyHelper.ENERGY_HANDLER, side.func_176734_d());
            if (storage != null) {
                return storage.canExtract();
            }
        }
        return false;
    }
    
    public static boolean canAdjacentEnergyHandlerReceive(final TileEntity tile, final EnumFacing side) {
        final TileEntity handler = BlockHelper.getAdjacentTileEntity(tile, side);
        if (handler != null && handler.hasCapability((Capability)EnergyHelper.ENERGY_HANDLER, side.func_176734_d())) {
            final IEnergyStorage storage = (IEnergyStorage)handler.getCapability((Capability)EnergyHelper.ENERGY_HANDLER, side.func_176734_d());
            if (storage != null) {
                return storage.canReceive();
            }
        }
        return false;
    }
    
    public static boolean isEnergyHandler(final TileEntity tile, final EnumFacing face) {
        return tile != null && tile.hasCapability((Capability)EnergyHelper.ENERGY_HANDLER, face);
    }
    
    static {
        ENERGY_HANDLER = null;
    }
}
