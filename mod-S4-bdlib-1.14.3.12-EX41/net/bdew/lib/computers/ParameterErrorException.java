// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Product$class;
import scala.collection.Seq$;
import scala.collection.TraversableOnce;
import scala.collection.mutable.StringBuilder;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.collection.Seq;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005]b\u0001B\u0001\u0003\u0001.\u0011q\u0003U1sC6,G/\u001a:FeJ|'/\u0012=dKB$\u0018n\u001c8\u000b\u0005\r!\u0011!C2p[B,H/\u001a:t\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M!\u0001\u0001\u0004\t\u0017!\tia\"D\u0001\u0003\u0013\ty!AA\tD_6\u0004X\u000f^3s\u000bb\u001cW\r\u001d;j_:\u0004\"!\u0005\u000b\u000e\u0003IQ\u0011aE\u0001\u0006g\u000e\fG.Y\u0005\u0003+I\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u0012/%\u0011\u0001D\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t5\u0001\u0011)\u001a!C\u00017\u00051\u0001/\u0019:b[N,\u0012\u0001\b\t\u0004#uy\u0012B\u0001\u0010\u0013\u0005)a$/\u001a9fCR,GM\u0010\u0019\u0003A\u0015\u00022!D\u0011$\u0013\t\u0011#AA\u0005DC2d\u0007+\u0019:b[B\u0011A%\n\u0007\u0001\t%1s%!A\u0001\u0002\u000b\u0005aFA\u0002`IEB\u0001\u0002\u000b\u0001\u0003\u0012\u0003\u0006I!K\u0001\ba\u0006\u0014\u0018-\\:!!\r\tRD\u000b\u0019\u0003W5\u00022!D\u0011-!\t!S\u0006B\u0005'O\u0005\u0005\t\u0011!B\u0001]E\u0011qF\r\t\u0003#AJ!!\r\n\u0003\u000f9{G\u000f[5oOB\u0011\u0011cM\u0005\u0003iI\u00111!\u00118z\u0011\u00151\u0004\u0001\"\u00018\u0003\u0019a\u0014N\\5u}Q\u0011\u0001(\u000f\t\u0003\u001b\u0001AQAG\u001bA\u0002i\u00022!E\u000f<a\tad\bE\u0002\u000eCu\u0002\"\u0001\n \u0005\u0013\u0019J\u0014\u0011!A\u0001\u0006\u0003q\u0003b\u0002!\u0001\u0003\u0003%\t%Q\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0003\t\u0003\"a\u0011%\u000e\u0003\u0011S!!\u0012$\u0002\t1\fgn\u001a\u0006\u0002\u000f\u0006!!.\u0019<b\u0013\tIEI\u0001\u0004TiJLgn\u001a\u0005\b\u0017\u0002\t\t\u0011\"\u0001M\u00031\u0001(o\u001c3vGR\f%/\u001b;z+\u0005i\u0005CA\tO\u0013\ty%CA\u0002J]RDq!\u0015\u0001\u0002\u0002\u0013\u0005!+\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\u0005I\u001a\u0006b\u0002+Q\u0003\u0003\u0005\r!T\u0001\u0004q\u0012\n\u0004b\u0002,\u0001\u0003\u0003%\teV\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\t\u0001\fE\u0002Z9Jj\u0011A\u0017\u0006\u00037J\t!bY8mY\u0016\u001cG/[8o\u0013\ti&L\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001dy\u0006!!A\u0005\u0002\u0001\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003C\u0012\u0004\"!\u00052\n\u0005\r\u0014\"a\u0002\"p_2,\u0017M\u001c\u0005\b)z\u000b\t\u00111\u00013\u0011\u001d1\u0007!!A\u0005B\u001d\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002\u001b\"9\u0011\u000eAA\u0001\n\u0003R\u0017AB3rk\u0006d7\u000f\u0006\u0002bW\"9A\u000b[A\u0001\u0002\u0004\u0011taB7\u0003\u0003\u0003E\tA\\\u0001\u0018!\u0006\u0014\u0018-\\3uKJ,%O]8s\u000bb\u001cW\r\u001d;j_:\u0004\"!D8\u0007\u000f\u0005\u0011\u0011\u0011!E\u0001aN\u0019q.\u001d\f\u0011\tI,x\u000fO\u0007\u0002g*\u0011AOE\u0001\beVtG/[7f\u0013\t18OA\tBEN$(/Y2u\rVt7\r^5p]F\u00022!E\u000fya\tI8\u0010E\u0002\u000eCi\u0004\"\u0001J>\u0005\u0013\u0019z\u0017\u0011!A\u0001\u0006\u0003q\u0003\"\u0002\u001cp\t\u0003iH#\u00018\t\u0011}|\u0017\u0011!C#\u0003\u0003\t\u0001\u0002^8TiJLgn\u001a\u000b\u0002\u0005\"I\u0011QA8\u0002\u0002\u0013\u0005\u0015qA\u0001\u0006CB\u0004H.\u001f\u000b\u0004q\u0005%\u0001b\u0002\u000e\u0002\u0004\u0001\u0007\u00111\u0002\t\u0005#u\ti\u0001\r\u0003\u0002\u0010\u0005M\u0001\u0003B\u0007\"\u0003#\u00012\u0001JA\n\t)1\u0013\u0011BA\u0001\u0002\u0003\u0015\tA\f\u0005\n\u0003/y\u0017\u0011!CA\u00033\t!\"\u001e8baBd\u0017pU3r)\u0011\tY\"a\n\u0011\u000bE\ti\"!\t\n\u0007\u0005}!C\u0001\u0004PaRLwN\u001c\t\u00053\u0006\rr$C\u0002\u0002&i\u00131aU3r\u0011%\tI#!\u0006\u0002\u0002\u0003\u0007\u0001(A\u0002yIAB\u0011\"!\fp\u0003\u0003%I!a\f\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003c\u00012aQA\u001a\u0013\r\t)\u0004\u0012\u0002\u0007\u001f\nTWm\u0019;")
public class ParameterErrorException extends ComputerException implements Product, scala.Serializable
{
    private final Seq<CallParam<?>> params;
    
