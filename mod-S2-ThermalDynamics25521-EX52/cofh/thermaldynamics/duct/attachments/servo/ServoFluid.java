// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.servo;

import cofh.thermaldynamics.duct.tiles.DuctUnit;
import cofh.thermaldynamics.duct.attachments.ConnectionBase;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.attachments.filter.FilterLogic;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import cofh.thermaldynamics.duct.fluid.FluidTankGrid;
import cofh.thermaldynamics.duct.fluid.GridFluid;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.thermaldynamics.duct.AttachmentRegistry;
import net.minecraft.util.ResourceLocation;
import cofh.thermaldynamics.duct.fluid.DuctUnitFluid;

public class ServoFluid extends ServoBase
{
    public static float[] throttle;
    public DuctUnitFluid fluidDuct;
    
    @Override
    public ResourceLocation getId() {
        return AttachmentRegistry.SERVO_FLUID;
    }
    
    public ServoFluid(final TileGrid tile, final byte side) {
        super(tile, side);
        this.fluidDuct = tile.getDuct(DuctToken.FLUID);
    }
    
    public ServoFluid(final TileGrid tile, final byte side, final int type) {
        super(tile, side, type);
        this.fluidDuct = tile.getDuct(DuctToken.FLUID);
    }
    
    @Override
    public DuctToken tickUnit() {
        return DuctToken.FLUID;
    }
    
    @Override
    public void clearCache() {
        this.myTile = null;
    }
    
    @Override
    public void cacheTile(final TileEntity tile) {
        this.myTile = tile;
    }
    
    @Override
    public boolean isValidTile(final TileEntity tile) {
        return tile != null && tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.field_82609_l[this.side ^ 0x1]);
    }
    
    @Override
    public boolean canAddToTile(final TileGrid tile) {
        return this.fluidDuct != null;
    }
    
    @Override
    public void tick(final int pass) {
        super.tick(pass);
        if (pass != 1 || this.fluidDuct.getGrid() == null || !this.isPowered || !this.isValidInput) {
            return;
        }
        final FluidTankGrid myTank = ((DuctUnit<T, GridFluid, C>)this.fluidDuct).getGrid().myTank;
        int maxInput = (int)Math.ceil(myTank.fluidThroughput * ServoFluid.throttle[this.type]);
        final IFluidHandler ductHandler = this.fluidDuct.getFluidCapability(EnumFacing.field_82609_l[this.side]);
        if (ductHandler == null) {
            return;
        }
        final IFluidHandler tileHandler = this.getFluidHandler();
        if (tileHandler == null) {
            return;
        }
        final FluidStack drainFluid = tileHandler.drain(maxInput, false);
        if (!this.fluidPassesFiltering(drainFluid)) {
            return;
        }
        maxInput = myTank.fill(drainFluid, false);
        myTank.fill(tileHandler.drain(maxInput, true), true);
    }
    
    public boolean fluidPassesFiltering(final FluidStack fluid) {
        return fluid != null && this.filter.allowFluid(fluid);
    }
    
    @Override
    public FilterLogic createFilterLogic() {
        return new FilterLogic(this.type, Duct.Type.FLUID, this);
    }
    
    public IFluidHandler getFluidHandler() {
        if (this.myTile == null) {
            return null;
        }
        return (IFluidHandler)this.myTile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.field_82609_l[this.side ^ 0x1]);
    }
    
    static {
        ServoFluid.throttle = new float[] { 0.5f, 0.75f, 1.0f, 1.5f, 2.0f };
    }
}
