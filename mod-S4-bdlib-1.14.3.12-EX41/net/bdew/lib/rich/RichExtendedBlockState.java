// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import scala.Tuple2;
import scala.collection.Traversable;
import net.minecraftforge.common.property.IExtendedBlockState;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u001dc\u0001B\u0001\u0003\u0005-\u0011aCU5dQ\u0016CH/\u001a8eK\u0012\u0014En\\2l'R\fG/\u001a\u0006\u0003\u0007\u0011\tAA]5dQ*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019\"\u0001\u0001\u0007\u0011\u00055\u0001R\"\u0001\b\u000b\u0003=\tQa]2bY\u0006L!!\u0005\b\u0003\r\u0005s\u0017PV1m\u0011!\u0019\u0002A!b\u0001\n\u0003!\u0012!\u0001<\u0016\u0003U\u0001\"AF\u000f\u000e\u0003]Q!\u0001G\r\u0002\u0011A\u0014x\u000e]3sifT!AG\u000e\u0002\r\r|W.\\8o\u0015\ta\u0002\"\u0001\bnS:,7M]1gi\u001a|'oZ3\n\u0005y9\"aE%FqR,g\u000eZ3e\u00052|7m[*uCR,\u0007\u0002\u0003\u0011\u0001\u0005\u0003\u0005\u000b\u0011B\u000b\u0002\u0005Y\u0004\u0003\"\u0002\u0012\u0001\t\u0003\u0019\u0013A\u0002\u001fj]&$h\b\u0006\u0002%MA\u0011Q\u0005A\u0007\u0002\u0005!)1#\ta\u0001+!)\u0001\u0006\u0001C\u0001S\u0005\u0001r/\u001b;i!J|\u0007/\u001a:uS\u0016\u001cX\t_\u000b\u0003U\u0005#\"!F\u0016\t\u000b1:\u0003\u0019A\u0017\u0002\tY\fGn\u001d\t\u0004]YJdBA\u00185\u001d\t\u00014'D\u00012\u0015\t\u0011$\"\u0001\u0004=e>|GOP\u0005\u0002\u001f%\u0011QGD\u0001\ba\u0006\u001c7.Y4f\u0013\t9\u0004HA\u0006Ue\u00064XM]:bE2,'BA\u001b\u000f!\u0011i!\bP \n\u0005mr!A\u0002+va2,'\u0007E\u0002\u0017{}J!AP\f\u0003#%+f\u000e\\5ti\u0016$\u0007K]8qKJ$\u0018\u0010\u0005\u0002A\u00032\u0001A!\u0002\"(\u0005\u0004\u0019%!\u0001+\u0012\u0005\u0011;\u0005CA\u0007F\u0013\t1eBA\u0004O_RD\u0017N\\4\u0011\u00055A\u0015BA%\u000f\u0005\r\te.\u001f\u0005\u0006\u0017\u0002!\t\u0001T\u0001\u000fo&$\b\u000e\u0015:pa\u0016\u0014H/[3t+\tiE\f\u0006\u0002\u0016\u001d\")AF\u0013a\u0001\u001fB\u0019aF\u000e)\u0011\t5Q\u0014k\u0017\t\u0004%f[V\"A*\u000b\u0005Q+\u0016A\u00039s_B,'\u000f^5fg*\u0011akV\u0001\u0006E2|7m\u001b\u0006\u00031\"\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005i\u001b&!C%Qe>\u0004XM\u001d;z!\t\u0001E\fB\u0003C\u0015\n\u0007Q,\u0005\u0002E=B\u0019q\fZ.\u000e\u0003\u0001T!!\u00192\u0002\t1\fgn\u001a\u0006\u0002G\u0006!!.\u0019<b\u0013\t)\u0007M\u0001\u0006D_6\u0004\u0018M]1cY\u0016Dqa\u001a\u0001\u0002\u0002\u0013\u0005\u0003.\u0001\u0005iCND7i\u001c3f)\u0005I\u0007CA\u0007k\u0013\tYgBA\u0002J]RDq!\u001c\u0001\u0002\u0002\u0013\u0005c.\u0001\u0004fcV\fGn\u001d\u000b\u0003_J\u0004\"!\u00049\n\u0005Et!a\u0002\"p_2,\u0017M\u001c\u0005\bg2\f\t\u00111\u0001H\u0003\rAH%M\u0004\bk\n\t\t\u0011#\u0001w\u0003Y\u0011\u0016n\u00195FqR,g\u000eZ3e\u00052|7m[*uCR,\u0007CA\u0013x\r\u001d\t!!!A\t\u0002a\u001c\"a^=\u0011\u00055Q\u0018BA>\u000f\u0005\u0019\te.\u001f*fM\")!e\u001eC\u0001{R\ta\u000f\u0003\u0004\u0000o\u0012\u0015\u0011\u0011A\u0001\u001bo&$\b\u000e\u0015:pa\u0016\u0014H/[3t\u000bb$S\r\u001f;f]NLwN\\\u000b\u0005\u0003\u0007\t\t\u0002\u0006\u0003\u0002\u0006\u0005MAcA\u000b\u0002\b!1AF a\u0001\u0003\u0013\u0001BA\f\u001c\u0002\fA1QBOA\u0007\u0003\u001f\u0001BAF\u001f\u0002\u0010A\u0019\u0001)!\u0005\u0005\u000b\ts(\u0019A\"\t\r\u0005Ua\u00101\u0001%\u0003\u0015!C\u000f[5t\u0011\u001d\tIb\u001eC\u0003\u00037\t\u0001d^5uQB\u0013x\u000e]3si&,7\u000fJ3yi\u0016t7/[8o+\u0011\ti\"a\u000b\u0015\t\u0005}\u0011\u0011\u0007\u000b\u0004+\u0005\u0005\u0002b\u0002\u0017\u0002\u0018\u0001\u0007\u00111\u0005\t\u0005]Y\n)\u0003\u0005\u0004\u000eu\u0005\u001d\u0012\u0011\u0006\t\u0005%f\u000bI\u0003E\u0002A\u0003W!qAQA\f\u0005\u0004\ti#E\u0002E\u0003_\u0001Ba\u00183\u0002*!9\u0011QCA\f\u0001\u0004!\u0003\"CA\u001bo\u0006\u0005IQAA\u001c\u0003IA\u0017m\u001d5D_\u0012,G%\u001a=uK:\u001c\u0018n\u001c8\u0015\u0007!\fI\u0004C\u0004\u0002\u0016\u0005M\u0002\u0019\u0001\u0013\t\u0013\u0005ur/!A\u0005\u0006\u0005}\u0012\u0001E3rk\u0006d7\u000fJ3yi\u0016t7/[8o)\u0011\t\t%!\u0012\u0015\u0007=\f\u0019\u0005\u0003\u0005t\u0003w\t\t\u00111\u0001H\u0011\u001d\t)\"a\u000fA\u0002\u0011\u0002")
public final class RichExtendedBlockState
{
    private final IExtendedBlockState v;
    
