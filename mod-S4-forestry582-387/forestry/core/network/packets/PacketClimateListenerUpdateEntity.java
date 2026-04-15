// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import java.io.IOException;
import forestry.api.climate.IClimateListener;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.api.climate.ClimateCapabilities;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdClient;
import forestry.core.network.PacketBufferForestry;
import forestry.api.climate.IClimateState;
import net.minecraft.entity.Entity;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketClimateListenerUpdateEntity extends ForestryPacket implements IForestryPacketClient
{
    private final Entity entity;
    private final IClimateState state;
    
    public PacketClimateListenerUpdateEntity(final Entity entity, final IClimateState state) {
        this.entity = entity;
        this.state = state;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.writeEntityById(this.entity);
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
            final Entity entity = data.readEntityById(player.field_70170_p);
            final IClimateState state = data.readClimateState();
            if (entity != null && entity.hasCapability((Capability)ClimateCapabilities.CLIMATE_LISTENER, (EnumFacing)null)) {
                final IClimateListener listener = (IClimateListener)entity.getCapability((Capability)ClimateCapabilities.CLIMATE_LISTENER, (EnumFacing)null);
                if (listener != null) {
                    listener.setClimateState(state);
                }
            }
        }
    }
}
