// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.network;

import io.netty.buffer.ByteBuf;
import java.lang.reflect.InvocationTargetException;
import appeng.core.AELog;
import net.minecraft.util.IThreadListener;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketThreadUtil;
import net.minecraft.client.Minecraft;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.PacketCallState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import net.minecraft.network.INetHandler;
import appeng.core.sync.AppEngPacketHandlerBase;

public class AppEngClientPacketHandler extends AppEngPacketHandlerBase implements IPacketHandler
{
    @Override
    public void onPacketData(final INetworkInfo manager, final INetHandler handler, final FMLProxyPacket packet, final EntityPlayer player) {
        final ByteBuf stream = packet.payload();
        try {
            final int packetType = stream.readInt();
            final AppEngPacket pack = PacketTypes.getPacket(packetType).parsePacket(stream);
            final PacketCallState callState = new PacketCallState() {
                @Override
                public void call(final AppEngPacket appEngPacket) {
                    appEngPacket.clientPacketData(manager, appEngPacket, (EntityPlayer)Minecraft.func_71410_x().field_71439_g);
                }
            };
            pack.setCallParam(callState);
            PacketThreadUtil.func_180031_a((Packet)pack, handler, (IThreadListener)Minecraft.func_71410_x());
            callState.call(pack);
        }
        catch (final InstantiationException e) {
            AELog.debug(e);
        }
        catch (final IllegalAccessException e2) {
            AELog.debug(e2);
        }
        catch (final IllegalArgumentException e3) {
            AELog.debug(e3);
        }
        catch (final InvocationTargetException e4) {
            AELog.debug(e4);
        }
    }
}
