// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.contents;

import appeng.util.Platform;
import appeng.util.inv.IAEAppEngInventory;
import net.minecraft.item.ItemStack;
import appeng.tile.inventory.AppEngInternalInventory;

public class CellConfig extends AppEngInternalInventory
{
    private final ItemStack is;
    
    public CellConfig(final ItemStack is) {
        super(null, 63);
        this.is = is;
        this.readFromNBT(Platform.openNbtData(is), "list");
    }
    
    @Override
    protected void onContentsChanged(final int slot) {
        this.writeToNBT(Platform.openNbtData(this.is), "list");
    }
}
