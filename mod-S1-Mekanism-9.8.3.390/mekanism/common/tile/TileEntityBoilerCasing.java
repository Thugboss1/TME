// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.multiblock.SynchronizedData;
import mekanism.common.multiblock.MultiblockCache;
import mekanism.common.multiblock.UpdateProtocol;
import mekanism.common.util.InventoryUtils;
import mekanism.common.util.LangUtils;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.capabilities.Capabilities;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import mekanism.api.Coord4D;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.TileUtils;
import mekanism.api.TileNetworkList;
import mekanism.common.multiblock.MultiblockManager;
import mekanism.common.content.boiler.BoilerUpdateProtocol;
import mekanism.common.content.boiler.BoilerCache;
import mekanism.common.Mekanism;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.HashSet;
import mekanism.common.content.tank.SynchronizedTankData;
import java.util.Set;
import mekanism.api.IHeatTransfer;
import mekanism.common.content.boiler.SynchronizedBoilerData;

public class TileEntityBoilerCasing extends TileEntityMultiblock<SynchronizedBoilerData> implements IHeatTransfer
{
    protected static final int[] INV_SLOTS;
    public Set<SynchronizedTankData.ValveData> valveViewing;
    public int clientWaterCapacity;
    public int clientSteamCapacity;
    public float prevWaterScale;
    
    public TileEntityBoilerCasing() {
        this("BoilerCasing");
    }
    
    public TileEntityBoilerCasing(final String name) {
        super(name);
        this.valveViewing = new HashSet<SynchronizedTankData.ValveData>();
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(TileEntityBoilerCasing.INV_SLOTS.length, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.field_145850_b.field_72995_K) {
            if (this.structure != null && this.clientHasStructure && this.isRendering) {
                final float targetScale = ((((SynchronizedBoilerData)this.structure).waterStored != null) ? ((SynchronizedBoilerData)this.structure).waterStored.amount : 0) / (float)this.clientWaterCapacity;
                if (Math.abs(this.prevWaterScale - targetScale) > 0.01) {
                    this.prevWaterScale = (9.0f * this.prevWaterScale + targetScale) / 10.0f;
                }
            }
            if (!this.clientHasStructure || !this.isRendering) {
                for (final SynchronizedTankData.ValveData data : this.valveViewing) {
                    final TileEntityBoilerCasing tileEntity = (TileEntityBoilerCasing)data.location.getTileEntity((IBlockAccess)this.field_145850_b);
                    if (tileEntity != null) {
                        tileEntity.clientHasStructure = false;
                    }
                }
                this.valveViewing.clear();
            }
        }
        if (!this.field_145850_b.field_72995_K && this.structure != null) {
            if (((SynchronizedBoilerData)this.structure).waterStored != null && ((SynchronizedBoilerData)this.structure).waterStored.amount <= 0) {
                ((SynchronizedBoilerData)this.structure).waterStored = null;
                this.func_70296_d();
            }
            if (((SynchronizedBoilerData)this.structure).steamStored != null && ((SynchronizedBoilerData)this.structure).steamStored.amount <= 0) {
                ((SynchronizedBoilerData)this.structure).steamStored = null;
                this.func_70296_d();
            }
            if (this.isRendering) {
                boolean needsValveUpdate = false;
                for (final SynchronizedTankData.ValveData data2 : ((SynchronizedBoilerData)this.structure).valves) {
                    if (data2.activeTicks > 0) {
                        final SynchronizedTankData.ValveData valveData = data2;
                        --valveData.activeTicks;
                    }
                    if (data2.activeTicks > 0 != data2.prevActive) {
                        needsValveUpdate = true;
                    }
                    data2.prevActive = (data2.activeTicks > 0);
                }
                boolean needsHotUpdate = false;
                final boolean newHot = ((SynchronizedBoilerData)this.structure).temperature >= SynchronizedBoilerData.BASE_BOIL_TEMP - 0.009999999776482582;
                if (newHot != ((SynchronizedBoilerData)this.structure).clientHot) {
                    needsHotUpdate = true;
                    ((SynchronizedBoilerData)this.structure).clientHot = newHot;
                }
                final double[] d = ((SynchronizedBoilerData)this.structure).simulateHeat();
                ((SynchronizedBoilerData)this.structure).applyTemperatureChange();
                ((SynchronizedBoilerData)this.structure).lastEnvironmentLoss = d[1];
                if (((SynchronizedBoilerData)this.structure).temperature >= SynchronizedBoilerData.BASE_BOIL_TEMP && ((SynchronizedBoilerData)this.structure).waterStored != null) {
                    final int steamAmount = (((SynchronizedBoilerData)this.structure).steamStored != null) ? ((SynchronizedBoilerData)this.structure).steamStored.amount : 0;
                    final double heatAvailable = ((SynchronizedBoilerData)this.structure).getHeatAvailable();
                    ((SynchronizedBoilerData)this.structure).lastMaxBoil = (int)Math.floor(heatAvailable / SynchronizedBoilerData.getHeatEnthalpy());
                    int amountToBoil = Math.min(((SynchronizedBoilerData)this.structure).lastMaxBoil, ((SynchronizedBoilerData)this.structure).waterStored.amount);
                    amountToBoil = Math.min(amountToBoil, ((SynchronizedBoilerData)this.structure).steamVolume * 160000 - steamAmount);
                    final FluidStack waterStored = ((SynchronizedBoilerData)this.structure).waterStored;
                    waterStored.amount -= amountToBoil;
                    if (((SynchronizedBoilerData)this.structure).steamStored == null) {
                        ((SynchronizedBoilerData)this.structure).steamStored = new FluidStack(FluidRegistry.getFluid("steam"), amountToBoil);
                    }
                    else {
                        final FluidStack steamStored = ((SynchronizedBoilerData)this.structure).steamStored;
                        steamStored.amount += amountToBoil;
                    }
                    final SynchronizedBoilerData synchronizedBoilerData = (SynchronizedBoilerData)this.structure;
                    synchronizedBoilerData.temperature -= amountToBoil * SynchronizedBoilerData.getHeatEnthalpy() / ((SynchronizedBoilerData)this.structure).locations.size();
                    ((SynchronizedBoilerData)this.structure).lastBoilRate = amountToBoil;
                }
                else {
                    ((SynchronizedBoilerData)this.structure).lastBoilRate = 0;
                    ((SynchronizedBoilerData)this.structure).lastMaxBoil = 0;
                }
                if (needsValveUpdate || ((SynchronizedBoilerData)this.structure).needsRenderUpdate() || needsHotUpdate) {
                    this.sendPacketToRenderer();
                }
                ((SynchronizedBoilerData)this.structure).prevWater = ((((SynchronizedBoilerData)this.structure).waterStored != null) ? ((SynchronizedBoilerData)this.structure).waterStored.copy() : null);
                ((SynchronizedBoilerData)this.structure).prevSteam = ((((SynchronizedBoilerData)this.structure).steamStored != null) ? ((SynchronizedBoilerData)this.structure).steamStored.copy() : null);
                MekanismUtils.saveChunk(this);
            }
        }
    }
    
