// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005%c\u0001B\u0001\u0003\u0001.\u0011\u0011b\u0015;bG.LE/Z7\u000b\u0005\r!\u0011a\u0002:fG&\u0004Xm\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\t\u0001a\u0001C\u0006\t\u0003\u001b9i\u0011AA\u0005\u0003\u001f\t\u0011\u0001b\u0015;bG.\u0014VM\u001a\t\u0003#Qi\u0011A\u0005\u0006\u0002'\u0005)1oY1mC&\u0011QC\u0005\u0002\b!J|G-^2u!\t\tr#\u0003\u0002\u0019%\ta1+\u001a:jC2L'0\u00192mK\"A!\u0004\u0001BK\u0002\u0013\u00051$A\u0002n_\u0012,\u0012\u0001\b\t\u0003;\u0001r!!\u0005\u0010\n\u0005}\u0011\u0012A\u0002)sK\u0012,g-\u0003\u0002\"E\t11\u000b\u001e:j]\u001eT!a\b\n\t\u0011\u0011\u0002!\u0011#Q\u0001\nq\tA!\\8eA!Aa\u0005\u0001BK\u0002\u0013\u00051$\u0001\u0003oC6,\u0007\u0002\u0003\u0015\u0001\u0005#\u0005\u000b\u0011\u0002\u000f\u0002\u000b9\fW.\u001a\u0011\t\u0011)\u0002!Q3A\u0005\u0002-\nA!\\3uCV\tA\u0006\u0005\u0002\u0012[%\u0011aF\u0005\u0002\u0004\u0013:$\b\u0002\u0003\u0019\u0001\u0005#\u0005\u000b\u0011\u0002\u0017\u0002\u000b5,G/\u0019\u0011\t\u000bI\u0002A\u0011A\u001a\u0002\rqJg.\u001b;?)\u0011!TGN\u001c\u0011\u00055\u0001\u0001\"\u0002\u000e2\u0001\u0004a\u0002\"\u0002\u00142\u0001\u0004a\u0002\"\u0002\u00162\u0001\u0004a\u0003bB\u001d\u0001\u0003\u0003%\tAO\u0001\u0005G>\u0004\u0018\u0010\u0006\u00035wqj\u0004b\u0002\u000e9!\u0003\u0005\r\u0001\b\u0005\bMa\u0002\n\u00111\u0001\u001d\u0011\u001dQ\u0003\b%AA\u00021Bqa\u0010\u0001\u0012\u0002\u0013\u0005\u0001)\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003\u0005S#\u0001\b\",\u0003\r\u0003\"\u0001R%\u000e\u0003\u0015S!AR$\u0002\u0013Ut7\r[3dW\u0016$'B\u0001%\u0013\u0003)\tgN\\8uCRLwN\\\u0005\u0003\u0015\u0016\u0013\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001da\u0005!%A\u0005\u0002\u0001\u000babY8qs\u0012\"WMZ1vYR$#\u0007C\u0004O\u0001E\u0005I\u0011A(\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%gU\t\u0001K\u000b\u0002-\u0005\"9!\u000bAA\u0001\n\u0003\u001a\u0016!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001U!\t)&,D\u0001W\u0015\t9\u0006,\u0001\u0003mC:<'\"A-\u0002\t)\fg/Y\u0005\u0003CYCq\u0001\u0018\u0001\u0002\u0002\u0013\u00051&\u0001\u0007qe>$Wo\u0019;Be&$\u0018\u0010C\u0004_\u0001\u0005\u0005I\u0011A0\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0011\u0001m\u0019\t\u0003#\u0005L!A\u0019\n\u0003\u0007\u0005s\u0017\u0010C\u0004e;\u0006\u0005\t\u0019\u0001\u0017\u0002\u0007a$\u0013\u0007C\u0004g\u0001\u0005\u0005I\u0011I4\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\u0012\u0001\u001b\t\u0004S2\u0004W\"\u00016\u000b\u0005-\u0014\u0012AC2pY2,7\r^5p]&\u0011QN\u001b\u0002\t\u0013R,'/\u0019;pe\"9q\u000eAA\u0001\n\u0003\u0001\u0018\u0001C2b]\u0016\u000bX/\u00197\u0015\u0005E$\bCA\ts\u0013\t\u0019(CA\u0004C_>dW-\u00198\t\u000f\u0011t\u0017\u0011!a\u0001A\"9a\u000fAA\u0001\n\u0003:\u0018\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u00031Bq!\u001f\u0001\u0002\u0002\u0013\u0005#0\u0001\u0005u_N#(/\u001b8h)\u0005!\u0006b\u0002?\u0001\u0003\u0003%\t%`\u0001\u0007KF,\u0018\r\\:\u0015\u0005Et\bb\u00023|\u0003\u0003\u0005\r\u0001Y\u0004\n\u0003\u0003\u0011\u0011\u0011!E\u0001\u0003\u0007\t\u0011b\u0015;bG.LE/Z7\u0011\u00075\t)A\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA\u0004'\u0015\t)!!\u0003\u0017!!\tY!!\u0005\u001d91\"TBAA\u0007\u0015\r\tyAE\u0001\beVtG/[7f\u0013\u0011\t\u0019\"!\u0004\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t7\u0007C\u00043\u0003\u000b!\t!a\u0006\u0015\u0005\u0005\r\u0001\u0002C=\u0002\u0006\u0005\u0005IQ\t>\t\u0015\u0005u\u0011QAA\u0001\n\u0003\u000by\"A\u0003baBd\u0017\u0010F\u00045\u0003C\t\u0019#!\n\t\ri\tY\u00021\u0001\u001d\u0011\u00191\u00131\u0004a\u00019!1!&a\u0007A\u00021B!\"!\u000b\u0002\u0006\u0005\u0005I\u0011QA\u0016\u0003\u001d)h.\u00199qYf$B!!\f\u0002:A)\u0011#a\f\u00024%\u0019\u0011\u0011\u0007\n\u0003\r=\u0003H/[8o!\u0019\t\u0012Q\u0007\u000f\u001dY%\u0019\u0011q\u0007\n\u0003\rQ+\b\u000f\\34\u0011%\tY$a\n\u0002\u0002\u0003\u0007A'A\u0002yIAB!\"a\u0010\u0002\u0006\u0005\u0005I\u0011BA!\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005\r\u0003cA+\u0002F%\u0019\u0011q\t,\u0003\r=\u0013'.Z2u\u0001")
public class StackItem extends StackRef implements Product, Serializable
{
    private final String mod;
    private final String name;
    private final int meta;
    