    public static boolean equals$extension(final IExtendedBlockState $this, final Object x$1) {
        return RichExtendedBlockState$.MODULE$.equals$extension($this, x$1);
    }
    
    public static int hashCode$extension(final IExtendedBlockState $this) {
        return RichExtendedBlockState$.MODULE$.hashCode$extension($this);
    }
    
    public static <T extends Comparable<T>> IExtendedBlockState withProperties$extension(final IExtendedBlockState $this, final Traversable<Tuple2<IProperty<T>, T>> vals) {
        return RichExtendedBlockState$.MODULE$.withProperties$extension($this, (scala.collection.Traversable<scala.Tuple2<net.minecraft.block.properties.IProperty<Comparable>, Comparable>>)vals);
    }
    
    public static <T> IExtendedBlockState withPropertiesEx$extension(final IExtendedBlockState $this, final Traversable<Tuple2<IUnlistedProperty<T>, T>> vals) {
        return RichExtendedBlockState$.MODULE$.withPropertiesEx$extension($this, (scala.collection.Traversable<scala.Tuple2<net.minecraftforge.common.property.IUnlistedProperty<Object>, Object>>)vals);
    }
    
    public IExtendedBlockState v() {
        return this.v;
    }
    
    public <T> IExtendedBlockState withPropertiesEx(final Traversable<Tuple2<IUnlistedProperty<T>, T>> vals) {
        return RichExtendedBlockState$.MODULE$.withPropertiesEx$extension(this.v(), (scala.collection.Traversable<scala.Tuple2<net.minecraftforge.common.property.IUnlistedProperty<Object>, Object>>)vals);
    }
    
    public <T extends Comparable<T>> IExtendedBlockState withProperties(final Traversable<Tuple2<IProperty<T>, T>> vals) {
        return RichExtendedBlockState$.MODULE$.withProperties$extension(this.v(), (scala.collection.Traversable<scala.Tuple2<net.minecraft.block.properties.IProperty<Comparable>, Comparable>>)vals);
    }
    
    @Override
    public int hashCode() {
        return RichExtendedBlockState$.MODULE$.hashCode$extension(this.v());
    }
    
    @Override
    public boolean equals(final Object x$1) {
        return RichExtendedBlockState$.MODULE$.equals$extension(this.v(), x$1);
    }
    
    public RichExtendedBlockState(final IExtendedBlockState v) {
        this.v = v;
    }
}
