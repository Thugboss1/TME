// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.energynet.rendering;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.WorldServer;
import java.util.HashMap;
import java.util.Map;
import com.brandon3055.draconicevolution.network.CrystalUpdateBatcher;
import com.brandon3055.draconicevolution.api.IENetEffectTile;

public class ENetFXHandlerServer extends ENetFXHandler<IENetEffectTile>
{
    private CrystalUpdateBatcher.BatchedCrystalUpdate batchedUpdate;
    private Map<Byte, Byte> lastTickIndexToFlow;
    private int lastTickEnergy;
    
    public ENetFXHandlerServer(final IENetEffectTile tile) {
        super(tile);
        this.lastTickIndexToFlow = new HashMap<Byte, Byte>();
        this.lastTickEnergy = -1;
    }
    
    @Override
    public void update() {
    }
    
    @Override
    public void detectAndSendChanges() {
        this.lastTickIndexToFlow.clear();
        final CrystalUpdateBatcher.BatchedCrystalUpdate update = new CrystalUpdateBatcher.BatchedCrystalUpdate(this.tile.getIDHash(), this.tile.getEnergyStored());
        for (byte i = 0; i < this.tile.getFlowRates().size(); ++i) {
            final byte flow = this.tile.getFlowRates().get(i);
            if (!this.lastTickIndexToFlow.containsKey(i) || this.lastTickIndexToFlow.get(i) != flow) {
                update.indexToFlowMap.put(i, flow);
                this.lastTickIndexToFlow.put(i, flow);
            }
        }
        if (update.indexToFlowMap.size() > 0 || Math.abs(this.lastTickEnergy - this.tile.getEnergyStored()) > 100) {
            this.lastTickEnergy = this.tile.getEnergyStored();
            this.batchedUpdate = update;
        }
        if (this.batchedUpdate != null) {
            this.sendUpdate();
        }
    }
    
    @Override
    public void reloadConnections() {
        this.lastTickIndexToFlow.clear();
    }
    
    private void sendUpdate() {
        final WorldServer worldServer = (WorldServer)((TileEntity)this.tile).func_145831_w();
        final PlayerChunkMapEntry playerChunkMap = worldServer.func_184164_w().func_187301_b(((TileEntity)this.tile).func_174877_v().func_177958_n() >> 4, ((TileEntity)this.tile).func_174877_v().func_177952_p() >> 4);
        if (playerChunkMap != null) {
            playerChunkMap.field_187283_c.forEach(playerMP -> CrystalUpdateBatcher.queData(this.batchedUpdate, playerMP));
        }
        this.batchedUpdate = null;
    }
}
