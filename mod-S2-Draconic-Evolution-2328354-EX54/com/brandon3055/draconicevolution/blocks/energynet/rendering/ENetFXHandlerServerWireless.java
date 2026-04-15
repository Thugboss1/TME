// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.energynet.rendering;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.world.WorldServer;
import java.util.HashMap;
import java.util.Map;
import com.brandon3055.draconicevolution.network.CrystalUpdateBatcher;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalWirelessIO;

public class ENetFXHandlerServerWireless extends ENetFXHandler<TileCrystalWirelessIO>
{
    private CrystalUpdateBatcher.BatchedCrystalUpdate batchedUpdate;
    private Map<Byte, Byte> lastTickIndexToFlow;
    private Map<Byte, Byte> lastTickIndexToRFlow;
    private int lastTickEnergy;
    
    public ENetFXHandlerServerWireless(final TileCrystalWirelessIO tile) {
        super(tile);
        this.lastTickIndexToFlow = new HashMap<Byte, Byte>();
        this.lastTickIndexToRFlow = new HashMap<Byte, Byte>();
        this.lastTickEnergy = -1;
    }
    
    @Override
    public void update() {
    }
    
    @Override
    public void detectAndSendChanges() {
        final CrystalUpdateBatcher.BatchedCrystalUpdate update = new CrystalUpdateBatcher.BatchedCrystalUpdate(((TileCrystalWirelessIO)this.tile).getIDHash(), ((TileCrystalWirelessIO)this.tile).getEnergyStored());
        for (byte i = 0; i < ((TileCrystalWirelessIO)this.tile).flowRates.size(); ++i) {
            final byte flow = ((TileCrystalWirelessIO)this.tile).flowRates.get(i);
            if (!this.lastTickIndexToFlow.containsKey(i) || this.lastTickIndexToFlow.get(i) != flow) {
                update.indexToFlowMap.put(i, flow);
                this.lastTickIndexToFlow.put(i, flow);
            }
        }
        for (byte i = 0; i < ((TileCrystalWirelessIO)this.tile).receiverFlowRates.size(); ++i) {
            final byte flow = ((TileCrystalWirelessIO)this.tile).receiverFlowRates.get(i);
            if (!this.lastTickIndexToRFlow.containsKey(i) || this.lastTickIndexToRFlow.get(i) != flow) {
                update.indexToFlowMap.put((byte)(i + 128), flow);
                this.lastTickIndexToRFlow.put((byte)(i + 128), flow);
            }
        }
        if (update.indexToFlowMap.size() > 0 || Math.abs(this.lastTickEnergy - ((TileCrystalWirelessIO)this.tile).getEnergyStored()) > 100) {
            this.lastTickEnergy = ((TileCrystalWirelessIO)this.tile).getEnergyStored();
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
        final PlayerChunkMapEntry playerChunkMap = ((WorldServer)((TileCrystalWirelessIO)this.tile).func_145831_w()).func_184164_w().func_187301_b(((TileCrystalWirelessIO)this.tile).func_174877_v().func_177958_n() >> 4, ((TileCrystalWirelessIO)this.tile).func_174877_v().func_177952_p() >> 4);
        if (playerChunkMap != null) {
            playerChunkMap.field_187283_c.forEach(playerMP -> CrystalUpdateBatcher.queData(this.batchedUpdate, playerMP));
        }
        this.batchedUpdate = null;
    }
}
