// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.gui;

import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketGuiUpdate;
import forestry.core.network.IStreamableGui;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.energy.tiles.TileEnginePeat;
import forestry.core.gui.ContainerTile;

public class ContainerEnginePeat extends ContainerTile<TileEnginePeat>
{
    public ContainerEnginePeat(final InventoryPlayer player, final TileEnginePeat tile) {
        super(tile, player, 8, 84);
        this.func_75146_a(new SlotFiltered((T)tile, 0, 44, 46));
        this.func_75146_a(new SlotOutput((IInventory)tile, 1, 98, 35));
        this.func_75146_a(new SlotOutput((IInventory)tile, 2, 98, 53));
        this.func_75146_a(new SlotOutput((IInventory)tile, 3, 116, 35));
        this.func_75146_a(new SlotOutput((IInventory)tile, 4, 116, 53));
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final PacketGuiUpdate packet = new PacketGuiUpdate((T)this.tile);
        this.sendPacketToListeners(packet);
    }
}
