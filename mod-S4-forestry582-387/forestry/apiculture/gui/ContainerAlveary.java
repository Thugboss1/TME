// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketGuiUpdate;
import forestry.core.network.IStreamableGui;
import forestry.api.climate.IClimateListener;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.climate.ClimateRoot;
import forestry.core.gui.ContainerForestry;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.apiculture.multiblock.TileAlveary;
import forestry.core.gui.ContainerTile;

public class ContainerAlveary extends ContainerTile<TileAlveary>
{
    private int beeProgress;
    
    public ContainerAlveary(final InventoryPlayer player, final TileAlveary tile) {
        super(tile, player, 8, 108);
        this.beeProgress = -1;
        ContainerBeeHelper.addSlots(this, tile, false);
        tile.getBeekeepingLogic().clearCachedValues();
        final IClimateListener listener = ClimateRoot.getInstance().getListener(tile.func_145831_w(), tile.func_174877_v());
        if (listener != null && player.field_70458_d instanceof EntityPlayerMP) {
            listener.syncToClient((EntityPlayerMP)player.field_70458_d);
        }
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final int beeProgress = ((TileAlveary)this.tile).getBeekeepingLogic().getBeeProgressPercent();
        if (this.beeProgress != beeProgress) {
            this.beeProgress = beeProgress;
            final IForestryPacketClient packet = new PacketGuiUpdate((T)this.tile);
            this.sendPacketToListeners(packet);
        }
    }
}
