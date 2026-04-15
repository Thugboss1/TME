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
import forestry.apiculture.tiles.TileBeeHousingBase;
import forestry.core.gui.ContainerAnalyzerProvider;

public class ContainerBeeHousing extends ContainerAnalyzerProvider<TileBeeHousingBase> implements IContainerBeeHousing
{
    private int beeProgress;
    
    public ContainerBeeHousing(final InventoryPlayer player, final TileBeeHousingBase tile, final boolean hasFrames) {
        super(tile, player, 8, 108);
        this.beeProgress = -1;
        ContainerBeeHelper.addSlots(this, tile, hasFrames);
        tile.getBeekeepingLogic().clearCachedValues();
        final IClimateListener listener = ClimateRoot.getInstance().getListener(tile.func_145831_w(), tile.func_174877_v());
        if (listener != null && player.field_70458_d instanceof EntityPlayerMP) {
            listener.syncToClient((EntityPlayerMP)player.field_70458_d);
        }
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final int beeProgress = ((TileBeeHousingBase)this.tile).getBeekeepingLogic().getBeeProgressPercent();
        if (this.beeProgress != beeProgress) {
            this.beeProgress = beeProgress;
            final IForestryPacketClient packet = new PacketGuiUpdate((T)this.tile);
            this.sendPacketToListeners(packet);
        }
    }
}
