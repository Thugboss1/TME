// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;

public class InventoryAdapterTile<T extends TileEntity> extends InventoryAdapterRestricted
{
    protected final T tile;
    
    public InventoryAdapterTile(final T tile, final int size, final String name) {
        this(tile, size, name, 64);
    }
    
    public InventoryAdapterTile(final T tile, final int size, final String name, final int stackLimit) {
        super(size, name, stackLimit);
        this.tile = tile;
    }
    
    @Override
    public void func_70296_d() {
        super.func_70296_d();
        this.tile.func_70296_d();
    }
    
    @Override
    public boolean func_180461_b(final int slotIndex, final ItemStack stack, final EnumFacing side) {
        return false;
    }
}
