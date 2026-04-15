// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.content.turbine;

import java.util.HashMap;
import mekanism.api.Coord4D;
import mekanism.common.tile.TileEntityGasTank;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import java.util.Map;
import mekanism.common.multiblock.SynchronizedData;

public class SynchronizedTurbineData extends SynchronizedData<SynchronizedTurbineData>
{
    public static final float ROTATION_THRESHOLD = 0.001f;
    public static Map<String, Float> clientRotationMap;
    @Nullable
    public FluidStack fluidStored;
    @Nullable
    public FluidStack prevFluid;
    public double electricityStored;
    public TileEntityGasTank.GasMode dumpMode;
    public int blades;
    public int vents;
    public int coils;
    public int condensers;
    public int lowerVolume;
    public Coord4D complex;
    public int lastSteamInput;
    public int newSteamInput;
    public int flowRemaining;
    public int clientDispersers;
    public int clientFlow;
    public float clientRotation;
    
    public SynchronizedTurbineData() {
        this.dumpMode = TileEntityGasTank.GasMode.IDLE;
    }
    
    public int getDispersers() {
        return (this.volLength - 2) * (this.volWidth - 2) - 1;
    }
    
    public int getFluidCapacity() {
        return this.lowerVolume * 64000;
    }
    
    public double getEnergyCapacity() {
        return this.volume * 1.6E7;
    }
    
    public boolean needsRenderUpdate() {
        return (this.fluidStored == null && this.prevFluid != null) || (this.fluidStored != null && this.prevFluid == null) || (this.fluidStored != null && (this.fluidStored.getFluid() != this.prevFluid.getFluid() || this.fluidStored.amount != this.prevFluid.amount));
    }
    
    static {
        SynchronizedTurbineData.clientRotationMap = new HashMap<String, Float>();
    }
}
