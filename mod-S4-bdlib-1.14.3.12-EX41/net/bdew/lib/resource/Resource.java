// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import scala.Tuple2;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005uc\u0001B\u0001\u0003\u0001.\u0011\u0001BU3t_V\u00148-\u001a\u0006\u0003\u0007\u0011\t\u0001B]3t_V\u00148-\u001a\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\t\u0001a!#\u0006\t\u0003\u001bAi\u0011A\u0004\u0006\u0002\u001f\u0005)1oY1mC&\u0011\u0011C\u0004\u0002\u0007\u0003:L(+\u001a4\u0011\u00055\u0019\u0012B\u0001\u000b\u000f\u0005\u001d\u0001&o\u001c3vGR\u0004\"!\u0004\f\n\u0005]q!\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002C\r\u0001\u0005+\u0007I\u0011\u0001\u000e\u0002\t-Lg\u000eZ\u000b\u00027A\u0011A$H\u0007\u0002\u0005%\u0011aD\u0001\u0002\r%\u0016\u001cx.\u001e:dK.Kg\u000e\u001a\u0005\tA\u0001\u0011\t\u0012)A\u00057\u0005)1.\u001b8eA!A!\u0005\u0001BK\u0002\u0013\u00051%\u0001\u0004b[>,h\u000e^\u000b\u0002IA\u0011Q\"J\u0005\u0003M9\u0011a\u0001R8vE2,\u0007\u0002\u0003\u0015\u0001\u0005#\u0005\u000b\u0011\u0002\u0013\u0002\u000f\u0005lw.\u001e8uA!)!\u0006\u0001C\u0001W\u00051A(\u001b8jiz\"2\u0001L\u0017/!\ta\u0002\u0001C\u0003\u001aS\u0001\u00071\u0004C\u0003#S\u0001\u0007A\u0005C\u00041\u0001\u0005\u0005I\u0011A\u0019\u0002\t\r|\u0007/\u001f\u000b\u0004YI\u001a\u0004bB\r0!\u0003\u0005\ra\u0007\u0005\bE=\u0002\n\u00111\u0001%\u0011\u001d)\u0004!%A\u0005\u0002Y\nabY8qs\u0012\"WMZ1vYR$\u0013'F\u00018U\tY\u0002hK\u0001:!\tQt(D\u0001<\u0015\taT(A\u0005v]\u000eDWmY6fI*\u0011aHD\u0001\u000bC:tw\u000e^1uS>t\u0017B\u0001!<\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b\u0005\u0002\t\n\u0011\"\u0001D\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uII*\u0012\u0001\u0012\u0016\u0003IaBqA\u0012\u0001\u0002\u0002\u0013\u0005s)A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002\u0011B\u0011\u0011JT\u0007\u0002\u0015*\u00111\nT\u0001\u0005Y\u0006twMC\u0001N\u0003\u0011Q\u0017M^1\n\u0005=S%AB*ue&tw\rC\u0004R\u0001\u0005\u0005I\u0011\u0001*\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003M\u0003\"!\u0004+\n\u0005Us!aA%oi\"9q\u000bAA\u0001\n\u0003A\u0016A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u00033r\u0003\"!\u0004.\n\u0005ms!aA!os\"9QLVA\u0001\u0002\u0004\u0019\u0016a\u0001=%c!9q\fAA\u0001\n\u0003\u0002\u0017a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003\u0005\u00042AY3Z\u001b\u0005\u0019'B\u00013\u000f\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003M\u000e\u0014\u0001\"\u0013;fe\u0006$xN\u001d\u0005\bQ\u0002\t\t\u0011\"\u0001j\u0003!\u0019\u0017M\\#rk\u0006dGC\u00016n!\ti1.\u0003\u0002m\u001d\t9!i\\8mK\u0006t\u0007bB/h\u0003\u0003\u0005\r!\u0017\u0005\b_\u0002\t\t\u0011\"\u0011q\u0003!A\u0017m\u001d5D_\u0012,G#A*\t\u000fI\u0004\u0011\u0011!C!g\u0006AAo\\*ue&tw\rF\u0001I\u0011\u001d)\b!!A\u0005BY\fa!Z9vC2\u001cHC\u00016x\u0011\u001diF/!AA\u0002e;Q!\u001f\u0002\t\u0002i\f\u0001BU3t_V\u00148-\u001a\t\u00039m4Q!\u0001\u0002\t\u0002q\u001c2a\u001f\u0007\u0016\u0011\u0015Q3\u0010\"\u0001\u007f)\u0005Q\bbBA\u0001w\u0012\u0005\u00111A\u0001\u0005MJ|W\u000eF\u0002-\u0003\u000bAq!a\u0002\u0000\u0001\u0004\tI!\u0001\u0002ggB!\u00111BA\u000b\u001b\t\tiA\u0003\u0003\u0002\u0010\u0005E\u0011A\u00024mk&$7OC\u0002\u0002\u0014!\ta\"\\5oK\u000e\u0014\u0018M\u001a;g_J<W-\u0003\u0003\u0002\u0018\u00055!A\u0003$mk&$7\u000b^1dW\"9\u0011\u0011A>\u0005\u0002\u0005mAc\u0001\u0017\u0002\u001e!A\u0011qDA\r\u0001\u0004\t\t#\u0001\u0002jgB!\u00111EA\u0017\u001b\t\t)C\u0003\u0003\u0002(\u0005%\u0012\u0001B5uK6T1!a\u000b\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0003\u00020\u0005\u0015\"!C%uK6\u001cF/Y2l\u0011%\t\u0019d_A\u0001\n\u0003\u000b)$A\u0003baBd\u0017\u0010F\u0003-\u0003o\tI\u0004\u0003\u0004\u001a\u0003c\u0001\ra\u0007\u0005\u0007E\u0005E\u0002\u0019\u0001\u0013\t\u0013\u0005u20!A\u0005\u0002\u0006}\u0012aB;oCB\u0004H.\u001f\u000b\u0005\u0003\u0003\ni\u0005E\u0003\u000e\u0003\u0007\n9%C\u0002\u0002F9\u0011aa\u00149uS>t\u0007#B\u0007\u0002Jm!\u0013bAA&\u001d\t1A+\u001e9mKJB\u0011\"a\u0014\u0002<\u0005\u0005\t\u0019\u0001\u0017\u0002\u0007a$\u0003\u0007C\u0005\u0002Tm\f\t\u0011\"\u0003\u0002V\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t9\u0006E\u0002J\u00033J1!a\u0017K\u0005\u0019y%M[3di\u0002")
public class Resource implements Product, Serializable
{
    private final ResourceKind kind;
    private final double amount;
    
