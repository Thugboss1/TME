// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import scala.Option;
import net.minecraft.item.ItemStack;
import scala.Function1;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import net.minecraftforge.common.capabilities.Capability;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005Us!B\u0001\u0003\u0011\u0003Y\u0011aC\"ba\u0006#\u0017\r\u001d;feNT!a\u0001\u0003\u0002\u0019\r\f\u0007/\u00192jY&$\u0018.Z:\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001!\taQ\"D\u0001\u0003\r\u0015q!\u0001#\u0001\u0010\u0005-\u0019\u0015\r]!eCB$XM]:\u0014\u00055\u0001\u0002CA\t\u0015\u001b\u0005\u0011\"\"A\n\u0002\u000bM\u001c\u0017\r\\1\n\u0005U\u0011\"AB!osJ+g\rC\u0003\u0018\u001b\u0011\u0005\u0001$\u0001\u0004=S:LGO\u0010\u000b\u0002\u0017\u0019!!$\u0004\u0001\u001c\u0005!\tE-\u00199uKJ\u001cXC\u0001\u000f$'\tI\u0002\u0003C\u0003\u00183\u0011\u0005a\u0004F\u0001 !\r\u0001\u0013$I\u0007\u0002\u001bA\u0011!e\t\u0007\u0001\t\u0015!\u0013D1\u0001&\u0005\u0005!\u0016C\u0001\u0014*!\t\tr%\u0003\u0002)%\t9aj\u001c;iS:<\u0007CA\t+\u0013\tY#CA\u0002B]fDq!L\rA\u0002\u0013\u0005a&\u0001\u0005bI\u0006\u0004H/\u001a:t+\u0005y\u0003c\u0001\u00196o5\t\u0011G\u0003\u00023g\u0005I\u0011.\\7vi\u0006\u0014G.\u001a\u0006\u0003iI\t!bY8mY\u0016\u001cG/[8o\u0013\t1\u0014G\u0001\u0003MSN$\bc\u0001\u00079C%\u0011\u0011H\u0001\u0002\u000b\u0007\u0006\u0004\u0018\tZ1qi\u0016\u0014\bbB\u001e\u001a\u0001\u0004%\t\u0001P\u0001\rC\u0012\f\u0007\u000f^3sg~#S-\u001d\u000b\u0003{\u0001\u0003\"!\u0005 \n\u0005}\u0012\"\u0001B+oSRDq!\u0011\u001e\u0002\u0002\u0003\u0007q&A\u0002yIEBaaQ\r!B\u0013y\u0013!C1eCB$XM]:!\u0011\u0015)\u0015\u0004\"\u0001G\u0003\r\tG\r\u001a\u000b\u0003{\u001dCQ\u0001\u0013#A\u0002]\nq!\u00193baR,'\u000fC\u0003K3\u0011\u00051*A\u0004dC:<&/\u00199\u0015\u00071{\u0015\f\u0005\u0002\u0012\u001b&\u0011aJ\u0005\u0002\b\u0005>|G.Z1o\u0011\u0015\u0001\u0016\n1\u0001R\u0003\u0011!\u0018\u000e\\3\u0011\u0005I;V\"A*\u000b\u0005Q+\u0016A\u0003;jY\u0016,g\u000e^5us*\u0011a\u000bC\u0001\n[&tWm\u0019:bMRL!\u0001W*\u0003\u0015QKG.Z#oi&$\u0018\u0010C\u0003[\u0013\u0002\u00071,\u0001\u0003tS\u0012,\u0007C\u0001/`\u001b\u0005i&B\u00010V\u0003\u0011)H/\u001b7\n\u0005\u0001l&AC#ok64\u0015mY5oO\")!*\u0007C\u0001ER\u0011Aj\u0019\u0005\u0006I\u0006\u0004\r!Z\u0001\u0006gR\f7m\u001b\t\u0003M&l\u0011a\u001a\u0006\u0003QV\u000bA!\u001b;f[&\u0011!n\u001a\u0002\n\u0013R,Wn\u0015;bG.DQ\u0001\\\r\u0005\u00025\fAa\u001e:baR\u0019a.\u001d:\u0011\u0007Ey\u0017%\u0003\u0002q%\t1q\n\u001d;j_:DQ\u0001U6A\u0002ECQAW6A\u0002mCQ\u0001\\\r\u0005\u0002Q$\"A\\;\t\u000b\u0011\u001c\b\u0019A3\t\u000f]l\u0001\u0019!C\u0001q\u0006A!/Z4jgR\u0014\u00180F\u0001z!\u0015\u0001$\u0010`A\f\u0013\tY\u0018GA\u0002NCB\u00044!`A\b!\u0015q\u0018\u0011BA\u0007\u001b\u0005y(bA\u0002\u0002\u0002)!\u00111AA\u0003\u0003\u0019\u0019w.\\7p]*\u0019\u0011q\u0001\u0005\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&\u0019\u00111B@\u0003\u0015\r\u000b\u0007/\u00192jY&$\u0018\u0010E\u0002#\u0003\u001f!1\"!\u0005\u0002\u0014\u0005\u0005\t\u0011!B\u0001K\t\u0019q\fJ\u0019\t\u000f\u0005UQ\u0002)Q\u0005s\u0006I!/Z4jgR\u0014\u0018\u0010\t\u0019\u0005\u00033\ti\u0002\u0005\u0003!3\u0005m\u0001c\u0001\u0012\u0002\u001e\u0011Y\u0011qDA\n\u0003\u0003\u0005\tQ!\u0001&\u0005\ryFE\r\u0005\n\u0003Gi\u0001\u0019!C\u0001\u0003K\tAB]3hSN$(/_0%KF$2!PA\u0014\u0011!\t\u0015\u0011EA\u0001\u0002\u0004I\bBB#\u000e\t\u0003\tY#\u0006\u0003\u0002.\u0005]B#B\u001f\u00020\u0005e\u0002\u0002CA\u0019\u0003S\u0001\r!a\r\u0002\u0007\r\f\u0007\u000fE\u0003\u007f\u0003\u0013\t)\u0004E\u0002#\u0003o!a\u0001JA\u0015\u0005\u0004)\u0003b\u0002%\u0002*\u0001\u0007\u00111\b\t\u0005\u0019a\n)\u0004C\u0004\u0002@5!\t!!\u0011\u0002\u0007\u001d,G/\u0006\u0003\u0002D\u0005%C\u0003BA#\u0003\u0017\u0002B\u0001I\r\u0002HA\u0019!%!\u0013\u0005\r\u0011\niD1\u0001&\u0011!\t\t$!\u0010A\u0002\u00055\u0003#\u0002@\u0002\n\u0005\u001d\u0003bBA)\u001b\u0011\u0005\u00111K\u0001\u0005S:LG\u000fF\u0001>\u0001")
public final class CapAdapters
{
    public static void init() {
        CapAdapters$.MODULE$.init();
    }
    
