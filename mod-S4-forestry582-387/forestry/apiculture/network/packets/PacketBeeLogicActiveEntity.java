// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.network.packets;

import java.io.IOException;
import forestry.api.apiculture.IBeekeepingLogic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import net.minecraft.network.PacketBuffer;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.api.apiculture.IBeeHousing;
import forestry.apiculture.BeekeepingLogic;
import net.minecraft.entity.Entity;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketBeeLogicActiveEntity extends ForestryPacket implements IForestryPacketClient
{
    private final Entity entity;
    private final BeekeepingLogic beekeepingLogic;
    
    public PacketBeeLogicActiveEntity(final IBeeHousing housing, final Entity entity) {
        this.entity = entity;
        this.beekeepingLogic = (BeekeepingLogic)housing.getBeekeepingLogic();
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.BEE_LOGIC_ACTIVE_ENTITY;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.writeEntityById(this.entity);
        this.beekeepingLogic.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final Entity entity = data.readEntityById(player.field_70170_p);
            if (entity instanceof IBeeHousing) {
                final IBeeHousing beeHousing = (IBeeHousing)entity;
                final IBeekeepingLogic beekeepingLogic = beeHousing.getBeekeepingLogic();
                if (beekeepingLogic instanceof BeekeepingLogic) {
                    beekeepingLogic.readData(data);
                }
            }
        }
    }
}
