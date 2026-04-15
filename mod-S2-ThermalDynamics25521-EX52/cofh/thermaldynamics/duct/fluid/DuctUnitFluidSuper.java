// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.fluid;

import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.templates.EmptyFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.EnumFacing;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.duct.tiles.DuctUnit;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;

public class DuctUnitFluidSuper extends DuctUnitFluid
{
    public DuctUnitFluidSuper(final TileGrid parent, final Duct duct) {
        super(parent, duct);
    }
    
    @Override
    public GridFluidSuper createGrid() {
        return new GridFluidSuper(this.world());
    }
    
    @Override
    public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitFluid, GridFluid, Cache> adjDuct, final byte side, final byte oppositeSide) {
        final Duct ductType = adjDuct.getDuctType();
        return (ductType == TDDucts.fluidSuper || ductType == TDDucts.fluidSuperOpaque) && super.canConnectToOtherDuct(adjDuct, side, oppositeSide);
    }
    
    @Override
    public IFluidHandler getFluidCapability(final EnumFacing from) {
        final GridFluidSuper gridFluidSuper = (GridFluidSuper)this.grid;
        if (gridFluidSuper == null) {
            return (IFluidHandler)EmptyFluidHandler.INSTANCE;
        }
        return (IFluidHandler)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
            public IFluidTankProperties[] getTankProperties() {
                final FluidStack info = (DuctUnitFluidSuper.this.grid != null) ? ((GridFluid)DuctUnitFluidSuper.this.grid).myTank.getInfo().fluid : null;
                final int capacity = (DuctUnitFluidSuper.this.grid != null) ? ((GridFluid)DuctUnitFluidSuper.this.grid).myTank.getInfo().capacity : 0;
                return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info, capacity, DuctUnitFluidSuper.this.isOpen(from), DuctUnitFluidSuper.this.isOpen(from)) };
            }
            
            public int fill(final FluidStack resource, final boolean doFill) {
                if (resource != null && DuctUnitFluidSuper.this.isOpen(from) && DuctUnitFluidSuper.this.matchesFilter(from, resource)) {
                    return gridFluidSuper.sendFluid(resource, !doFill);
                }
                return 0;
            }
            
            @Nullable
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                return null;
            }
            
            @Nullable
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                if (DuctUnitFluidSuper.this.isOpen(from)) {
                    return ((GridFluid)DuctUnitFluidSuper.this.grid).myTank.drain(maxDrain, doDrain);
                }
                return null;
            }
        });
    }
}
