// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import java.io.IOException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.core.network.IStreamableGui;
import net.minecraft.entity.Entity;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketGuiUpdateEntity extends ForestryPacket implements IForestryPacketClient
{
    private final Entity entity;
    private final IStreamableGui streamableGui;
    
    public PacketGuiUpdateEntity(final IStreamableGui streamableGui, final Entity entity) {
        this.entity = entity;
        this.streamableGui = streamableGui;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.GUI_UPDATE_ENTITY;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.writeEntityById(this.entity);
        this.streamableGui.writeGuiData(data);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final Entity entity = data.readEntityById(player.field_70170_p);
            if (entity instanceof IStreamableGui) {
                ((IStreamableGui)entity).readGuiData(data);
            }
        }
    }
}
