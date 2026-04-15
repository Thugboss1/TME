// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.inventory.IContainerListener;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFilteredInventory;
import forestry.core.tiles.IFilterSlotDelegate;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.tiles.TileNaturalistChest;

public class ContainerNaturalistInventory extends ContainerTile<TileNaturalistChest> implements IGuiSelectable
{
    public ContainerNaturalistInventory(final InventoryPlayer player, final TileNaturalistChest tile, final int page) {
        super(tile, player, 18, 120);
        addInventory(this, tile, page);
    }
    
    public static <T extends IInventory & IFilterSlotDelegate> void addInventory(final ContainerForestry container, final T inventory, final int selectedPage) {
        for (int page = 0; page < 5; ++page) {
            for (int x = 0; x < 5; ++x) {
                for (int y = 0; y < 5; ++y) {
                    final int slot = y + page * 25 + x * 5;
                    if (page == selectedPage) {
                        container.func_75146_a(new SlotFilteredInventory((T)inventory, slot, 100 + y * 18, 21 + x * 18));
                    }
                    else {
                        container.func_75146_a(new SlotFilteredInventory((T)inventory, slot, -10000, -10000));
                    }
                }
            }
        }
    }
    
    @Override
    public void handleSelectionRequest(final EntityPlayerMP player, final int primary, final int secondary) {
        ((TileNaturalistChest)this.tile).flipPage((EntityPlayer)player, (short)primary);
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        ((TileNaturalistChest)this.tile).increaseNumPlayersUsing();
    }
    
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        ((TileNaturalistChest)this.tile).decreaseNumPlayersUsing();
    }
}
