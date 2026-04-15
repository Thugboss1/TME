// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketItemStackDisplay;
import forestry.core.tiles.TileForestry;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import forestry.core.gui.slots.SlotLocked;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import forestry.factory.tiles.TileCentrifuge;
import forestry.core.gui.ContainerSocketed;

public class ContainerCentrifuge extends ContainerSocketed<TileCentrifuge>
{
    private ItemStack oldCraftPreview;
    
    public ContainerCentrifuge(final InventoryPlayer player, final TileCentrifuge tile) {
        super(tile, player, 8, 84);
        this.oldCraftPreview = ItemStack.field_190927_a;
        this.func_75146_a(new SlotFiltered((T)tile, 0, 16, 37));
        this.func_75146_a(new SlotLocked(tile.getCraftPreviewInventory(), 0, 49, 37));
        for (int l = 0; l < 3; ++l) {
            for (int k = 0; k < 3; ++k) {
                this.func_75146_a(new SlotOutput((IInventory)tile, 1 + k + l * 3, 112 + k * 18, 19 + l * 18));
            }
        }
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final IInventory craftPreviewInventory = ((TileCentrifuge)this.tile).getCraftPreviewInventory();
        final ItemStack newCraftPreview = craftPreviewInventory.func_70301_a(0);
        if (!ItemStack.func_77989_b(this.oldCraftPreview, newCraftPreview)) {
            this.oldCraftPreview = newCraftPreview;
            final PacketItemStackDisplay packet = new PacketItemStackDisplay((T)this.tile, newCraftPreview);
            this.sendPacketToListeners(packet);
        }
    }
}
