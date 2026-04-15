// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile.turbine;

import mekanism.common.multiblock.SynchronizedData;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.InventoryUtils;
import net.minecraft.util.EnumFacing;
import mekanism.common.multiblock.MultiblockManager;
import mekanism.generators.common.content.turbine.TurbineUpdateProtocol;
import mekanism.common.multiblock.UpdateProtocol;
import mekanism.generators.common.content.turbine.TurbineCache;
import mekanism.common.multiblock.MultiblockCache;
import mekanism.api.Coord4D;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.TileUtils;
import mekanism.api.TileNetworkList;
import mekanism.common.util.MekanismUtils;
import mekanism.generators.common.MekanismGenerators;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.Mekanism;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import mekanism.common.util.LangUtils;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.tile.TileEntityGasTank;
import mekanism.common.config.MekanismConfig;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.generators.common.content.turbine.SynchronizedTurbineData;
import mekanism.common.tile.TileEntityMultiblock;

public class TileEntityTurbineCasing extends TileEntityMultiblock<SynchronizedTurbineData> implements IStrictEnergyStorage
{
    public TileEntityTurbineCasing() {
        this("TurbineCasing");
    }
    
    public TileEntityTurbineCasing(final String name) {
        super(name);
    }
    
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K && this.structure != null) {
            if (((SynchronizedTurbineData)this.structure).fluidStored != null && ((SynchronizedTurbineData)this.structure).fluidStored.amount <= 0) {
                ((SynchronizedTurbineData)this.structure).fluidStored = null;
                this.func_70296_d();
            }
            if (this.isRendering) {
                ((SynchronizedTurbineData)this.structure).lastSteamInput = ((SynchronizedTurbineData)this.structure).newSteamInput;
                ((SynchronizedTurbineData)this.structure).newSteamInput = 0;
                final int stored = (((SynchronizedTurbineData)this.structure).fluidStored != null) ? ((SynchronizedTurbineData)this.structure).fluidStored.amount : 0;
                final double proportion = stored / (double)((SynchronizedTurbineData)this.structure).getFluidCapacity();
                double flowRate = 0.0;
                if (stored > 0 && this.getEnergy() < ((SynchronizedTurbineData)this.structure).getEnergyCapacity()) {
                    final double energyMultiplier = MekanismConfig.current().general.maxEnergyPerSteam.val() / 28.0 * Math.min(((SynchronizedTurbineData)this.structure).blades, ((SynchronizedTurbineData)this.structure).coils * MekanismConfig.current().generators.turbineBladesPerCoil.val());
                    double rate = ((SynchronizedTurbineData)this.structure).lowerVolume * (((SynchronizedTurbineData)this.structure).getDispersers() * MekanismConfig.current().generators.turbineDisperserGasFlow.val());
                    final double origRate;
                    rate = (origRate = Math.min(rate, ((SynchronizedTurbineData)this.structure).vents * MekanismConfig.current().generators.turbineVentGasFlow.val()));
                    rate = Math.min(Math.min(stored, rate), (this.getMaxEnergy() - this.getEnergy()) / energyMultiplier) * proportion;
                    flowRate = rate / origRate;
                    this.setEnergy(this.getEnergy() + (int)rate * energyMultiplier);
                    final FluidStack fluidStored = ((SynchronizedTurbineData)this.structure).fluidStored;
                    fluidStored.amount -= (int)rate;
                    ((SynchronizedTurbineData)this.structure).clientFlow = (int)rate;
                    ((SynchronizedTurbineData)this.structure).flowRemaining = Math.min((int)rate, ((SynchronizedTurbineData)this.structure).condensers * MekanismConfig.current().generators.condenserRate.val());
                    if (((SynchronizedTurbineData)this.structure).fluidStored.amount == 0) {
                        ((SynchronizedTurbineData)this.structure).fluidStored = null;
                    }
                }
                else {
                    ((SynchronizedTurbineData)this.structure).clientFlow = 0;
                }
                if (((SynchronizedTurbineData)this.structure).dumpMode == TileEntityGasTank.GasMode.DUMPING && ((SynchronizedTurbineData)this.structure).fluidStored != null) {
                    final FluidStack fluidStored2 = ((SynchronizedTurbineData)this.structure).fluidStored;
                    fluidStored2.amount -= Math.min(((SynchronizedTurbineData)this.structure).fluidStored.amount, Math.max(((SynchronizedTurbineData)this.structure).fluidStored.amount / 50, ((SynchronizedTurbineData)this.structure).lastSteamInput * 2));
                    if (((SynchronizedTurbineData)this.structure).fluidStored.amount == 0) {
                        ((SynchronizedTurbineData)this.structure).fluidStored = null;
                    }
                }
                final float newRotation = (float)flowRate;
                boolean needsRotationUpdate = false;
                if (Math.abs(newRotation - ((SynchronizedTurbineData)this.structure).clientRotation) > 0.001f) {
                    ((SynchronizedTurbineData)this.structure).clientRotation = newRotation;
                    needsRotationUpdate = true;
                }
                if (((SynchronizedTurbineData)this.structure).needsRenderUpdate() || needsRotationUpdate) {
                    this.sendPacketToRenderer();
                }
                ((SynchronizedTurbineData)this.structure).prevFluid = ((((SynchronizedTurbineData)this.structure).fluidStored != null) ? ((SynchronizedTurbineData)this.structure).fluidStored.copy() : null);
            }
        }
    }
    
    @Nonnull
    public String func_70005_c_() {
        return LangUtils.localize("gui.industrialTurbine");
    }
    
    public boolean onActivate(final EntityPlayer player, final EnumHand hand, final ItemStack stack) {
        if (!player.func_70093_af() && this.structure != null) {
            Mekanism.packetHandler.sendUpdatePacket((TileEntity)this);
            player.openGui((Object)MekanismGenerators.instance, 6, this.field_145850_b, this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p());
            return true;
        }
        return false;
    }
    
    public double getEnergy() {
        return (this.structure != null) ? ((SynchronizedTurbineData)this.structure).electricityStored : 0.0;
    }
    
    public void setEnergy(final double energy) {
        if (this.structure != null) {
            ((SynchronizedTurbineData)this.structure).electricityStored = Math.max(Math.min(energy, this.getMaxEnergy()), 0.0);
            MekanismUtils.saveChunk((TileEntity)this);
        }
    }
    
    public double getMaxEnergy() {
        return (this.structure != null) ? ((SynchronizedTurbineData)this.structure).getEnergyCapacity() : 0.0;
    }
    
    public int getScaledFluidLevel(final long i) {
        if (this.structure == null || ((SynchronizedTurbineData)this.structure).getFluidCapacity() == 0 || ((SynchronizedTurbineData)this.structure).fluidStored == null) {
            return 0;
        }
        return (int)(((SynchronizedTurbineData)this.structure).fluidStored.amount * i / ((SynchronizedTurbineData)this.structure).getFluidCapacity());
    }
    
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        if (this.structure != null) {
            data.add((Object)((SynchronizedTurbineData)this.structure).volume);
            data.add((Object)((SynchronizedTurbineData)this.structure).lowerVolume);
            data.add((Object)((SynchronizedTurbineData)this.structure).vents);
            data.add((Object)((SynchronizedTurbineData)this.structure).blades);
            data.add((Object)((SynchronizedTurbineData)this.structure).coils);
            data.add((Object)((SynchronizedTurbineData)this.structure).condensers);
            data.add((Object)((SynchronizedTurbineData)this.structure).getDispersers());
            data.add((Object)((SynchronizedTurbineData)this.structure).electricityStored);
            data.add((Object)((SynchronizedTurbineData)this.structure).clientFlow);
            data.add((Object)((SynchronizedTurbineData)this.structure).lastSteamInput);
            data.add((Object)((SynchronizedTurbineData)this.structure).dumpMode.ordinal());
            TileUtils.addFluidStack(data, ((SynchronizedTurbineData)this.structure).fluidStored);
            if (this.isRendering) {
                ((SynchronizedTurbineData)this.structure).complex.write(data);
                data.add((Object)((SynchronizedTurbineData)this.structure).clientRotation);
            }
        }
        return data;
    }
    
    public void handlePacketData(final ByteBuf dataStream) {
        if (!this.field_145850_b.field_72995_K) {
            if (this.structure != null) {
                final byte type = dataStream.readByte();
                if (type == 0) {
                    ((SynchronizedTurbineData)this.structure).dumpMode = TileEntityGasTank.GasMode.values()[(((SynchronizedTurbineData)this.structure).dumpMode.ordinal() == TileEntityGasTank.GasMode.values().length - 1) ? 0 : (((SynchronizedTurbineData)this.structure).dumpMode.ordinal() + 1)];
                }
            }
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient() && this.clientHasStructure) {
            ((SynchronizedTurbineData)this.structure).volume = dataStream.readInt();
            ((SynchronizedTurbineData)this.structure).lowerVolume = dataStream.readInt();
            ((SynchronizedTurbineData)this.structure).vents = dataStream.readInt();
            ((SynchronizedTurbineData)this.structure).blades = dataStream.readInt();
            ((SynchronizedTurbineData)this.structure).coils = dataStream.readInt();
            ((SynchronizedTurbineData)this.structure).condensers = dataStream.readInt();
            ((SynchronizedTurbineData)this.structure).clientDispersers = dataStream.readInt();
            ((SynchronizedTurbineData)this.structure).electricityStored = dataStream.readDouble();
            ((SynchronizedTurbineData)this.structure).clientFlow = dataStream.readInt();
            ((SynchronizedTurbineData)this.structure).lastSteamInput = dataStream.readInt();
            ((SynchronizedTurbineData)this.structure).dumpMode = TileEntityGasTank.GasMode.values()[dataStream.readInt()];
            ((SynchronizedTurbineData)this.structure).fluidStored = TileUtils.readFluidStack(dataStream);
            if (this.isRendering) {
                ((SynchronizedTurbineData)this.structure).complex = Coord4D.read(dataStream);
                ((SynchronizedTurbineData)this.structure).clientRotation = dataStream.readFloat();
                SynchronizedTurbineData.clientRotationMap.put(((SynchronizedTurbineData)this.structure).inventoryID, ((SynchronizedTurbineData)this.structure).clientRotation);
            }
        }
    }
    
    protected SynchronizedTurbineData getNewStructure() {
        return new SynchronizedTurbineData();
    }
    
    public MultiblockCache<SynchronizedTurbineData> getNewCache() {
        return new TurbineCache();
    }
    
    protected UpdateProtocol<SynchronizedTurbineData> getProtocol() {
        return new TurbineUpdateProtocol(this);
    }
    
    public MultiblockManager<SynchronizedTurbineData> getManager() {
        return MekanismGenerators.turbineManager;
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return InventoryUtils.EMPTY;
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.isCapabilityDisabled((Capability)capability, side);
    }
}
