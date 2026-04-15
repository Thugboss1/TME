// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.multiblock.SynchronizedData;
import mekanism.common.multiblock.MultiblockCache;
import mekanism.common.multiblock.UpdateProtocol;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.util.InventoryUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nonnull;
import mekanism.common.util.LangUtils;
import mekanism.common.multiblock.MultiblockManager;
import mekanism.common.content.matrix.MatrixUpdateProtocol;
import mekanism.common.content.matrix.MatrixCache;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import mekanism.common.Mekanism;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.content.matrix.SynchronizedMatrixData;

public class TileEntityInductionCasing extends TileEntityMultiblock<SynchronizedMatrixData> implements IStrictEnergyStorage, IComputerIntegration
{
    protected static final int[] CHARGE_SLOT;
    protected static final int[] DISCHARGE_SLOT;
    public static final String[] methods;
    
    public TileEntityInductionCasing() {
        this("InductionCasing");
    }
    
    public TileEntityInductionCasing(final String name) {
        super(name);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K && this.structure != null && this.isRendering) {
            ((SynchronizedMatrixData)this.structure).tick(this.field_145850_b);
            ChargeUtils.charge(0, this);
            ChargeUtils.discharge(1, this);
        }
    }
    
    @Override
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final ItemStack stack) {
        if (!player.func_70093_af() && this.structure != null) {
            Mekanism.packetHandler.sendUpdatePacket(this);
            player.openGui((Object)Mekanism.instance, 49, this.field_145850_b, this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p());
            return true;
        }
        return false;
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        if (this.structure != null) {
            ((SynchronizedMatrixData)this.structure).addStructureData(data);
        }
        return data;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient() && this.clientHasStructure) {
            ((SynchronizedMatrixData)this.structure).readStructureData(dataStream);
        }
    }
    
    @Override
    protected SynchronizedMatrixData getNewStructure() {
        return new SynchronizedMatrixData();
    }
    
    @Override
    public MatrixCache getNewCache() {
        return new MatrixCache();
    }
    
    @Override
    protected MatrixUpdateProtocol getProtocol() {
        return new MatrixUpdateProtocol(this);
    }
    
    @Override
    public MultiblockManager<SynchronizedMatrixData> getManager() {
        return Mekanism.matrixManager;
    }
    
    @Nonnull
    @Override
    public String func_70005_c_() {
        return LangUtils.localize("gui.inductionMatrix");
    }
    
    public int getScaledEnergyLevel(final int i) {
        return (int)(this.getEnergy() * i / this.getMaxEnergy());
    }
    
    @Override
    public double getEnergy() {
        return (this.structure != null) ? ((SynchronizedMatrixData)this.structure).getEnergyPostQueue() : 0.0;
    }
    
    @Override
    public void setEnergy(final double energy) {
        if (this.structure != null) {
            ((SynchronizedMatrixData)this.structure).queueSetEnergy(Math.max(Math.min(energy, this.getMaxEnergy()), 0.0));
        }
    }
    
    public double addEnergy(final double energy, final boolean simulate) {
        return (this.structure != null) ? ((SynchronizedMatrixData)this.structure).queueEnergyAddition(energy, simulate) : 0.0;
    }
    
    public double removeEnergy(final double energy, final boolean simulate) {
        return (this.structure != null) ? ((SynchronizedMatrixData)this.structure).queueEnergyRemoval(energy, simulate) : 0.0;
    }
    
    @Override
    public double getMaxEnergy() {
        return (this.structure != null) ? ((SynchronizedMatrixData)this.structure).getStorageCap() : 0.0;
    }
    
    public double getLastInput() {
        return (this.structure != null) ? ((SynchronizedMatrixData)this.structure).getLastInput() : 0.0;
    }
    
    public double getLastOutput() {
        return (this.structure != null) ? ((SynchronizedMatrixData)this.structure).getLastOutput() : 0.0;
    }
    
    public double getTransferCap() {
        return (this.structure != null) ? ((SynchronizedMatrixData)this.structure).getTransferCap() : 0.0;
    }
    
    public int getCellCount() {
        return (this.structure != null) ? ((SynchronizedMatrixData)this.structure).getCellCount() : 0;
    }
    
    public int getProviderCount() {
        return (this.structure != null) ? ((SynchronizedMatrixData)this.structure).getProviderCount() : 0;
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityInductionCasing.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        if (this.structure == null) {
            return new Object[] { "Unformed." };
        }
        switch (method) {
            case 0: {
                return new Object[] { this.getEnergy() };
            }
            case 1: {
                return new Object[] { this.getMaxEnergy() };
            }
            case 2: {
                return new Object[] { ((SynchronizedMatrixData)this.structure).getLastInput() };
            }
            case 3: {
                return new Object[] { ((SynchronizedMatrixData)this.structure).getLastOutput() };
            }
            case 4: {
                return new Object[] { ((SynchronizedMatrixData)this.structure).getTransferCap() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == Capabilities.ENERGY_STORAGE_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == Capabilities.ENERGY_STORAGE_CAPABILITY) {
            return (T)Capabilities.ENERGY_STORAGE_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, facing);
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return InventoryUtils.EMPTY;
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.isCapabilityDisabled(capability, side);
    }
    
    static {
        CHARGE_SLOT = new int[] { 0 };
        DISCHARGE_SLOT = new int[] { 1 };
        methods = new String[] { "getEnergy", "getMaxEnergy", "getInput", "getOutput", "getTransferCap" };
    }
}
