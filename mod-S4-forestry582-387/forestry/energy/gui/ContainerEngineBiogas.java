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
import forestry.energy.tiles.TileEngineBiogas;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerEngineBiogas extends ContainerLiquidTanks<TileEngineBiogas>
{
    public ContainerEngineBiogas(final InventoryPlayer player, final TileEngineBiogas engine) {
        super(engine, player, 8, 84);
        this.func_75146_a(new SlotLiquidIn((T)engine, 0, 143, 40));
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final PacketGuiUpdate packet = new PacketGuiUpdate((T)this.tile);
        this.sendPacketToListeners(packet);
    }
}
