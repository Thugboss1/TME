// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.network;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import java.io.Serializable;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005mb\u0001B\u0001\u0003\u00016\u0011\u0001#T:h\u001fV$\b/\u001e;DM\u001e\u001cFn\u001c;\u000b\u0005\r!\u0011a\u00028fi^|'o\u001b\u0006\u0003\u000b\u0019\t!\"\\;mi&\u0014Gn\\2l\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M!\u0001A\u0004\n\u0019!\ty\u0001#D\u0001\u0003\u0013\t\t\"A\u0001\u0007Ng\u001e|U\u000f\u001e9vi\u000e3w\r\u0005\u0002\u0014-5\tACC\u0001\u0016\u0003\u0015\u00198-\u00197b\u0013\t9BCA\u0004Qe>$Wo\u0019;\u0011\u0005MI\u0012B\u0001\u000e\u0015\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!a\u0002A!f\u0001\n\u0003i\u0012AB8viB,H/F\u0001\u001f!\t\u0019r$\u0003\u0002!)\t\u0019\u0011J\u001c;\t\u0011\t\u0002!\u0011#Q\u0001\ny\tqa\\;uaV$\b\u0005\u0003\u0005%\u0001\tU\r\u0011\"\u0001&\u0003\u0011\u0019Hn\u001c;\u0016\u0003\u0019\u0002\"a\n\u0016\u000f\u0005MA\u0013BA\u0015\u0015\u0003\u0019\u0001&/\u001a3fM&\u00111\u0006\f\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005%\"\u0002\u0002\u0003\u0018\u0001\u0005#\u0005\u000b\u0011\u0002\u0014\u0002\u000bMdw\u000e\u001e\u0011\t\u000bA\u0002A\u0011A\u0019\u0002\rqJg.\u001b;?)\r\u00114\u0007\u000e\t\u0003\u001f\u0001AQ\u0001H\u0018A\u0002yAQ\u0001J\u0018A\u0002\u0019BqA\u000e\u0001\u0002\u0002\u0013\u0005q'\u0001\u0003d_BLHc\u0001\u001a9s!9A$\u000eI\u0001\u0002\u0004q\u0002b\u0002\u00136!\u0003\u0005\rA\n\u0005\bw\u0001\t\n\u0011\"\u0001=\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012!\u0010\u0016\u0003=yZ\u0013a\u0010\t\u0003\u0001\u0016k\u0011!\u0011\u0006\u0003\u0005\u000e\u000b\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005\u0011#\u0012AC1o]>$\u0018\r^5p]&\u0011a)\u0011\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007b\u0002%\u0001#\u0003%\t!S\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00133+\u0005Q%F\u0001\u0014?\u0011\u001da\u0005!!A\u0005B5\u000bQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#\u0001(\u0011\u0005=#V\"\u0001)\u000b\u0005E\u0013\u0016\u0001\u00027b]\u001eT\u0011aU\u0001\u0005U\u00064\u0018-\u0003\u0002,!\"9a\u000bAA\u0001\n\u0003i\u0012\u0001\u00049s_\u0012,8\r^!sSRL\bb\u0002-\u0001\u0003\u0003%\t!W\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\tQV\f\u0005\u0002\u00147&\u0011A\f\u0006\u0002\u0004\u0003:L\bb\u00020X\u0003\u0003\u0005\rAH\u0001\u0004q\u0012\n\u0004b\u00021\u0001\u0003\u0003%\t%Y\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\t!\rE\u0002dMjk\u0011\u0001\u001a\u0006\u0003KR\t!bY8mY\u0016\u001cG/[8o\u0013\t9GM\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001dI\u0007!!A\u0005\u0002)\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003W:\u0004\"a\u00057\n\u00055$\"a\u0002\"p_2,\u0017M\u001c\u0005\b=\"\f\t\u00111\u0001[\u0011\u001d\u0001\b!!A\u0005BE\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002=!91\u000fAA\u0001\n\u0003\"\u0018\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u00039CqA\u001e\u0001\u0002\u0002\u0013\u0005s/\u0001\u0004fcV\fGn\u001d\u000b\u0003WbDqAX;\u0002\u0002\u0003\u0007!lB\u0004{\u0005\u0005\u0005\t\u0012A>\u0002!5\u001bxmT;uaV$8IZ4TY>$\bCA\b}\r\u001d\t!!!A\t\u0002u\u001c2\u0001 @\u0019!\u0019y\u0018Q\u0001\u0010'e5\u0011\u0011\u0011\u0001\u0006\u0004\u0003\u0007!\u0012a\u0002:v]RLW.Z\u0005\u0005\u0003\u000f\t\tAA\tBEN$(/Y2u\rVt7\r^5p]JBa\u0001\r?\u0005\u0002\u0005-A#A>\t\u000fMd\u0018\u0011!C#i\"I\u0011\u0011\u0003?\u0002\u0002\u0013\u0005\u00151C\u0001\u0006CB\u0004H.\u001f\u000b\u0006e\u0005U\u0011q\u0003\u0005\u00079\u0005=\u0001\u0019\u0001\u0010\t\r\u0011\ny\u00011\u0001'\u0011%\tY\u0002`A\u0001\n\u0003\u000bi\"A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005}\u00111\u0006\t\u0006'\u0005\u0005\u0012QE\u0005\u0004\u0003G!\"AB(qi&|g\u000eE\u0003\u0014\u0003Oqb%C\u0002\u0002*Q\u0011a\u0001V;qY\u0016\u0014\u0004\"CA\u0017\u00033\t\t\u00111\u00013\u0003\rAH\u0005\r\u0005\n\u0003ca\u0018\u0011!C\u0005\u0003g\t1B]3bIJ+7o\u001c7wKR\u0011\u0011Q\u0007\t\u0004\u001f\u0006]\u0012bAA\u001d!\n1qJ\u00196fGR\u0004")
public class MsgOutputCfgSlot extends MsgOutputCfg implements Product
{
    private final int output;
    private final String slot;
    
