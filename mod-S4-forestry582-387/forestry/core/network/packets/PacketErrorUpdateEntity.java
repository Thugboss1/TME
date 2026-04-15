// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import net.minecraft.network.PacketBuffer;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.api.core.IErrorLogicSource;
import forestry.api.core.IErrorLogic;
import net.minecraft.entity.Entity;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketErrorUpdateEntity extends ForestryPacket implements IForestryPacketClient
{
    private final Entity entity;
    private final IErrorLogic errorLogic;
    
    public PacketErrorUpdateEntity(final Entity entity, final IErrorLogicSource errorLogicSource) {
        this.entity = entity;
        this.errorLogic = errorLogicSource.getErrorLogic();
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.ERROR_UPDATE_ENTITY;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.writeEntityById(this.entity);
        this.errorLogic.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final Entity entity = data.readEntityById(player.field_70170_p);
            if (entity instanceof IErrorLogicSource) {
                final IErrorLogicSource errorSourceTile = (IErrorLogicSource)entity;
                final IErrorLogic errorLogic = errorSourceTile.getErrorLogic();
                errorLogic.readData(data);
            }
        }
    }
}
