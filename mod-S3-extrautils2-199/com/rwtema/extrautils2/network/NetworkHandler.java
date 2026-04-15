// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.Logger;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import com.google.common.base.Throwables;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.channel.ChannelFutureListener;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.FMLOutboundHandler;
import java.util.Iterator;
import com.google.common.collect.Iterables;
import java.util.Map;
import com.rwtema.extrautils2.utils.LogHelper;
import com.rwtema.extrautils2.ExtraUtils2;
import io.netty.channel.ChannelHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import net.minecraftforge.fml.relauncher.Side;
import java.util.EnumMap;

public class NetworkHandler
{
    public static EnumMap<Side, FMLEmbeddedChannel> channels;
    
    public static void init(final ASMDataTable asmData) {
        for (final ASMDataTable.ASMData data : asmData.getAll(XUPacket.class.getName())) {
            registerPacket(data.getClassName());
        }
        NetworkHandler.channels = NetworkRegistry.INSTANCE.newChannel("XU2", new ChannelHandler[] { (ChannelHandler)new PacketCodec(), (ChannelHandler)ExtraUtils2.proxy.getNewPacketHandler() });
        LogHelper.oneTimeInfo("Network Init");
        LogHelper.oneTimeInfo("Start " + NetworkHandler.channels);
        for (final Map.Entry<Side, FMLEmbeddedChannel> entry : NetworkHandler.channels.entrySet()) {
            final FMLEmbeddedChannel value = entry.getValue();
            if (value != null) {
                final Side side = entry.getKey();
                LogHelper.oneTimeInfo("Start Side:  " + side + " ");
                final Map.Entry[] array = (Map.Entry[])Iterables.toArray((Iterable)value.pipeline(), (Class)Map.Entry.class);
                for (int i = 0, arrayLength = array.length; i < arrayLength; ++i) {
                    final Map.Entry handlerEntry = array[i];
                    LogHelper.oneTimeInfo("Start Channel Handler: (" + side + ")(" + i + ") " + handlerEntry.getKey() + " - " + handlerEntry.getValue());
                }
            }
        }
    }
    
    public static void checkPacket(final XUPacketBase packet, final Side properSenderSide) {
        LogHelper.oneTimeInfo("Check Packet " + properSenderSide);
        if (!packet.isValidSenderSide(properSenderSide)) {
            throw new RuntimeException("Sending packet class" + packet.getClass().getSimpleName() + " from wrong side");
        }
    }
    
    public static void sendToAllPlayers(final XUPacketBase packet) {
        checkPacket(packet, Side.SERVER);
        NetworkHandler.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALL);
        NetworkHandler.channels.get(Side.SERVER).writeOutbound(new Object[] { packet });
    }
    
    public static void sendPacketToPlayer(final XUPacketBase packet, final EntityPlayer player) {
        checkPacket(packet, Side.SERVER);
        if (!PlayerHelper.isPlayerReal(player)) {
            return;
        }
        NetworkHandler.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.PLAYER);
        NetworkHandler.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)player);
        NetworkHandler.channels.get(Side.SERVER).writeOutbound(new Object[] { packet });
    }
    
    public static void sendToAllAround(final XUPacketBase packet, final int dimension, final double x, final double y, final double z, final double range) {
        sendToAllAround(packet, new NetworkRegistry.TargetPoint(dimension, x, y, z, range));
    }
    
    public static void sendToAllAround(final XUPacketBase packet, final NetworkRegistry.TargetPoint point) {
        checkPacket(packet, Side.SERVER);
        NetworkHandler.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALLAROUNDPOINT);
        NetworkHandler.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)point);
        NetworkHandler.channels.get(Side.SERVER).writeAndFlush((Object)packet).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public static void sendPacketToServer(final XUPacketBase packet) {
        checkPacket(packet, Side.CLIENT);
        NetworkHandler.channels.get(Side.CLIENT).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.TOSERVER);
        NetworkHandler.channels.get(Side.CLIENT).writeOutbound(new Object[] { packet });
    }
    
    private static void registerPacket(final String s) {
        try {
            final Class<?> clazz = Class.forName(s);
            if (!XUPacketBase.class.isAssignableFrom(clazz)) {
                throw new RuntimeException("Invalid Class for packet: " + s);
            }
            LogHelper.oneTimeInfo("Register Packet");
            try {
                clazz.newInstance();
            }
            catch (final Throwable throwable) {
                throw Throwables.propagate(throwable);
            }
            PacketCodec.addClass(clazz);
        }
        catch (final ClassNotFoundException e) {
            throw new RuntimeException("Presented class (" + s + ") missing, FML Bug?", e);
        }
        catch (final NoClassDefFoundError e2) {
            throw new RuntimeException(s + " can't be created", e2);
        }
    }
    
    public static void sendCrash(final Throwable throwable, final EntityPlayer callback) {
        LogHelper.oneTimeInfo("Sending Crash");
        try {
            final StringWriter sw = new StringWriter();
            final PrintWriter pw = new PrintWriter(sw);
            throwable.printStackTrace(pw);
            final String s = sw.toString();
            sendPacketToPlayer(new PacketCrashLog(s), callback);
        }
        catch (final Throwable t) {}
    }
    
    static {
        LogHelper.oneTimeInfo("Network Handler Static Init");
    }
    
    @XUPacket
    public static class PacketCrashLog extends XUPacketServerToClient
    {
        static Logger logger;
        String string;
        
        public PacketCrashLog() {
        }
        
        public PacketCrashLog(final String string) {
            this.string = string;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeString(this.string);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.string = this.readString();
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public Runnable doStuffClient() {
            PacketCrashLog.logger.info("Server Packet Crash");
            PacketCrashLog.logger.info(this.string);
            return null;
        }
        
        static {
            PacketCrashLog.logger = LogManager.getLogger("extrautils2_Crash");
        }
    }
    
    public @interface XUPacket {
    }
}
