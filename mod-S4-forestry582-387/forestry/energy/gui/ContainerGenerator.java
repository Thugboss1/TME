// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.gui;

import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketGuiUpdate;
import forestry.core.network.IStreamableGui;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotLiquidIn;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.energy.tiles.TileEuGenerator;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerGenerator extends ContainerLiquidTanks<TileEuGenerator>
{
    public ContainerGenerator(final InventoryPlayer player, final TileEuGenerator tile) {
        super(tile, player, 8, 84);
        this.func_75146_a(new SlotLiquidIn((T)tile, 0, 22, 38));
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final PacketGuiUpdate packet = new PacketGuiUpdate((T)this.tile);
        this.sendPacketToListeners(packet);
    }
}
