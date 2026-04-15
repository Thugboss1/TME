// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.network;

import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.INetHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.util.Iterator;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class CeramicsNetwork
{
    public static final SimpleNetworkWrapper INSTANCE;
    private static int id;
    
    public static void registerPackets() {
        final PacketHandler handler = new PacketHandler();
        CeramicsNetwork.INSTANCE.registerMessage((IMessageHandler)handler, (Class)FluidUpdatePacket.class, CeramicsNetwork.id++, Side.CLIENT);
        CeramicsNetwork.INSTANCE.registerMessage((IMessageHandler)handler, (Class)BarrelSizeChangedPacket.class, CeramicsNetwork.id++, Side.CLIENT);
        CeramicsNetwork.INSTANCE.registerMessage((IMessageHandler)handler, (Class)ExtensionMasterUpdatePacket.class, CeramicsNetwork.id++, Side.CLIENT);
        CeramicsNetwork.INSTANCE.registerMessage((IMessageHandler)handler, (Class)ChannelConnectionPacket.class, CeramicsNetwork.id++, Side.CLIENT);
        CeramicsNetwork.INSTANCE.registerMessage((IMessageHandler)handler, (Class)ChannelFlowPacket.class, CeramicsNetwork.id++, Side.CLIENT);
    }
    
    public static void sendToAllAround(final World world, final BlockPos pos, final PacketBase message) {
        CeramicsNetwork.INSTANCE.sendToAllAround((IMessage)message, new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 64.0));
    }
    
    public static void sendToClients(final WorldServer world, final BlockPos pos, final PacketBase packet) {
        final Chunk chunk = world.func_175726_f(pos);
        for (final EntityPlayer player : world.field_73010_i) {
            if (!(player instanceof EntityPlayerMP)) {
                continue;
            }
            final EntityPlayerMP playerMP = (EntityPlayerMP)player;
            if (!world.func_184164_w().func_72694_a(playerMP, chunk.field_76635_g, chunk.field_76647_h)) {
                continue;
            }
            CeramicsNetwork.INSTANCE.sendTo((IMessage)packet, playerMP);
        }
    }
    
    static {
        INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("ceramics");
        CeramicsNetwork.id = 0;
    }
    
    public static class PacketHandler implements IMessageHandler<PacketBase, IMessage>
    {
        public IMessage onMessage(final PacketBase message, final MessageContext ctx) {
            if (ctx.side.isClient()) {
                final NetHandlerPlayClient handler = ctx.getClientHandler();
                FMLCommonHandler.instance().getWorldThread((INetHandler)handler).func_152344_a(() -> message.handleClient(handler));
                return null;
            }
            throw new UnsupportedOperationException("Serverside only packets not currently supported");
        }
    }
}
