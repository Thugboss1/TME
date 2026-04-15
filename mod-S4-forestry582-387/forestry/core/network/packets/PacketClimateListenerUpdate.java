// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import java.io.IOException;
import forestry.api.climate.IClimateListener;
import forestry.core.climate.ClimateRoot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdClient;
import forestry.core.network.PacketBufferForestry;
import forestry.api.climate.IClimateState;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketClimateListenerUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final IClimateState state;
    
    public PacketClimateListenerUpdate(final BlockPos pos, final IClimateState state) {
        this.pos = pos;
        this.state = state;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeClimateState(this.state);
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.CLIMATE_LISTENER_UPDATE;
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final IClimateState state = data.readClimateState();
            final IClimateListener listener = ClimateRoot.getInstance().getListener(player.field_70170_p, pos);
            if (listener != null) {
                listener.setClimateState(state);
            }
        }
    }
}
