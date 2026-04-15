// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.gui;

import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketGuiUpdate;
import forestry.core.network.IStreamableGui;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.energy.tiles.TileEngineElectric;
import forestry.core.gui.ContainerSocketed;

public class ContainerEngineElectric extends ContainerSocketed<TileEngineElectric>
{
    public ContainerEngineElectric(final InventoryPlayer player, final TileEngineElectric tile) {
        super(tile, player, 8, 84);
        this.func_75146_a(new SlotFiltered((T)tile, 0, 84, 53));
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final PacketGuiUpdate packet = new PacketGuiUpdate((T)this.tile);
        this.sendPacketToListeners(packet);
    }
}
