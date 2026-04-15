// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.powersink;

import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import appeng.api.config.PowerMultiplier;
import appeng.api.networking.events.MENetworkPowerStorage;
import appeng.api.config.Actionable;
import appeng.api.config.PowerUnits;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Set;
import net.minecraft.tileentity.TileEntity;
import appeng.integration.Integrations;
import appeng.capabilities.Capabilities;
import appeng.integration.abstraction.IC2PowerSink;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import appeng.api.config.AccessRestriction;
import appeng.api.networking.energy.IAEPowerStorage;
import appeng.tile.AEBaseInvTile;

public abstract class AEBasePoweredTile extends AEBaseInvTile implements IAEPowerStorage, IExternalPowerSink
{
    private double internalMaxPower;
    private boolean internalPublicPowerStorage;
    private AccessRestriction internalPowerFlow;
    private double internalCurrentPower;
    private EnumSet<EnumFacing> internalPowerSides;
    private final IEnergyStorage forgeEnergyAdapter;
    private Object teslaEnergyAdapter;
    private IC2PowerSink ic2Sink;
    
    public AEBasePoweredTile() {
        this.internalMaxPower = 10000.0;
        this.internalPublicPowerStorage = false;
        this.internalPowerFlow = AccessRestriction.READ_WRITE;
        this.internalCurrentPower = 0.0;
        this.internalPowerSides = EnumSet.allOf(EnumFacing.class);
        this.forgeEnergyAdapter = (IEnergyStorage)new ForgeEnergyAdapter(this);
        if (Capabilities.TESLA_CONSUMER != null) {
            this.teslaEnergyAdapter = new TeslaEnergyAdapter(this);
        }
        (this.ic2Sink = Integrations.ic2().createPowerSink(this, this)).setValidFaces(this.internalPowerSides);
    }
    
    protected EnumSet<EnumFacing> getPowerSides() {
        return this.internalPowerSides.clone();
    }
    
    protected void setPowerSides(final EnumSet<EnumFacing> sides) {
        this.internalPowerSides = sides;
        this.ic2Sink.setValidFaces(sides);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        data.func_74780_a("internalCurrentPower", this.getInternalCurrentPower());
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.setInternalCurrentPower(data.func_74769_h("internalCurrentPower"));
    }
    
    @Override
    public final double getExternalPowerDemand(final PowerUnits externalUnit, final double maxPowerRequired) {
        return PowerUnits.AE.convertTo(externalUnit, Math.max(0.0, this.getFunnelPowerDemand(externalUnit.convertTo(PowerUnits.AE, maxPowerRequired))));
    }
    
    protected double getFunnelPowerDemand(final double maxRequired) {
        return this.getInternalMaxPower() - this.getInternalCurrentPower();
    }
    
    @Override
    public final double injectExternalPower(final PowerUnits input, final double amt, final Actionable mode) {
        return PowerUnits.AE.convertTo(input, this.funnelPowerIntoStorage(input.convertTo(PowerUnits.AE, amt), mode));
    }
    
    protected double funnelPowerIntoStorage(final double power, final Actionable mode) {
        return this.injectAEPower(power, mode);
    }
    
    @Override
    public final double injectAEPower(final double amt, final Actionable mode) {
        if (amt < 1.0E-6) {
            return 0.0;
        }
        final double required = this.getAEMaxPower() - this.getAECurrentPower();
        final double insertable = Math.min(required, amt);
        if (mode == Actionable.MODULATE) {
            if (this.getInternalCurrentPower() < 0.01 && insertable > 0.01) {
                this.PowerEvent(MENetworkPowerStorage.PowerEventType.PROVIDE_POWER);
            }
            this.setInternalCurrentPower(this.getInternalCurrentPower() + insertable);
        }
        return amt - insertable;
    }
    
    protected void PowerEvent(final MENetworkPowerStorage.PowerEventType x) {
    }
    
    @Override
    public final double getAEMaxPower() {
        return this.getInternalMaxPower();
    }
    
    @Override
    public final double getAECurrentPower() {
        return this.getInternalCurrentPower();
    }
    
    @Override
    public final boolean isAEPublicPowerStorage() {
        return this.isInternalPublicPowerStorage();
    }
    
    @Override
    public final AccessRestriction getPowerFlow() {
        return this.getInternalPowerFlow();
    }
    
    @Override
    public final double extractAEPower(final double amt, final Actionable mode, final PowerMultiplier multiplier) {
        return multiplier.divide(this.extractAEPower(multiplier.multiply(amt), mode));
    }
    
    protected double extractAEPower(double amt, final Actionable mode) {
        if (mode == Actionable.SIMULATE) {
            if (this.getInternalCurrentPower() > amt) {
                return amt;
            }
            return this.getInternalCurrentPower();
        }
        else {
            final boolean wasFull = this.getInternalCurrentPower() >= this.getInternalMaxPower() - 0.001;
            if (wasFull && amt > 0.001) {
                this.PowerEvent(MENetworkPowerStorage.PowerEventType.REQUEST_POWER);
            }
            if (this.getInternalCurrentPower() > amt) {
                this.setInternalCurrentPower(this.getInternalCurrentPower() - amt);
                return amt;
            }
            amt = this.getInternalCurrentPower();
            this.setInternalCurrentPower(0.0);
            return amt;
        }
    }
    
    public double getInternalCurrentPower() {
        return this.internalCurrentPower;
    }
    
    public void setInternalCurrentPower(final double internalCurrentPower) {
        this.internalCurrentPower = internalCurrentPower;
    }
    
    public double getInternalMaxPower() {
        return this.internalMaxPower;
    }
    
    public void setInternalMaxPower(final double internalMaxPower) {
        this.internalMaxPower = internalMaxPower;
    }
    
    private boolean isInternalPublicPowerStorage() {
        return this.internalPublicPowerStorage;
    }
    
    public void setInternalPublicPowerStorage(final boolean internalPublicPowerStorage) {
        this.internalPublicPowerStorage = internalPublicPowerStorage;
    }
    
    private AccessRestriction getInternalPowerFlow() {
        return this.internalPowerFlow;
    }
    
    public void setInternalPowerFlow(final AccessRestriction internalPowerFlow) {
        this.internalPowerFlow = internalPowerFlow;
    }
    
    @Override
    public void onReady() {
        super.onReady();
        this.ic2Sink.onLoad();
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        this.ic2Sink.onChunkUnload();
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        this.ic2Sink.invalidate();
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (capability == Capabilities.FORGE_ENERGY) {
            if (this.getPowerSides().contains(facing)) {
                return true;
            }
        }
        else if (capability == Capabilities.TESLA_CONSUMER && this.getPowerSides().contains(facing)) {
            return true;
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == Capabilities.FORGE_ENERGY) {
            if (this.getPowerSides().contains(facing)) {
                return (T)this.forgeEnergyAdapter;
            }
        }
        else if (capability == Capabilities.TESLA_CONSUMER && this.getPowerSides().contains(facing)) {
            return (T)this.teslaEnergyAdapter;
        }
        return super.getCapability(capability, facing);
    }
}
