// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.network;

import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import net.minecraftforge.fml.relauncher.Side;
import java.util.EnumMap;
import scala.Tuple2;
import scala.runtime.BoxedUnit;
import scala.PartialFunction;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.bdew.lib.network.NetChannel;
import net.bdew.lib.network.BaseMessage;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001i9Q!\u0001\u0002\t\u00025\t!BT3u\u0011\u0006tG\r\\3s\u0015\t\u0019A!A\u0004oKR<xN]6\u000b\u0005\u00151\u0011AC7vYRL'\r\\8dW*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0001\"AD\b\u000e\u0003\t1Q\u0001\u0005\u0002\t\u0002E\u0011!BT3u\u0011\u0006tG\r\\3s'\ty!\u0003\u0005\u0002\u0014+5\tAC\u0003\u0002\u0004\r%\u0011a\u0003\u0006\u0002\u000b\u001d\u0016$8\t[1o]\u0016d\u0007\"\u0002\r\u0010\t\u0003I\u0012A\u0002\u001fj]&$h\bF\u0001\u000e\u0001")
public final class NetHandler
{
    public static void sendToServer(final BaseMessage<NetHandler$> message) {
        NetHandler$.MODULE$.sendToServer((BaseMessage<NetChannel>)message);
    }
    
    public static void sendToDimension(final BaseMessage<NetHandler$> message, final int dimensionId) {
        NetHandler$.MODULE$.sendToDimension((BaseMessage<NetChannel>)message, dimensionId);
    }
    
    public static void sendToAllAround(final BaseMessage<NetHandler$> message, final NetworkRegistry.TargetPoint point) {
        NetHandler$.MODULE$.sendToAllAround((BaseMessage<NetChannel>)message, point);
    }
    
    public static void sendTo(final BaseMessage<NetHandler$> message, final EntityPlayerMP player) {
        NetHandler$.MODULE$.sendTo((BaseMessage<NetChannel>)message, player);
    }
    
    public static void sendToAll(final BaseMessage<NetHandler$> message) {
        NetHandler$.MODULE$.sendToAll((BaseMessage<NetChannel>)message);
    }
    
    public static void regClientHandler(final PartialFunction<BaseMessage<NetHandler$>, BoxedUnit> f) {
        NetHandler$.MODULE$.regClientHandler((PartialFunction<BaseMessage<NetChannel>, BoxedUnit>)f);
    }
    
    public static void regServerHandler(final PartialFunction<Tuple2<BaseMessage<NetHandler$>, EntityPlayerMP>, BoxedUnit> f) {
        NetHandler$.MODULE$.regServerHandler((PartialFunction<Tuple2<BaseMessage<NetChannel>, EntityPlayerMP>, BoxedUnit>)f);
    }
    
    public static void serverChain_$eq(final PartialFunction<Tuple2<BaseMessage<NetHandler$>, EntityPlayerMP>, BoxedUnit> x$1) {
        NetHandler$.MODULE$.serverChain_$eq((PartialFunction<Tuple2<BaseMessage<NetChannel>, EntityPlayerMP>, BoxedUnit>)x$1);
    }
    
    public static PartialFunction<Tuple2<BaseMessage<NetHandler$>, EntityPlayerMP>, BoxedUnit> serverChain() {
        return (PartialFunction<Tuple2<BaseMessage<NetHandler$>, EntityPlayerMP>, BoxedUnit>)NetHandler$.MODULE$.serverChain();
    }
    
    public static void clientChain_$eq(final PartialFunction<BaseMessage<NetHandler$>, BoxedUnit> x$1) {
        NetHandler$.MODULE$.clientChain_$eq((PartialFunction<BaseMessage<NetChannel>, BoxedUnit>)x$1);
    }
    
    public static PartialFunction<BaseMessage<NetHandler$>, BoxedUnit> clientChain() {
        return (PartialFunction<BaseMessage<NetHandler$>, BoxedUnit>)NetHandler$.MODULE$.clientChain();
    }
    
    public static void init() {
        NetHandler$.MODULE$.init();
    }
    
    public static NetChannel.NetChannel$ClientHandler$ ClientHandler() {
        return NetHandler$.MODULE$.ClientHandler();
    }
    
    public static NetChannel.NetChannel$ServerHandler$ ServerHandler() {
        return NetHandler$.MODULE$.ServerHandler();
    }
    
    public static void channels_$eq(final EnumMap<Side, FMLEmbeddedChannel> x$1) {
        NetHandler$.MODULE$.channels_$eq(x$1);
    }
    
    public static EnumMap<Side, FMLEmbeddedChannel> channels() {
        return NetHandler$.MODULE$.channels();
    }
    
    public static String name() {
        return NetHandler$.MODULE$.name();
    }
}
