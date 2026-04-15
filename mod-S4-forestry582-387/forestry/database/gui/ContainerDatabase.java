// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.gui;

import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.IItemHandler;
import java.util.Iterator;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFilteredInventory;
import forestry.core.gui.ContainerForestry;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.database.tiles.TileDatabase;
import forestry.core.gui.ContainerAnalyzerProvider;

public class ContainerDatabase extends ContainerAnalyzerProvider<TileDatabase>
{
    public ContainerDatabase(final TileDatabase tileForestry, final InventoryPlayer playerInventory) {
        super(tileForestry, playerInventory, 29, 120);
        addInventory(this, tileForestry);
    }
    
    private static void addInventory(final ContainerForestry container, final TileDatabase inventory) {
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            container.func_75146_a(new SlotFilteredInventory((T)inventory, i, -10000, -10000));
        }
    }
    
    public void sendContainerToListeners() {
        for (final IContainerListener listener : this.field_75149_d) {
            listener.func_71110_a((Container)this, this.func_75138_a());
        }
    }
    
    public IItemHandler getItemHandler() {
        return (IItemHandler)new InvWrapper((IInventory)((TileDatabase)this.tile).getInternalInventory());
    }
}