    public static Option<Seq<CallParam<?>>> unapplySeq(final ParameterErrorException x$0) {
        return ParameterErrorException$.MODULE$.unapplySeq(x$0);
    }
    
    public static ParameterErrorException apply(final Seq<CallParam<?>> params) {
        return ParameterErrorException$.MODULE$.apply(params);
    }
    
    public static <A> Function1<Seq<CallParam<?>>, A> andThen(final Function1<ParameterErrorException, A> function1) {
        return (Function1<Seq<CallParam<?>>, A>)ParameterErrorException$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, ParameterErrorException> compose(final Function1<A, Seq<CallParam<?>>> function1) {
        return (Function1<A, ParameterErrorException>)ParameterErrorException$.MODULE$.compose((Function1)function1);
    }
    
    public Seq<CallParam<?>> params() {
        return this.params;
    }
    
    public String productPrefix() {
        return "ParameterErrorException";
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
                return this.params();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof ParameterErrorException;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof ParameterErrorException) {
                final ParameterErrorException ex = (ParameterErrorException)x$1;
                final Seq<CallParam<?>> params = this.params();
                final Seq<CallParam<?>> params2 = ex.params();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (params == null) {
                            if (params2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!params.equals(params2)) {
                            break Label_0076;
                        }
                        if (ex.canEqual(this)) {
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
    
    public ParameterErrorException(final Seq<CallParam<?>> params) {
        this.params = params;
        super(new StringBuilder().append((Object)"Expected parameters: ").append((Object)((TraversableOnce)params.map((Function1)new ParameterErrorException$$anonfun$$lessinit$greater.ParameterErrorException$$anonfun$$lessinit$greater$1(), Seq$.MODULE$.canBuildFrom())).mkString(", ")).toString());
        Product$class.$init$((Product)this);
    }
}
