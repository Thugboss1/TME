// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.content.turbine;

import mekanism.common.multiblock.SynchronizedData;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.tile.TileEntityGasTank;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.multiblock.MultiblockCache;

public class TurbineCache extends MultiblockCache<SynchronizedTurbineData>
{
    public FluidStack fluid;
    public double electricity;
    public TileEntityGasTank.GasMode dumpMode;
    
    public TurbineCache() {
        this.dumpMode = TileEntityGasTank.GasMode.IDLE;
    }
    
    public void apply(final SynchronizedTurbineData data) {
        data.fluidStored = this.fluid;
        data.electricityStored = this.electricity;
        data.dumpMode = this.dumpMode;
    }
    
    public void sync(final SynchronizedTurbineData data) {
        this.fluid = data.fluidStored;
        this.electricity = data.electricityStored;
        this.dumpMode = data.dumpMode;
    }
    
    public void load(final NBTTagCompound nbtTags) {
        if (nbtTags.func_74764_b("cachedFluid")) {
            this.fluid = FluidStack.loadFluidStackFromNBT(nbtTags.func_74775_l("cachedFluid"));
        }
        this.electricity = nbtTags.func_74769_h("electricity");
        this.dumpMode = TileEntityGasTank.GasMode.values()[nbtTags.func_74762_e("dumpMode")];
    }
    
    public void save(final NBTTagCompound nbtTags) {
        if (this.fluid != null) {
            nbtTags.func_74782_a("cachedFluid", (NBTBase)this.fluid.writeToNBT(new NBTTagCompound()));
        }
        nbtTags.func_74780_a("electricity", this.electricity);
        nbtTags.func_74768_a("dumpMode", this.dumpMode.ordinal());
    }
}
