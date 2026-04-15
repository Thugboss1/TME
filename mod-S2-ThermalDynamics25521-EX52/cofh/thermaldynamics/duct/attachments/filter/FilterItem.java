// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.filter;

import cofh.thermaldynamics.duct.attachments.ConnectionBase;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.AttachmentRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraftforge.items.IItemHandler;

public class FilterItem extends FilterBase
{
    IItemHandler inventory;
    
    public FilterItem(final TileGrid tile, final byte side, final int type) {
        super(tile, side, type);
    }
    
    public FilterItem(final TileGrid tile, final byte side) {
        super(tile, side);
    }
    
    @Override
    public String getInfo() {
        return "tab.thermaldynamics.filterItem";
    }
    
    @Override
    public void clearCache() {
        this.inventory = null;
    }
    
    @Override
    public void cacheTile(final TileEntity tile) {
        this.inventory = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.field_82609_l[this.side ^ 0x1]);
    }
    
    @Override
    public boolean isValidTile(final TileEntity tile) {
        return tile != null && tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.field_82609_l[this.side ^ 0x1]);
    }
    
    @Override
    public ResourceLocation getId() {
        return AttachmentRegistry.FILTER_ITEM;
    }
    
    @Override
    public FilterLogic createFilterLogic() {
        return new FilterLogic(this.type, Duct.Type.ITEM, this);
    }
}
