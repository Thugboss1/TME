// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.minecraft.util.EnumFacing;
import ic2.api.energy.tile.IEnergyAcceptor;
import net.xalcon.energyconverters.common.EnergyConvertersConfig;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import ic2.api.energy.EnergyNet;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.api.info.Info;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.Optional;
import ic2.api.energy.tile.IEnergySource;
import net.minecraft.util.ITickable;

@Optional.Interface(iface = "ic2.api.energy.tile.IEnergySource", modid = "ic2", striprefs = true)
public class TileEntityProducerEu extends TileEntityEnergyConvertersProducer implements ITickable, IEnergySource
{
    private double internalBuffer;
    private double maxEnergyUnits;
    private boolean addedToNet;
    private int tier;
    
    public TileEntityProducerEu() {
        this.addedToNet = false;
    }
    
    public TileEntityProducerEu(final int tier) {
        this.tier = tier;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.tier = compound.func_74762_e("tier");
        this.internalBuffer = compound.func_74769_h("buffer");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74768_a("tier", this.tier);
        compound.func_74780_a("buffer", this.internalBuffer);
        return super.func_189515_b(compound);
    }
    
    private void onLoaded() {
        if (this.addedToNet || FMLCommonHandler.instance().getEffectiveSide().isClient() || !Info.isIc2Available()) {
            return;
        }
        MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)this));
        this.addedToNet = true;
        this.maxEnergyUnits = EnergyNet.instance.getPowerFromTier(this.getSourceTier());
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        this.onChunkUnload();
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        if (this.addedToNet && Info.isIc2Available()) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent((IEnergyTile)this));
            this.addedToNet = false;
        }
    }
    
    public void func_73660_a() {
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        if (!this.addedToNet) {
            this.onLoaded();
        }
        if (this.internalBuffer < this.maxEnergyUnits && this.getBridgeEnergyStored() > 0.0) {
            final double delta = (this.maxEnergyUnits - this.internalBuffer) * EnergyConvertersConfig.ic2Conversion;
            final double received = this.retrieveEnergyFromBridge(delta, false);
            this.internalBuffer += received / EnergyConvertersConfig.ic2Conversion;
        }
    }
    
    @Optional.Method(modid = "ic2")
    public double getOfferedEnergy() {
        return this.internalBuffer;
    }
    
    @Optional.Method(modid = "ic2")
    public void drawEnergy(final double v) {
        this.internalBuffer -= v;
        if (this.internalBuffer < 0.0) {
            this.internalBuffer = 0.0;
        }
        else if (this.internalBuffer > this.maxEnergyUnits) {
            this.internalBuffer = this.maxEnergyUnits;
        }
    }
    
    @Optional.Method(modid = "ic2")
    public int getSourceTier() {
        return this.tier;
    }
    
    @Optional.Method(modid = "ic2")
    public boolean emitsEnergyTo(final IEnergyAcceptor iEnergyAcceptor, final EnumFacing enumFacing) {
        return true;
    }
}
