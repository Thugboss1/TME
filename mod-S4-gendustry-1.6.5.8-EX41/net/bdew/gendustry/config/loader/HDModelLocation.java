// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import net.minecraft.util.ResourceLocation;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005%b\u0001B\u0001\u0003\u00016\u0011q\u0002\u0013#N_\u0012,G\u000eT8dCRLwN\u001c\u0006\u0003\u0007\u0011\ta\u0001\\8bI\u0016\u0014(BA\u0003\u0007\u0003\u0019\u0019wN\u001c4jO*\u0011q\u0001C\u0001\nO\u0016tG-^:uefT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M)\u0001A\u0004\u000b\u00197A\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001a\u0004\"!\u0006\f\u000e\u0003\tI!a\u0006\u0002\u0003!!Kg/\u001a#fMN#\u0018\r^3nK:$\bCA\b\u001a\u0013\tQ\u0002CA\u0004Qe>$Wo\u0019;\u0011\u0005=a\u0012BA\u000f\u0011\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!y\u0002A!f\u0001\n\u0003\u0001\u0013a\u00017pGV\t\u0011\u0005\u0005\u0002#O5\t1E\u0003\u0002%K\u0005!Q\u000f^5m\u0015\t1#\"A\u0005nS:,7M]1gi&\u0011\u0001f\t\u0002\u0011%\u0016\u001cx.\u001e:dK2{7-\u0019;j_:D\u0001B\u000b\u0001\u0003\u0012\u0003\u0006I!I\u0001\u0005Y>\u001c\u0007\u0005C\u0003-\u0001\u0011\u0005Q&\u0001\u0004=S:LGO\u0010\u000b\u0003]=\u0002\"!\u0006\u0001\t\u000b}Y\u0003\u0019A\u0011\t\u000fE\u0002\u0011\u0011!C\u0001e\u0005!1m\u001c9z)\tq3\u0007C\u0004 aA\u0005\t\u0019A\u0011\t\u000fU\u0002\u0011\u0013!C\u0001m\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#A\u001c+\u0005\u0005B4&A\u001d\u0011\u0005izT\"A\u001e\u000b\u0005qj\u0014!C;oG\",7m[3e\u0015\tq\u0004#\u0001\u0006b]:|G/\u0019;j_:L!\u0001Q\u001e\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004C\u0001\u0005\u0005I\u0011I\"\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005!\u0005CA#K\u001b\u00051%BA$I\u0003\u0011a\u0017M\\4\u000b\u0003%\u000bAA[1wC&\u00111J\u0012\u0002\u0007'R\u0014\u0018N\\4\t\u000f5\u0003\u0011\u0011!C\u0001\u001d\u0006a\u0001O]8ek\u000e$\u0018I]5usV\tq\n\u0005\u0002\u0010!&\u0011\u0011\u000b\u0005\u0002\u0004\u0013:$\bbB*\u0001\u0003\u0003%\t\u0001V\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\t)\u0006\f\u0005\u0002\u0010-&\u0011q\u000b\u0005\u0002\u0004\u0003:L\bbB-S\u0003\u0003\u0005\raT\u0001\u0004q\u0012\n\u0004bB.\u0001\u0003\u0003%\t\u0005X\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\tQ\fE\u0002_CVk\u0011a\u0018\u0006\u0003AB\t!bY8mY\u0016\u001cG/[8o\u0013\t\u0011wL\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001d!\u0007!!A\u0005\u0002\u0015\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003M&\u0004\"aD4\n\u0005!\u0004\"a\u0002\"p_2,\u0017M\u001c\u0005\b3\u000e\f\t\u00111\u0001V\u0011\u001dY\u0007!!A\u0005B1\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002\u001f\"9a\u000eAA\u0001\n\u0003z\u0017\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003\u0011Cq!\u001d\u0001\u0002\u0002\u0013\u0005#/\u0001\u0004fcV\fGn\u001d\u000b\u0003MNDq!\u00179\u0002\u0002\u0003\u0007QkB\u0004v\u0005\u0005\u0005\t\u0012\u0001<\u0002\u001f!#Uj\u001c3fY2{7-\u0019;j_:\u0004\"!F<\u0007\u000f\u0005\u0011\u0011\u0011!E\u0001qN\u0019q/_\u000e\u0011\til\u0018EL\u0007\u0002w*\u0011A\u0010E\u0001\beVtG/[7f\u0013\tq8PA\tBEN$(/Y2u\rVt7\r^5p]FBa\u0001L<\u0005\u0002\u0005\u0005A#\u0001<\t\u000f9<\u0018\u0011!C#_\"I\u0011qA<\u0002\u0002\u0013\u0005\u0015\u0011B\u0001\u0006CB\u0004H.\u001f\u000b\u0004]\u0005-\u0001BB\u0010\u0002\u0006\u0001\u0007\u0011\u0005C\u0005\u0002\u0010]\f\t\u0011\"!\u0002\u0012\u00059QO\\1qa2LH\u0003BA\n\u00033\u0001BaDA\u000bC%\u0019\u0011q\u0003\t\u0003\r=\u0003H/[8o\u0011%\tY\"!\u0004\u0002\u0002\u0003\u0007a&A\u0002yIAB\u0011\"a\bx\u0003\u0003%I!!\t\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003G\u00012!RA\u0013\u0013\r\t9C\u0012\u0002\u0007\u001f\nTWm\u0019;")
public class HDModelLocation implements HiveDefStatement, Product, Serializable
{
    private final ResourceLocation loc;
    
    public static Option<ResourceLocation> unapply(final HDModelLocation x$0) {
        return HDModelLocation$.MODULE$.unapply(x$0);
    }
    
    public static HDModelLocation apply(final ResourceLocation loc) {
        return HDModelLocation$.MODULE$.apply(loc);
    }
    
    public static <A> Function1<ResourceLocation, A> andThen(final Function1<HDModelLocation, A> function1) {
        return (Function1<ResourceLocation, A>)HDModelLocation$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDModelLocation> compose(final Function1<A, ResourceLocation> function1) {
        return (Function1<A, HDModelLocation>)HDModelLocation$.MODULE$.compose((Function1)function1);
    }
    
    public ResourceLocation loc() {
        return this.loc;
    }
    
    public HDModelLocation copy(final ResourceLocation loc) {
        return new HDModelLocation(loc);
    }
    
    public ResourceLocation copy$default$1() {
        return this.loc();
    }
    
    public String productPrefix() {
        return "HDModelLocation";
    }
    
    public int productArity() {
        return 1;
    }
    
    public Object productElement(final int x$1) {
        switch (x$1) {
            default: {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            }
            case 0: {
                return this.loc();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDModelLocation;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof HDModelLocation) {
                final HDModelLocation hdModelLocation = (HDModelLocation)x$1;
                final ResourceLocation loc = this.loc();
                final ResourceLocation loc2 = hdModelLocation.loc();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (loc == null) {
                            if (loc2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!loc.equals(loc2)) {
                            break Label_0076;
                        }
                        if (hdModelLocation.canEqual(this)) {
                            b = true;
                            break Label_0077;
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
    
    public HDModelLocation(final ResourceLocation loc) {
        this.loc = loc;
        Product$class.$init$((Product)this);
    }
}
