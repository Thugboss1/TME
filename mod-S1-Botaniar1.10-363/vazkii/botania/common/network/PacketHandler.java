// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.network;

import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public final class PacketHandler
{
    private static final SimpleNetworkWrapper HANDLER;
    
    public static void init() {
        int id = 0;
        PacketHandler.HANDLER.registerMessage((Class)PacketBotaniaEffect.Handler.class, (Class)PacketBotaniaEffect.class, id++, Side.CLIENT);
        PacketHandler.HANDLER.registerMessage((Class)PacketLeftClick.Handler.class, (Class)PacketLeftClick.class, id++, Side.SERVER);
        PacketHandler.HANDLER.registerMessage((Class)PacketDodge.Handler.class, (Class)PacketDodge.class, id++, Side.SERVER);
        PacketHandler.HANDLER.registerMessage((Class)PacketJump.Handler.class, (Class)PacketJump.class, id++, Side.SERVER);
        PacketHandler.HANDLER.registerMessage((Class)PacketItemAge.Handler.class, (Class)PacketItemAge.class, id++, Side.CLIENT);
    }
    
    public static void sendToNearby(final World world, final BlockPos pos, final IMessage toSend) {
        if (world instanceof WorldServer) {
            final WorldServer ws = (WorldServer)world;
            for (final EntityPlayer player : ws.field_73010_i) {
                final EntityPlayerMP playerMP = (EntityPlayerMP)player;
                if (playerMP.func_174818_b(pos) < 4096.0 && ws.func_184164_w().func_72694_a(playerMP, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4)) {
                    PacketHandler.HANDLER.sendTo(toSend, playerMP);
                }
            }
        }
    }
    
    public static void sendToNearby(final World world, final Entity e, final IMessage toSend) {
        sendToNearby(world, new BlockPos(e), toSend);
    }
    
    public static void sendTo(final EntityPlayerMP playerMP, final IMessage toSend) {
        PacketHandler.HANDLER.sendTo(toSend, playerMP);
    }
    
    public static void sendToServer(final IMessage msg) {
        PacketHandler.HANDLER.sendToServer(msg);
    }
    
    private PacketHandler() {
    }
    
    static {
        HANDLER = new SimpleNetworkWrapper("botania");
    }
}
