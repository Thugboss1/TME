// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.network.packet;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import lain.mods.cos.network.NetworkPacket;

public class PacketOpenNormalInventory extends NetworkPacket
{
    @Override
    public void handlePacketClient() {
    }
    
    @Override
    public void handlePacketServer(final EntityPlayerMP player) {
        FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
            player.field_71070_bA.func_75134_a((EntityPlayer)player);
            player.field_71070_bA = player.field_71069_bz;
        });
    }
    
    @Override
    public void readFromBuffer(final ByteBuf buf) {
    }
    
    @Override
    public void writeToBuffer(final ByteBuf buf) {
    }
}
