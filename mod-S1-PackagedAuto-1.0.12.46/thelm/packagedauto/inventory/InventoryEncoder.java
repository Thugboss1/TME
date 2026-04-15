// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.inventory;

import thelm.packagedauto.api.IRecipeListItem;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.tile.TileBase;
import thelm.packagedauto.tile.TileEncoder;

public class InventoryEncoder extends InventoryTileBase
{
    public final TileEncoder tile;
    
    public InventoryEncoder(final TileEncoder tile) {
        super(tile, 1);
        this.tile = tile;
    }
    
    @Override
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return stack.func_77973_b() instanceof IRecipeListItem;
    }
}
