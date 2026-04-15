// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.network.packets;

import forestry.apiculture.render.TextureHabitatLocator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdClient;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketHabitatBiomePointer extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    
    public PacketHabitatBiomePointer(final BlockPos coordinates) {
        this.pos = coordinates;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.HABITAT_BIOME_POINTER;
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final BlockPos pos = data.func_179259_c();
            TextureHabitatLocator.getInstance().setTargetCoordinates(pos);
        }
    }
}
