// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import java.util.Iterator;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.slots.SlotWatched;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotWorking;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.inventory.watchers.ISlotChangeWatcher;
import forestry.factory.tiles.TileMoistener;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerMoistener extends ContainerLiquidTanks<TileMoistener> implements ISlotChangeWatcher
{
    public ContainerMoistener(final InventoryPlayer player, final TileMoistener tile) {
        super(tile, player, 8, 84);
        for (int l = 0; l < 2; ++l) {
            for (int k1 = 0; k1 < 3; ++k1) {
                this.func_75146_a(new SlotFiltered((T)tile, k1 + l * 3, 39 + k1 * 18, 16 + l * 18));
            }
        }
        for (int k2 = 0; k2 < 3; ++k2) {
            this.func_75146_a(new SlotFiltered((T)tile, k2 + 6, 39 + k2 * 18, 58));
        }
        this.func_75146_a(new SlotWorking((IInventory)tile, 9, 105, 37));
        this.func_75146_a(new SlotFiltered((T)tile, 10, 143, 55));
        this.func_75146_a(new SlotWatched((IInventory)tile, 11, 143, 19).setChangeWatcher(this));
    }
    
    @Override
    public void onSlotChanged(final IInventory inventory, final int slot) {
        ((TileMoistener)this.tile).func_70299_a(slot, inventory.func_70301_a(slot));
        ((TileMoistener)this.tile).checkRecipe();
    }
    
    @SideOnly(Side.CLIENT)
    public void func_75137_b(final int messageId, final int data) {
        super.func_75137_b(messageId, data);
        ((TileMoistener)this.tile).getGUINetworkData(messageId, data);
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        for (final IContainerListener crafter : this.field_75149_d) {
            ((TileMoistener)this.tile).sendGUINetworkData(this, crafter);
        }
    }
}
