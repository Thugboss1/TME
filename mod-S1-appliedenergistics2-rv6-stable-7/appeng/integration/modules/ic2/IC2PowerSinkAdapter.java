// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.ic2;

import java.util.Collection;
import ic2.api.energy.tile.IEnergyEmitter;
import appeng.api.config.Actionable;
import appeng.api.config.PowerUnits;
import java.util.EnumSet;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import java.util.Set;
import appeng.tile.powersink.IExternalPowerSink;
import appeng.integration.abstraction.IC2PowerSink;
import ic2.api.energy.prefab.BasicSink;

public class IC2PowerSinkAdapter extends BasicSink implements IC2PowerSink
{
    private final IExternalPowerSink powerSink;
    private final Set<EnumFacing> validFaces;
    
    public IC2PowerSinkAdapter(final TileEntity tileEntity, final IExternalPowerSink powerSink) {
        super(tileEntity, 0.0, Integer.MAX_VALUE);
        this.validFaces = EnumSet.allOf(EnumFacing.class);
        this.powerSink = powerSink;
    }
    
    public void invalidate() {
        super.onChunkUnload();
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
    }
    
    public void onLoad() {
        super.onLoad();
    }
    
    public double getDemandedEnergy() {
        return this.powerSink.getExternalPowerDemand(PowerUnits.EU, Double.MAX_VALUE);
    }
    
    public double injectEnergy(final EnumFacing directionFrom, final double amount, final double voltage) {
        return PowerUnits.EU.convertTo(PowerUnits.AE, this.powerSink.injectExternalPower(PowerUnits.EU, amount, Actionable.MODULATE));
    }
    
    public boolean acceptsEnergyFrom(final IEnergyEmitter iEnergyEmitter, final EnumFacing side) {
        return this.validFaces.contains(side);
    }
    
    public void setValidFaces(final Set<EnumFacing> faces) {
        this.validFaces.clear();
        this.validFaces.addAll(faces);
    }
}