    @Override
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final ItemStack stack) {
        if (!player.func_70093_af() && this.structure != null) {
            Mekanism.packetHandler.sendUpdatePacket(this);
            player.openGui((Object)Mekanism.instance, 54, this.field_145850_b, this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p());
            return true;
        }
        return false;
    }
    
    @Override
    protected SynchronizedBoilerData getNewStructure() {
        return new SynchronizedBoilerData();
    }
    
    @Override
    public BoilerCache getNewCache() {
        return new BoilerCache();
    }
    
    @Override
    protected BoilerUpdateProtocol getProtocol() {
        return new BoilerUpdateProtocol(this);
    }
    
    @Override
    public MultiblockManager<SynchronizedBoilerData> getManager() {
        return Mekanism.boilerManager;
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        if (this.structure != null) {
            data.add((Object)(((SynchronizedBoilerData)this.structure).waterVolume * 16000));
            data.add((Object)(((SynchronizedBoilerData)this.structure).steamVolume * 160000));
            data.add((Object)((SynchronizedBoilerData)this.structure).lastEnvironmentLoss);
            data.add((Object)((SynchronizedBoilerData)this.structure).lastBoilRate);
            data.add((Object)((SynchronizedBoilerData)this.structure).superheatingElements);
            data.add((Object)((SynchronizedBoilerData)this.structure).temperature);
            data.add((Object)((SynchronizedBoilerData)this.structure).lastMaxBoil);
            TileUtils.addFluidStack(data, ((SynchronizedBoilerData)this.structure).waterStored);
            TileUtils.addFluidStack(data, ((SynchronizedBoilerData)this.structure).steamStored);
            ((SynchronizedBoilerData)this.structure).upperRenderLocation.write(data);
            if (this.isRendering) {
                data.add((Object)((SynchronizedBoilerData)this.structure).clientHot);
                final Set<SynchronizedTankData.ValveData> toSend = new HashSet<SynchronizedTankData.ValveData>();
                for (final SynchronizedTankData.ValveData valveData : ((SynchronizedBoilerData)this.structure).valves) {
                    if (valveData.activeTicks > 0) {
                        toSend.add(valveData);
                    }
                }
                data.add((Object)toSend.size());
                for (final SynchronizedTankData.ValveData valveData : toSend) {
                    valveData.location.write(data);
                    data.add((Object)valveData.side.ordinal());
                }
            }
        }
        return data;
    }
    
    public int getScaledWaterLevel(final int i) {
        if (this.clientWaterCapacity == 0 || ((SynchronizedBoilerData)this.structure).waterStored == null) {
            return 0;
        }
        return ((SynchronizedBoilerData)this.structure).waterStored.amount * i / this.clientWaterCapacity;
    }
    
    public int getScaledSteamLevel(final int i) {
        if (this.clientSteamCapacity == 0 || ((SynchronizedBoilerData)this.structure).steamStored == null) {
            return 0;
        }
        return ((SynchronizedBoilerData)this.structure).steamStored.amount * i / this.clientSteamCapacity;
    }
    
    public double getLastEnvironmentLoss() {
        return (this.structure != null) ? ((SynchronizedBoilerData)this.structure).lastEnvironmentLoss : 0.0;
    }
    
    public double getTemperature() {
        return (this.structure != null) ? ((SynchronizedBoilerData)this.structure).temperature : 0.0;
    }
    
    public int getLastBoilRate() {
        return (this.structure != null) ? ((SynchronizedBoilerData)this.structure).lastBoilRate : 0;
    }
    
    public int getLastMaxBoil() {
        return (this.structure != null) ? ((SynchronizedBoilerData)this.structure).lastMaxBoil : 0;
    }
    
    public int getSuperheatingElements() {
        return (this.structure != null) ? ((SynchronizedBoilerData)this.structure).superheatingElements : 0;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient() && this.clientHasStructure) {
            this.clientWaterCapacity = dataStream.readInt();
            this.clientSteamCapacity = dataStream.readInt();
            ((SynchronizedBoilerData)this.structure).lastEnvironmentLoss = dataStream.readDouble();
            ((SynchronizedBoilerData)this.structure).lastBoilRate = dataStream.readInt();
            ((SynchronizedBoilerData)this.structure).superheatingElements = dataStream.readInt();
            ((SynchronizedBoilerData)this.structure).temperature = dataStream.readDouble();
            ((SynchronizedBoilerData)this.structure).lastMaxBoil = dataStream.readInt();
            ((SynchronizedBoilerData)this.structure).waterStored = TileUtils.readFluidStack(dataStream);
            ((SynchronizedBoilerData)this.structure).steamStored = TileUtils.readFluidStack(dataStream);
            ((SynchronizedBoilerData)this.structure).upperRenderLocation = Coord4D.read(dataStream);
            if (this.isRendering) {
                ((SynchronizedBoilerData)this.structure).clientHot = dataStream.readBoolean();
                SynchronizedBoilerData.clientHotMap.put(((SynchronizedBoilerData)this.structure).inventoryID, ((SynchronizedBoilerData)this.structure).clientHot);
                final int size = dataStream.readInt();
                this.valveViewing.clear();
                for (int i = 0; i < size; ++i) {
                    final SynchronizedTankData.ValveData data = new SynchronizedTankData.ValveData();
                    data.location = Coord4D.read(dataStream);
                    data.side = EnumFacing.func_82600_a(dataStream.readInt());
                    this.valveViewing.add(data);
                    final TileEntityBoilerCasing tileEntity = (TileEntityBoilerCasing)data.location.getTileEntity((IBlockAccess)this.field_145850_b);
                    if (tileEntity != null) {
                        tileEntity.clientHasStructure = true;
                    }
                }
            }
        }
    }
    
    @Override
    public double getTemp() {
        return 0.0;
    }
    
    @Override
    public double getInverseConductionCoefficient() {
        return SynchronizedBoilerData.CASING_INVERSE_CONDUCTION_COEFFICIENT;
    }
    
    @Override
    public double getInsulationCoefficient(final EnumFacing side) {
        return SynchronizedBoilerData.CASING_INSULATION_COEFFICIENT;
    }
    
    @Override
    public void transferHeatTo(final double heat) {
        if (this.structure != null) {
            final SynchronizedBoilerData synchronizedBoilerData = (SynchronizedBoilerData)this.structure;
            synchronizedBoilerData.heatToAbsorb += heat;
        }
    }
    
    @Override
    public double[] simulateHeat() {
        return new double[] { 0.0, 0.0 };
    }
    
    @Override
    public double applyTemperatureChange() {
        return 0.0;
    }
    
    @Override
    public boolean canConnectHeat(final EnumFacing side) {
        return this.structure != null;
    }
    
    @Override
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        return null;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.HEAT_TRANSFER_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.HEAT_TRANSFER_CAPABILITY) {
            return (T)Capabilities.HEAT_TRANSFER_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.isCapabilityDisabled(capability, side);
    }
    
    @Nonnull
    @Override
    public String func_70005_c_() {
        return LangUtils.localize("gui.thermoelectricBoiler");
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return InventoryUtils.EMPTY;
    }
    
    static {
        INV_SLOTS = new int[] { 0, 1 };
    }
}
