// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.gui;

import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketGuiUpdate;
import forestry.core.network.IStreamableGui;
import forestry.core.gui.slots.SlotLiquidIn;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.cultivation.tiles.TilePlanter;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerPlanter extends ContainerLiquidTanks<TilePlanter>
{
    public ContainerPlanter(final TilePlanter tileForestry, final InventoryPlayer playerInventory) {
        super(tileForestry, playerInventory, 21, 110);
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.func_75146_a(new SlotFiltered((T)((TilePlanter)this.tile).getInternalInventory(), 0 + j + i * 2, 11 + j * 18, 65 + i * 18));
            }
        }
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.func_75146_a(new SlotFiltered((T)((TilePlanter)this.tile).getInternalInventory(), 4 + j + i * 2, 71 + j * 18, 65 + i * 18));
            }
        }
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.func_75146_a(new SlotOutput((IInventory)((TilePlanter)this.tile).getInternalInventory(), 8 + j + i * 2, 131 + j * 18, 65 + i * 18));
            }
        }
        this.func_75146_a(new SlotFiltered((T)((TilePlanter)this.tile).getInternalInventory(), 12, 83, 22));
        this.func_75146_a(new SlotLiquidIn((T)((TilePlanter)this.tile).getInternalInventory(), 13, 178, 18));
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final PacketGuiUpdate packet = new PacketGuiUpdate((T)this.tile);
        this.sendPacketToListeners(packet);
    }
}
