// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import java.io.ObjectInputStream;
import net.bdew.lib.BdLib$;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import java.util.List;
import io.netty.channel.ChannelHandlerContext;
import scala.collection.mutable.Set;
import java.util.concurrent.ConcurrentHashMap;
import scala.reflect.ScalaSignature;
import io.netty.channel.ChannelHandler;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import io.netty.handler.codec.MessageToMessageCodec;

@ChannelHandler.Sharable
@ScalaSignature(bytes = "\u0006\u0001\u0005ed\u0001B\u0001\u0003\u0001-\u0011acU3sS\u0006d\u0017N_3e\u001b\u0016\u001c8/Y4f\u0007>$Wm\u0019\u0006\u0003\u0007\u0011\tqA\\3uo>\u00148N\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\u000b\u0003\u00191\u001a\"\u0001A\u0007\u0011\t99\u0012DJ\u0007\u0002\u001f)\u0011\u0001#E\u0001\u0006G>$Wm\u0019\u0006\u0003%M\tq\u0001[1oI2,'O\u0003\u0002\u0015+\u0005)a.\u001a;us*\ta#\u0001\u0002j_&\u0011\u0001d\u0004\u0002\u0016\u001b\u0016\u001c8/Y4f)>lUm]:bO\u0016\u001cu\u000eZ3d!\tQB%D\u0001\u001c\u0015\taR$\u0001\u0005j]R,'O\\1m\u0015\t\u0019aD\u0003\u0002 A\u000511m\\7n_:T!!\t\u0012\u0002\u0007\u0019lGN\u0003\u0002$\u0011\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017BA\u0013\u001c\u000591U\n\u0014)s_bL\b+Y2lKR\u00042a\n\u0015+\u001b\u0005\u0011\u0011BA\u0015\u0003\u0005-\u0011\u0015m]3NKN\u001c\u0018mZ3\u0011\u0005-bC\u0002\u0001\u0003\u0006[\u0001\u0011\rA\f\u0002\u0002)F\u0011q&\u000e\t\u0003aMj\u0011!\r\u0006\u0002e\u0005)1oY1mC&\u0011A'\r\u0002\b\u001d>$\b.\u001b8h!\t9c'\u0003\u00028\u0005\tQa*\u001a;DQ\u0006tg.\u001a7\t\u000be\u0002A\u0011\u0001\u001e\u0002\rqJg.\u001b;?)\u0005Y\u0004cA\u0014\u0001U!)Q\b\u0001C\u0001}\u00051QM\\2pI\u0016$Ba\u0010\"K\u0019B\u0011\u0001\u0007Q\u0005\u0003\u0003F\u0012A!\u00168ji\")1\t\u0010a\u0001\t\u0006\u00191\r\u001e=\u0011\u0005\u0015CU\"\u0001$\u000b\u0005\u001d\u001b\u0012aB2iC:tW\r\\\u0005\u0003\u0013\u001a\u0013Qc\u00115b]:,G\u000eS1oI2,'oQ8oi\u0016DH\u000fC\u0003Ly\u0001\u0007a%A\u0002ng\u001eDQ!\u0014\u001fA\u00029\u000b1a\\;u!\ryEKV\u0007\u0002!*\u0011\u0011KU\u0001\u0005kRLGNC\u0001T\u0003\u0011Q\u0017M^1\n\u0005U\u0003&\u0001\u0002'jgR\u0004\"\u0001M,\n\u0005a\u000b$AB!osJ+g\rC\u0003[\u0001\u0011\u00051,\u0001\u0004eK\u000e|G-\u001a\u000b\u0005\u007fqkf\fC\u0003D3\u0002\u0007A\tC\u0003L3\u0002\u0007\u0011\u0004C\u0003N3\u0002\u0007a\n\u000b\u0002\u0001AB\u0011\u0011-\u001c\b\u0003E.t!a\u00196\u000f\u0005\u0011LgBA3i\u001b\u00051'BA4\u000b\u0003\u0019a$o\\8u}%\ta#\u0003\u0002\u0015+%\u0011qiE\u0005\u0003Y\u001a\u000bab\u00115b]:,G\u000eS1oI2,'/\u0003\u0002o_\nA1\u000b[1sC\ndWM\u0003\u0002m\r\u001e)\u0011O\u0001E\u0001e\u000612+\u001a:jC2L'0\u001a3NKN\u001c\u0018mZ3D_\u0012,7\r\u0005\u0002(g\u001a)\u0011A\u0001E\u0001iN\u00111O\u0016\u0005\u0006sM$\tA\u001e\u000b\u0002e\"9\u0001p\u001db\u0001\n\u0003I\u0018\u0001\u0004<bY&$7\t\\1tg\u0016\u001cX#\u0001>\u0011\u000bm\f\t!!\u0002\u000e\u0003qT!! @\u0002\u000f5,H/\u00192mK*\u0011q0M\u0001\u000bG>dG.Z2uS>t\u0017bAA\u0002y\n\u00191+\u001a;\u0011\t\u0005\u001d\u0011Q\u0002\b\u0004a\u0005%\u0011bAA\u0006c\u00051\u0001K]3eK\u001aLA!a\u0004\u0002\u0012\t11\u000b\u001e:j]\u001eT1!a\u00032\u0011\u001d\t)b\u001dQ\u0001\ni\fQB^1mS\u0012\u001cE.Y:tKN\u0004\u0003\u0002CA\rg\n\u0007I\u0011A=\u0002%Y\fG.\u001b3DY\u0006\u001c8\u000f\u0015:fM&DXm\u001d\u0005\b\u0003;\u0019\b\u0015!\u0003{\u0003M1\u0018\r\\5e\u00072\f7o\u001d)sK\u001aL\u00070Z:!\u0011%\t\tc\u001db\u0001\n\u0003\t\u0019#A\bwC2LGm\u00117bgN\u001c\u0015m\u00195f+\t\t)\u0003\u0005\u0005\u0002(\u00055\u0012QAA\u0019\u001b\t\tICC\u0002\u0002,A\u000b!bY8oGV\u0014(/\u001a8u\u0013\u0011\ty#!\u000b\u0003#\r{gnY;se\u0016tG\u000fS1tQ6\u000b\u0007\u000f\u0005\u0003\u00024\u0005eRBAA\u001b\u0015\r\t9DU\u0001\u0005Y\u0006tw-\u0003\u0003\u0002<\u0005U\"a\u0002\"p_2,\u0017M\u001c\u0005\t\u0003\u007f\u0019\b\u0015!\u0003\u0002&\u0005\u0001b/\u00197jI\u000ec\u0017m]:DC\u000eDW\r\t\u0005\n\u0003\u0007\u001a\b\u0019!C\u0001\u0003\u000b\nQ\"\u001a8g_J\u001cWMR5mi\u0016\u0014XCAA$!\r\u0001\u0014\u0011J\u0005\u0004\u0003w\t\u0004\"CA'g\u0002\u0007I\u0011AA(\u0003E)gNZ8sG\u00164\u0015\u000e\u001c;fe~#S-\u001d\u000b\u0004\u007f\u0005E\u0003BCA*\u0003\u0017\n\t\u00111\u0001\u0002H\u0005\u0019\u0001\u0010J\u0019\t\u0011\u0005]3\u000f)Q\u0005\u0003\u000f\na\"\u001a8g_J\u001cWMR5mi\u0016\u0014\b\u0005C\u0004\u0002\\M$\t!!\u0018\u0002\u001b\u0005$GMV1mS\u0012\u001cE.Y:t)\ry\u0014q\f\u0005\t\u0003C\nI\u00061\u0001\u0002d\u0005)1\r\\1{uB\"\u0011QMA7!\u0019\t9!a\u001a\u0002l%!\u0011\u0011NA\t\u0005\u0015\u0019E.Y:t!\rY\u0013Q\u000e\u0003\r\u0003_\ny&!A\u0001\u0002\u000b\u0005\u0011\u0011\u000f\u0002\u0004?\u0012\u0012\u0014cA\u0018\u0002tA\u0019\u0001'!\u001e\n\u0007\u0005]\u0014GA\u0002B]f\u0004")
public class SerializedMessageCodec<T extends NetChannel> extends MessageToMessageCodec<FMLProxyPacket, BaseMessage<T>>
{
    public static void addValidClass(final Class<?> clazz) {
        SerializedMessageCodec$.MODULE$.addValidClass(clazz);
    }
    
