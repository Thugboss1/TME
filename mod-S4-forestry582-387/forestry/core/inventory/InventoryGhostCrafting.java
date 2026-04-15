// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import net.minecraft.tileentity.TileEntity;

public class InventoryGhostCrafting<T extends TileEntity> extends InventoryAdapterTile<T>
{
    public static final int SLOT_CRAFTING_1 = 0;
    public static final int SLOT_CRAFTING_COUNT = 9;
    public static final int SLOT_CRAFTING_RESULT = 9;
    
    public InventoryGhostCrafting(final T tile, final int size) {
        super(tile, size, "CraftItems");
    }
}