    public static Option<Tuple2<ResourceKind, Object>> unapply(final Resource x$0) {
        return Resource$.MODULE$.unapply(x$0);
    }
    
    public static Resource apply(final ResourceKind kind, final double amount) {
        return Resource$.MODULE$.apply(kind, amount);
    }
    
    public static Resource from(final ItemStack is) {
        return Resource$.MODULE$.from(is);
    }
    
    public static Resource from(final FluidStack fs) {
        return Resource$.MODULE$.from(fs);
    }
    
    public ResourceKind kind() {
        return this.kind;
    }
    
    public double amount() {
        return this.amount;
    }
    
    public Resource copy(final ResourceKind kind, final double amount) {
        return new Resource(kind, amount);
    }
    
    public ResourceKind copy$default$1() {
        return this.kind();
    }
    
    public double copy$default$2() {
        return this.amount();
    }
    
    public String productPrefix() {
        return "Resource";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> BoxesRunTime.boxToDouble(this.amount());
            case 0 -> this.kind();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof Resource;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.kind())), Statics.doubleHash(this.amount())), 2);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof Resource) {
                final Resource resource = (Resource)x$1;
                final ResourceKind kind = this.kind();
                final ResourceKind kind2 = resource.kind();
                boolean b = false;
                Label_0090: {
                    Label_0089: {
                        if (kind == null) {
                            if (kind2 != null) {
                                break Label_0089;
                            }
                        }
                        else if (!kind.equals(kind2)) {
                            break Label_0089;
                        }
                        if (this.amount() == resource.amount() && resource.canEqual(this)) {
                            b = true;
                            break Label_0090;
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
    
    public Resource(final ResourceKind kind, final double amount) {
        this.kind = kind;
        this.amount = amount;
        Product$class.$init$((Product)this);
    }
}