    public static void enforceFilter_$eq(final boolean x$1) {
        SerializedMessageCodec$.MODULE$.enforceFilter_$eq(x$1);
    }
    
    public static boolean enforceFilter() {
        return SerializedMessageCodec$.MODULE$.enforceFilter();
    }
    
    public static ConcurrentHashMap<String, Boolean> validClassCache() {
        return SerializedMessageCodec$.MODULE$.validClassCache();
    }
    
    public static Set<String> validClassPrefixes() {
        return SerializedMessageCodec$.MODULE$.validClassPrefixes();
    }
    
    public static Set<String> validClasses() {
        return SerializedMessageCodec$.MODULE$.validClasses();
    }
    
    public void encode(final ChannelHandlerContext ctx, final BaseMessage<T> msg, final List<Object> out) {
        final PacketBuffer buff = new PacketBuffer(Unpooled.buffer());
        final ObjectOutputStream writer = new ObjectOutputStream((OutputStream)new ByteBufOutputStream((ByteBuf)buff));
        writer.writeObject(msg);
        final FMLProxyPacket pkt = new FMLProxyPacket(buff, (String)ctx.channel().attr(NetworkRegistry.FML_CHANNEL).get());
        out.add(pkt);
    }
    
    public void decode(final ChannelHandlerContext ctx, final FMLProxyPacket msg, final List<Object> out) {
        try {
            final ObjectInputStream reader = (ObjectInputStream)new SerializedMessageCodec$$anon.SerializedMessageCodec$$anon$1(this, msg);
            out.add(reader.readObject());
        }
        finally {
            final Throwable t;
            BdLib$.MODULE$.log().error("Error decoding packet", t);
        }
    }
}