    public static Option<Tuple3<String, String, Object>> unapply(final StackItem x$0) {
        return StackItem$.MODULE$.unapply(x$0);
    }
    
    public static StackItem apply(final String mod, final String name, final int meta) {
        return StackItem$.MODULE$.apply(mod, name, meta);
    }
    
    public static Function1<Tuple3<String, String, Object>, StackItem> tupled() {
        return (Function1<Tuple3<String, String, Object>, StackItem>)StackItem$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<String, Function1<Object, StackItem>>> curried() {
        return (Function1<String, Function1<String, Function1<Object, StackItem>>>)StackItem$.MODULE$.curried();
    }
    
    public String mod() {
        return this.mod;
    }
    
    public String name() {
        return this.name;
    }
    
    public int meta() {
        return this.meta;
    }
    
    public StackItem copy(final String mod, final String name, final int meta) {
        return new StackItem(mod, name, meta);
    }
    
    public String copy$default$1() {
        return this.mod();
    }
    
    public String copy$default$2() {
        return this.name();
    }
    
    public int copy$default$3() {
        return this.meta();
    }
    
    public String productPrefix() {
        return "StackItem";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToInteger(this.meta());
            case 1 -> this.name();
            case 0 -> this.mod();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof StackItem;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.mod())), Statics.anyHash((Object)this.name())), this.meta()), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof StackItem) {
                final StackItem stackItem = (StackItem)x$1;
                final String mod = this.mod();
                final String mod2 = stackItem.mod();
                boolean b = false;
                Label_0121: {
                    Label_0120: {
                        if (mod == null) {
                            if (mod2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!mod.equals(mod2)) {
                            break Label_0120;
                        }
                        final String name = this.name();
                        final String name2 = stackItem.name();
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0120;
                        }
                        if (this.meta() == stackItem.meta() && stackItem.canEqual(this)) {
                            b = true;
                            break Label_0121;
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
    
    public StackItem(final String mod, final String name, final int meta) {
        this.mod = mod;
        this.name = name;
        this.meta = meta;
        Product$class.$init$((Product)this);
    }
}