    public static <T> Adapters<T> get(final Capability<T> cap) {
        return CapAdapters$.MODULE$.get(cap);
    }
    
    public static <T> void add(final Capability<T> cap, final CapAdapter<T> adapter) {
        CapAdapters$.MODULE$.add(cap, adapter);
    }
    
    public static void registry_$eq(final Map<Capability<?>, Adapters<?>> x$1) {
        CapAdapters$.MODULE$.registry_$eq(x$1);
    }
    
    public static Map<Capability<?>, Adapters<?>> registry() {
        return CapAdapters$.MODULE$.registry();
    }
    
    public static class Adapters<T>
    {
        private List<CapAdapter<T>> adapters;
        
        public List<CapAdapter<T>> adapters() {
            return this.adapters;
        }
        
        public void adapters_$eq(final List<CapAdapter<T>> x$1) {
            this.adapters = x$1;
        }
        
        public void add(final CapAdapter<T> adapter) {
            this.adapters_$eq((List<CapAdapter<T>>)this.adapters().$colon$plus((Object)adapter, List$.MODULE$.canBuildFrom()));
        }
        
        public boolean canWrap(final TileEntity tile, final EnumFacing side) {
            return this.adapters().exists((Function1)new CapAdapters$Adapters$$anonfun$canWrap.CapAdapters$Adapters$$anonfun$canWrap$1(this, tile, side));
        }
        
        public boolean canWrap(final ItemStack stack) {
            return this.adapters().exists((Function1)new CapAdapters$Adapters$$anonfun$canWrap.CapAdapters$Adapters$$anonfun$canWrap$2(this, stack));
        }
        
        public Option<T> wrap(final TileEntity tile, final EnumFacing side) {
            return (Option<T>)this.adapters().find((Function1)new CapAdapters$Adapters$$anonfun$wrap.CapAdapters$Adapters$$anonfun$wrap$1(this, tile, side)).flatMap((Function1)new CapAdapters$Adapters$$anonfun$wrap.CapAdapters$Adapters$$anonfun$wrap$2(this, tile, side));
        }
        
        public Option<T> wrap(final ItemStack stack) {
            return (Option<T>)this.adapters().find((Function1)new CapAdapters$Adapters$$anonfun$wrap.CapAdapters$Adapters$$anonfun$wrap$3(this, stack)).flatMap((Function1)new CapAdapters$Adapters$$anonfun$wrap.CapAdapters$Adapters$$anonfun$wrap$4(this, stack));
        }
        
        public Adapters() {
            this.adapters = (List<CapAdapter<T>>)List$.MODULE$.empty();
        }
    }
}
