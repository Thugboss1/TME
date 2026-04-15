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
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005ub\u0001B\u0001\u0003\u00016\u0011Q\u0002\u0013#UK6\u0004XM]1ukJ,'BA\u0002\u0005\u0003\u0019aw.\u00193fe*\u0011QAB\u0001\u0007G>tg-[4\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u000b\u0001qA\u0003G\u000e\u0011\u0005=\u0011R\"\u0001\t\u000b\u0003E\tQa]2bY\u0006L!a\u0005\t\u0003\r\u0005s\u0017PU3g!\t)b#D\u0001\u0003\u0013\t9\"A\u0001\tISZ,G)\u001a4Ti\u0006$X-\\3oiB\u0011q\"G\u0005\u00035A\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u00109%\u0011Q\u0004\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t?\u0001\u0011)\u001a!C\u0001A\u0005aA/Z7qKJ\fG/\u001e:fgV\t\u0011\u0005E\u0002#U5r!a\t\u0015\u000f\u0005\u0011:S\"A\u0013\u000b\u0005\u0019b\u0011A\u0002\u001fs_>$h(C\u0001\u0012\u0013\tI\u0003#A\u0004qC\u000e\\\u0017mZ3\n\u0005-b#\u0001\u0002'jgRT!!\u000b\t\u0011\u00059\ndBA\b0\u0013\t\u0001\u0004#\u0001\u0004Qe\u0016$WMZ\u0005\u0003eM\u0012aa\u0015;sS:<'B\u0001\u0019\u0011\u0011!)\u0004A!E!\u0002\u0013\t\u0013!\u0004;f[B,'/\u0019;ve\u0016\u001c\b\u0005C\u00038\u0001\u0011\u0005\u0001(\u0001\u0004=S:LGO\u0010\u000b\u0003si\u0002\"!\u0006\u0001\t\u000b}1\u0004\u0019A\u0011\t\u000fq\u0002\u0011\u0011!C\u0001{\u0005!1m\u001c9z)\tId\bC\u0004 wA\u0005\t\u0019A\u0011\t\u000f\u0001\u0003\u0011\u0013!C\u0001\u0003\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#\u0001\"+\u0005\u0005\u001a5&\u0001#\u0011\u0005\u0015SU\"\u0001$\u000b\u0005\u001dC\u0015!C;oG\",7m[3e\u0015\tI\u0005#\u0001\u0006b]:|G/\u0019;j_:L!a\u0013$\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004N\u0001\u0005\u0005I\u0011\t(\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005y\u0005C\u0001)V\u001b\u0005\t&B\u0001*T\u0003\u0011a\u0017M\\4\u000b\u0003Q\u000bAA[1wC&\u0011!'\u0015\u0005\b/\u0002\t\t\u0011\"\u0001Y\u00031\u0001(o\u001c3vGR\f%/\u001b;z+\u0005I\u0006CA\b[\u0013\tY\u0006CA\u0002J]RDq!\u0018\u0001\u0002\u0002\u0013\u0005a,\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u0005}\u0013\u0007CA\ba\u0013\t\t\u0007CA\u0002B]fDqa\u0019/\u0002\u0002\u0003\u0007\u0011,A\u0002yIEBq!\u001a\u0001\u0002\u0002\u0013\u0005c-A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\u00059\u0007c\u00015l?6\t\u0011N\u0003\u0002k!\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u00051L'\u0001C%uKJ\fGo\u001c:\t\u000f9\u0004\u0011\u0011!C\u0001_\u0006A1-\u00198FcV\fG\u000e\u0006\u0002qgB\u0011q\"]\u0005\u0003eB\u0011qAQ8pY\u0016\fg\u000eC\u0004d[\u0006\u0005\t\u0019A0\t\u000fU\u0004\u0011\u0011!C!m\u0006A\u0001.Y:i\u0007>$W\rF\u0001Z\u0011\u001dA\b!!A\u0005Be\f\u0001\u0002^8TiJLgn\u001a\u000b\u0002\u001f\"91\u0010AA\u0001\n\u0003b\u0018AB3rk\u0006d7\u000f\u0006\u0002q{\"91M_A\u0001\u0002\u0004yv\u0001C@\u0003\u0003\u0003E\t!!\u0001\u0002\u001b!#E+Z7qKJ\fG/\u001e:f!\r)\u00121\u0001\u0004\t\u0003\t\t\t\u0011#\u0001\u0002\u0006M)\u00111AA\u00047A1\u0011\u0011BA\bCej!!a\u0003\u000b\u0007\u00055\u0001#A\u0004sk:$\u0018.\\3\n\t\u0005E\u00111\u0002\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\f\u0004bB\u001c\u0002\u0004\u0011\u0005\u0011Q\u0003\u000b\u0003\u0003\u0003A\u0001\u0002_A\u0002\u0003\u0003%)%\u001f\u0005\u000b\u00037\t\u0019!!A\u0005\u0002\u0006u\u0011!B1qa2LHcA\u001d\u0002 !1q$!\u0007A\u0002\u0005B!\"a\t\u0002\u0004\u0005\u0005I\u0011QA\u0013\u0003\u001d)h.\u00199qYf$B!a\n\u0002.A!q\"!\u000b\"\u0013\r\tY\u0003\u0005\u0002\u0007\u001fB$\u0018n\u001c8\t\u0013\u0005=\u0012\u0011EA\u0001\u0002\u0004I\u0014a\u0001=%a!Q\u00111GA\u0002\u0003\u0003%I!!\u000e\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003o\u00012\u0001UA\u001d\u0013\r\tY$\u0015\u0002\u0007\u001f\nTWm\u0019;")
public class HDTemperature implements HiveDefStatement, Product, Serializable
{
    private final List<String> temperatures;
    
    public static Option<List<String>> unapply(final HDTemperature x$0) {
        return HDTemperature$.MODULE$.unapply(x$0);
    }
    
    public static HDTemperature apply(final List<String> temperatures) {
        return HDTemperature$.MODULE$.apply(temperatures);
    }
    
    public static <A> Function1<List<String>, A> andThen(final Function1<HDTemperature, A> function1) {
        return (Function1<List<String>, A>)HDTemperature$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDTemperature> compose(final Function1<A, List<String>> function1) {
        return (Function1<A, HDTemperature>)HDTemperature$.MODULE$.compose((Function1)function1);
    }
    
    public List<String> temperatures() {
        return this.temperatures;
    }
    
    public HDTemperature copy(final List<String> temperatures) {
        return new HDTemperature(temperatures);
    }
    
    public List<String> copy$default$1() {
        return this.temperatures();
    }
    
    public String productPrefix() {
        return "HDTemperature";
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
                return this.temperatures();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDTemperature;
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
            if (x$1 instanceof HDTemperature) {
                final HDTemperature hdTemperature = (HDTemperature)x$1;
                final List<String> temperatures = this.temperatures();
                final List<String> temperatures2 = hdTemperature.temperatures();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (temperatures == null) {
                            if (temperatures2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!temperatures.equals(temperatures2)) {
                            break Label_0076;
                        }
                        if (hdTemperature.canEqual(this)) {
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
    
    public HDTemperature(final List<String> temperatures) {
        this.temperatures = temperatures;
        Product$class.$init$((Product)this);
    }
}
