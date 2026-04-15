// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.inventory;

import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.tile.TileBase;
import thelm.packageddraconic.tile.TileMarkedInjector;
import thelm.packagedauto.inventory.InventoryTileBase;

public class InventoryMarkedInjector extends InventoryTileBase
{
    public final TileMarkedInjector tile;
    
    public InventoryMarkedInjector(final TileMarkedInjector tile) {
        super((TileBase)tile, 1);
        this.tile = tile;
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack ret = super.func_70298_a(index, count);
        this.syncTile(false);
        return ret;
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack ret = super.func_70304_b(index);
        this.syncTile(false);
        return ret;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        super.func_70299_a(index, stack);
        this.syncTile(false);
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemStackIn, final EnumFacing direction) {
        return false;
    }
    
    public boolean func_180461_b(final int index, final ItemStack stack, final EnumFacing direction) {
        return false;
    }
}
