// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.core.tiles.EscritoireGame;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketGuiUpdate;
import forestry.core.network.IStreamableGui;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.inventory.watchers.ISlotPickupWatcher;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.tiles.TileEscritoire;

public class ContainerEscritoire extends ContainerTile<TileEscritoire> implements IGuiSelectable
{
    private long lastUpdate;
    
    public ContainerEscritoire(final EntityPlayer player, final TileEscritoire tile) {
        super(tile, player.field_71071_by, 34, 153);
        this.func_75146_a(new SlotFiltered((T)this.tile, 0, 97, 67).setPickupWatcher((ISlotPickupWatcher)this.tile).setStackLimit(1));
        for (int i = 0; i < 5; ++i) {
            this.func_75146_a(new SlotFiltered((T)this.tile, 7 + i, 17, 49 + i * 18).setBlockedTexture("slots/blocked_2"));
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.func_75146_a(new SlotOutput((IInventory)this.tile, 1 + i * 2 + j, 177 + j * 18, 85 + i * 18));
            }
        }
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final long gameLastUpdate = ((TileEscritoire)this.tile).getGame().getLastUpdate();
        if (this.lastUpdate != gameLastUpdate) {
            this.lastUpdate = gameLastUpdate;
            this.sendPacketToListeners(new PacketGuiUpdate((T)this.tile));
        }
    }
    
    @Override
    public void handleSelectionRequest(final EntityPlayerMP player, final int primary, final int secondary) {
        final EscritoireGame.Status status = ((TileEscritoire)this.tile).getGame().getStatus();
        if (status != EscritoireGame.Status.PLAYING) {
            return;
        }
        if (primary == -1) {
            ((TileEscritoire)this.tile).probe();
        }
        else {
            ((TileEscritoire)this.tile).choose(player.func_146103_bH(), primary);
        }
    }
}
