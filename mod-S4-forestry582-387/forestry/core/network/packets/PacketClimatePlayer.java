// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import java.io.IOException;
import forestry.core.ClimateHandlerClient;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdClient;
import forestry.core.network.PacketBufferForestry;
import forestry.api.climate.IClimateState;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketClimatePlayer extends ForestryPacket implements IForestryPacketClient
{
    private IClimateState climateState;
    
    public PacketClimatePlayer(final IClimateState climateState) {
        this.climateState = climateState;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.writeClimateState(this.climateState);
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.CLIMATE_PLAYER;
    }
    
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            ClimateHandlerClient.setCurrentState(data.readClimateState());
        }
    }
}
