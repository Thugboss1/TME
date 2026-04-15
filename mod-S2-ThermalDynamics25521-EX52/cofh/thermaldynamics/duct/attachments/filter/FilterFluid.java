// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.filter;

import cofh.thermaldynamics.duct.attachments.ConnectionBase;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.AttachmentRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class FilterFluid extends FilterBase
{
    IFluidHandler tank;
    
    public FilterFluid(final TileGrid tile, final byte side, final int type) {
        super(tile, side, type);
    }
    
    public FilterFluid(final TileGrid tile, final byte side) {
        super(tile, side);
    }
    
    @Override
    public void clearCache() {
        this.tank = null;
    }
    
    @Override
    public void cacheTile(final TileEntity tile) {
        this.tank = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.field_82609_l[this.side ^ 0x1]);
    }
    
    @Override
    public boolean isValidTile(final TileEntity tile) {
        return tile != null && tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.field_82609_l[this.side ^ 0x1]);
    }
    
    @Override
    public ResourceLocation getId() {
        return AttachmentRegistry.FILTER_FLUID;
    }
    
    @Override
    public FilterLogic createFilterLogic() {
        return new FilterLogic(this.type, Duct.Type.FLUID, this);
    }
}
