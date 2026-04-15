// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.network.packet;

import io.netty.buffer.ByteBuf;
import lain.mods.cos.CosmeticArmorReworked;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import lain.mods.cos.network.NetworkPacket;

public class PacketOpenCosArmorInventory extends NetworkPacket
{
    @Override
    public void handlePacketClient() {
    }
    
    @Override
    public void handlePacketServer(final EntityPlayerMP player) {
        FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
            player.field_71070_bA.func_75134_a((EntityPlayer)player);
            player.openGui((Object)CosmeticArmorReworked.instance, 1, player.field_70170_p, (int)player.field_70165_t, (int)player.field_70163_u, (int)player.field_70161_v);
        });
    }
    
    @Override
    public void readFromBuffer(final ByteBuf buf) {
    }
    
    @Override
    public void writeToBuffer(final ByteBuf buf) {
    }
}
