// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005mb\u0001B\u0001\u0003\u00016\u0011\u0011B\u00127vS\u0012\u001c\u0006/Z2\u000b\u0005\r!\u0011A\u00027pC\u0012,'O\u0003\u0002\u0006\r\u000511m\u001c8gS\u001eT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\b\u0015/A\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001a\u0004\"aD\u000b\n\u0005Y\u0001\"a\u0002)s_\u0012,8\r\u001e\t\u0003\u001faI!!\u0007\t\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011m\u0001!Q3A\u0005\u0002q\t!!\u001b3\u0016\u0003u\u0001\"AH\u0011\u000f\u0005=y\u0012B\u0001\u0011\u0011\u0003\u0019\u0001&/\u001a3fM&\u0011!e\t\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005\u0001\u0002\u0002\u0002C\u0013\u0001\u0005#\u0005\u000b\u0011B\u000f\u0002\u0007%$\u0007\u0005\u0003\u0005(\u0001\tU\r\u0011\"\u0001)\u0003\u0019\tWn\\;oiV\t\u0011\u0006\u0005\u0002\u0010U%\u00111\u0006\u0005\u0002\u0004\u0013:$\b\u0002C\u0017\u0001\u0005#\u0005\u000b\u0011B\u0015\u0002\u000f\u0005lw.\u001e8uA!)q\u0006\u0001C\u0001a\u00051A(\u001b8jiz\"2!M\u001a5!\t\u0011\u0004!D\u0001\u0003\u0011\u0015Yb\u00061\u0001\u001e\u0011\u00159c\u00061\u0001*\u0011\u001d1\u0004!!A\u0005\u0002]\nAaY8qsR\u0019\u0011\u0007O\u001d\t\u000fm)\u0004\u0013!a\u0001;!9q%\u000eI\u0001\u0002\u0004I\u0003bB\u001e\u0001#\u0003%\t\u0001P\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005i$FA\u000f?W\u0005y\u0004C\u0001!F\u001b\u0005\t%B\u0001\"D\u0003%)hn\u00195fG.,GM\u0003\u0002E!\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005\u0019\u000b%!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9\u0001\nAI\u0001\n\u0003I\u0015AD2paf$C-\u001a4bk2$HEM\u000b\u0002\u0015*\u0012\u0011F\u0010\u0005\b\u0019\u0002\t\t\u0011\"\u0011N\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\ta\n\u0005\u0002P)6\t\u0001K\u0003\u0002R%\u0006!A.\u00198h\u0015\u0005\u0019\u0016\u0001\u00026bm\u0006L!A\t)\t\u000fY\u0003\u0011\u0011!C\u0001Q\u0005a\u0001O]8ek\u000e$\u0018I]5us\"9\u0001\fAA\u0001\n\u0003I\u0016A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u00035v\u0003\"aD.\n\u0005q\u0003\"aA!os\"9alVA\u0001\u0002\u0004I\u0013a\u0001=%c!9\u0001\rAA\u0001\n\u0003\n\u0017a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003\t\u00042a\u00194[\u001b\u0005!'BA3\u0011\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003O\u0012\u0014\u0001\"\u0013;fe\u0006$xN\u001d\u0005\bS\u0002\t\t\u0011\"\u0001k\u0003!\u0019\u0017M\\#rk\u0006dGCA6o!\tyA.\u0003\u0002n!\t9!i\\8mK\u0006t\u0007b\u00020i\u0003\u0003\u0005\rA\u0017\u0005\ba\u0002\t\t\u0011\"\u0011r\u0003!A\u0017m\u001d5D_\u0012,G#A\u0015\t\u000fM\u0004\u0011\u0011!C!i\u0006AAo\\*ue&tw\rF\u0001O\u0011\u001d1\b!!A\u0005B]\fa!Z9vC2\u001cHCA6y\u0011\u001dqV/!AA\u0002i;qA\u001f\u0002\u0002\u0002#\u000510A\u0005GYVLGm\u00159fGB\u0011!\u0007 \u0004\b\u0003\t\t\t\u0011#\u0001~'\rahp\u0006\t\u0007\u007f\u0006\u0015Q$K\u0019\u000e\u0005\u0005\u0005!bAA\u0002!\u00059!/\u001e8uS6,\u0017\u0002BA\u0004\u0003\u0003\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c83\u0011\u0019yC\u0010\"\u0001\u0002\fQ\t1\u0010C\u0004ty\u0006\u0005IQ\t;\t\u0013\u0005EA0!A\u0005\u0002\u0006M\u0011!B1qa2LH#B\u0019\u0002\u0016\u0005]\u0001BB\u000e\u0002\u0010\u0001\u0007Q\u0004\u0003\u0004(\u0003\u001f\u0001\r!\u000b\u0005\n\u00037a\u0018\u0011!CA\u0003;\tq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002 \u0005-\u0002#B\b\u0002\"\u0005\u0015\u0012bAA\u0012!\t1q\n\u001d;j_:\u0004RaDA\u0014;%J1!!\u000b\u0011\u0005\u0019!V\u000f\u001d7fe!I\u0011QFA\r\u0003\u0003\u0005\r!M\u0001\u0004q\u0012\u0002\u0004\"CA\u0019y\u0006\u0005I\u0011BA\u001a\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005U\u0002cA(\u00028%\u0019\u0011\u0011\b)\u0003\r=\u0013'.Z2u\u0001")
public class FluidSpec implements Product, Serializable
{
    private final String id;
    private final int amount;
    
    public static Option<Tuple2<String, Object>> unapply(final FluidSpec x$0) {
        return FluidSpec$.MODULE$.unapply(x$0);
    }
    
    public static FluidSpec apply(final String id, final int amount) {
        return FluidSpec$.MODULE$.apply(id, amount);
    }
    
    public static Function1<Tuple2<String, Object>, FluidSpec> tupled() {
        return (Function1<Tuple2<String, Object>, FluidSpec>)FluidSpec$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<Object, FluidSpec>> curried() {
        return (Function1<String, Function1<Object, FluidSpec>>)FluidSpec$.MODULE$.curried();
    }
    
    public String id() {
        return this.id;
    }
    
    public int amount() {
        return this.amount;
    }
    
    public FluidSpec copy(final String id, final int amount) {
        return new FluidSpec(id, amount);
    }
    
    public String copy$default$1() {
        return this.id();
    }
    
    public int copy$default$2() {
        return this.amount();
    }
    
    public String productPrefix() {
        return "FluidSpec";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> BoxesRunTime.boxToInteger(this.amount());
            case 0 -> this.id();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof FluidSpec;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.id())), this.amount()), 2);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof FluidSpec) {
                final FluidSpec fluidSpec = (FluidSpec)x$1;
                final String id = this.id();
                final String id2 = fluidSpec.id();
                boolean b = false;
                Label_0089: {
                    Label_0088: {
                        if (id == null) {
                            if (id2 != null) {
                                break Label_0088;
                            }
                        }
                        else if (!id.equals(id2)) {
                            break Label_0088;
                        }
                        if (this.amount() == fluidSpec.amount() && fluidSpec.canEqual(this)) {
                            b = true;
                            break Label_0089;
                        }
                    }
                    b = false;
                }
                if (b) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public FluidSpec(final String id, final int amount) {
        this.id = id;
        this.amount = amount;
        Product$class.$init$((Product)this);
    }
}
