// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import cofh.thermaldynamics.duct.fluid.DuctUnitFluidSuper;
import cofh.thermaldynamics.duct.energy.DuctUnitEnergy;
import cofh.thermaldynamics.duct.energy.GridEnergy;
import cofh.redstoneflux.api.IEnergyReceiver;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.duct.fluid.DuctUnitFluidTemperate;
import cofh.thermaldynamics.duct.fluid.DuctUnitFluid;
import cofh.thermaldynamics.duct.Duct;

public abstract class TileDuctFluid extends TileGridStructureBase
{
    public TileDuctFluid(final Duct duct) {
        this(duct, true);
    }
    
    public TileDuctFluid(final Duct duct, final boolean addDefault) {
        if (addDefault) {
            this.addDuctUnits(DuctToken.FLUID, new DuctUnitFluid(this, duct));
        }
    }
    
    @Override
    protected DuctToken getPrimaryDuctToken() {
        return DuctToken.FLUID;
    }
    
    public static class Basic extends TileDuctFluid
    {
        public Basic(final Duct duct) {
            super(duct, false);
            this.addDuctUnits(DuctToken.FLUID, new DuctUnitFluidTemperate(this, duct));
        }
        
        public static class Transparent extends Basic
        {
            public Transparent() {
                super(TDDucts.fluidBasic);
            }
        }
        
        public static class Opaque extends Basic
        {
            public Opaque() {
                super(TDDucts.fluidBasicOpaque);
            }
        }
    }
    
    public static class Hardened extends TileDuctFluid
    {
        public Hardened(final Duct duct) {
            super(duct);
        }
        
        public static class Transparent extends Hardened
        {
            public Transparent() {
                super(TDDucts.fluidHardened);
            }
        }
        
        public static class Opaque extends Hardened
        {
            public Opaque() {
                super(TDDucts.fluidHardenedOpaque);
            }
        }
    }
    
    public static class Energy extends TileDuctFluid implements IEnergyReceiver
    {
        public Energy(final Duct duct) {
            super(duct);
            this.addDuctUnits(DuctToken.ENERGY, new DuctUnitEnergy(this, duct, GridEnergy.XFER[1], GridEnergy.XFER[1] * 5));
        }
        
        public static class Transparent extends Energy
        {
            public Transparent() {
                super(TDDucts.fluidEnergy);
            }
        }
        
        public static class Opaque extends Energy
        {
            public Opaque() {
                super(TDDucts.fluidEnergyOpaque);
            }
        }
    }
    
    public static class Super extends TileDuctFluid
    {
        public Super(final Duct duct) {
            super(duct, false);
            this.addDuctUnits(DuctToken.FLUID, new DuctUnitFluidSuper(this, duct));
        }
        
        public static class Transparent extends Super
        {
            public Transparent() {
                super(TDDucts.fluidSuper);
            }
        }
        
        public static class Opaque extends Super
        {
            public Opaque() {
                super(TDDucts.fluidSuperOpaque);
            }
        }
    }
}