    public static Option<Tuple2<Object, String>> unapply(final MsgOutputCfgSlot x$0) {
        return MsgOutputCfgSlot$.MODULE$.unapply(x$0);
    }
    
    public static MsgOutputCfgSlot apply(final int output, final String slot) {
        return MsgOutputCfgSlot$.MODULE$.apply(output, slot);
    }
    
    public static Function1<Tuple2<Object, String>, MsgOutputCfgSlot> tupled() {
        return (Function1<Tuple2<Object, String>, MsgOutputCfgSlot>)MsgOutputCfgSlot$.MODULE$.tupled();
    }
    
    public static Function1<Object, Function1<String, MsgOutputCfgSlot>> curried() {
        return (Function1<Object, Function1<String, MsgOutputCfgSlot>>)MsgOutputCfgSlot$.MODULE$.curried();
    }
    
    @Override
    public int output() {
        return this.output;
    }
    
    public String slot() {
        return this.slot;
    }
    
    public MsgOutputCfgSlot copy(final int output, final String slot) {
        return new MsgOutputCfgSlot(output, slot);
    }
    
    public int copy$default$1() {
        return this.output();
    }
    
    public String copy$default$2() {
        return this.slot();
    }
    
    public String productPrefix() {
        return "MsgOutputCfgSlot";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.slot();
            case 0 -> BoxesRunTime.boxToInteger(this.output());
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof MsgOutputCfgSlot;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, this.output()), Statics.anyHash((Object)this.slot())), 2);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof MsgOutputCfgSlot) {
                final MsgOutputCfgSlot msgOutputCfgSlot = (MsgOutputCfgSlot)x$1;
                boolean b = false;
                Label_0089: {
                    Label_0088: {
                        if (this.output() == msgOutputCfgSlot.output()) {
                            final String slot = this.slot();
                            final String slot2 = msgOutputCfgSlot.slot();
                            if (slot == null) {
                                if (slot2 != null) {
                                    break Label_0088;
                                }
                            }
                            else if (!slot.equals(slot2)) {
                                break Label_0088;
                            }
                            if (msgOutputCfgSlot.canEqual(this)) {
                                b = true;
                                break Label_0089;
                            }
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
    
    public MsgOutputCfgSlot(final int output, final String slot) {
        this.output = output;
        this.slot = slot;
        Product$class.$init$((Product)this);
    }
}
