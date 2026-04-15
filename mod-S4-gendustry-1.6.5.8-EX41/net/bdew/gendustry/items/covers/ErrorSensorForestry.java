// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items.covers;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import forestry.api.core.IErrorLogicSource;
import scala.Function1;
import scala.Option;
import forestry.api.core.IErrorState;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005Mc\u0001B\u0001\u0003\u00016\u00111#\u0012:s_J\u001cVM\\:pe\u001a{'/Z:uefT!a\u0001\u0003\u0002\r\r|g/\u001a:t\u0015\t)a!A\u0003ji\u0016l7O\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001aE\u0003\u0001\u001dQA2\u0004\u0005\u0002\u0010%5\t\u0001CC\u0001\u0012\u0003\u0015\u00198-\u00197b\u0013\t\u0019\u0002C\u0001\u0004B]f\u0014VM\u001a\t\u0003+Yi\u0011AA\u0005\u0003/\t\u00111\"\u0012:s_J\u001cVM\\:peB\u0011q\"G\u0005\u00035A\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u00109%\u0011Q\u0004\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t?\u0001\u0011)\u001a!C\u0001A\u0005)1\u000f^1uKV\t\u0011\u0005\u0005\u0002#S5\t1E\u0003\u0002%K\u0005!1m\u001c:f\u0015\t1s%A\u0002ba&T\u0011\u0001K\u0001\tM>\u0014Xm\u001d;ss&\u0011!f\t\u0002\f\u0013\u0016\u0013(o\u001c:Ti\u0006$X\r\u0003\u0005-\u0001\tE\t\u0015!\u0003\"\u0003\u0019\u0019H/\u0019;fA!)a\u0006\u0001C\u0001_\u00051A(\u001b8jiz\"\"\u0001M\u0019\u0011\u0005U\u0001\u0001\"B\u0010.\u0001\u0004\t\u0003\"B\u001a\u0001\t\u0003\"\u0014AA5e+\u0005)\u0004C\u0001\u001c:\u001d\tyq'\u0003\u00029!\u00051\u0001K]3eK\u001aL!AO\u001e\u0003\rM#(/\u001b8h\u0015\tA\u0004\u0003C\u0003>\u0001\u0011\u0005c(\u0001\u0005jg\u0006\u001bG/\u001b<f)\ty$\t\u0005\u0002\u0010\u0001&\u0011\u0011\t\u0005\u0002\b\u0005>|G.Z1o\u0011\u0015\u0019E\b1\u0001E\u0003\t!X\r\u0005\u0002#\u000b&\u0011ai\t\u0002\u0012\u0013\u0016\u0013(o\u001c:M_\u001eL7mU8ve\u000e,\u0007\"\u0002%\u0001\t\u0003\"\u0014AE4fiVsGj\\2bY&TX\r\u001a(b[\u0016DqA\u0013\u0001\u0002\u0002\u0013\u00051*\u0001\u0003d_BLHC\u0001\u0019M\u0011\u001dy\u0012\n%AA\u0002\u0005BqA\u0014\u0001\u0012\u0002\u0013\u0005q*\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003AS#!I),\u0003I\u0003\"a\u0015-\u000e\u0003QS!!\u0016,\u0002\u0013Ut7\r[3dW\u0016$'BA,\u0011\u0003)\tgN\\8uCRLwN\\\u0005\u00033R\u0013\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001dY\u0006!!A\u0005Bq\u000bQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#A/\u0011\u0005y\u001bW\"A0\u000b\u0005\u0001\f\u0017\u0001\u00027b]\u001eT\u0011AY\u0001\u0005U\u00064\u0018-\u0003\u0002;?\"9Q\rAA\u0001\n\u00031\u0017\u0001\u00049s_\u0012,8\r^!sSRLX#A4\u0011\u0005=A\u0017BA5\u0011\u0005\rIe\u000e\u001e\u0005\bW\u0002\t\t\u0011\"\u0001m\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"!\u001c9\u0011\u0005=q\u0017BA8\u0011\u0005\r\te.\u001f\u0005\bc*\f\t\u00111\u0001h\u0003\rAH%\r\u0005\bg\u0002\t\t\u0011\"\u0011u\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#A;\u0011\u0007YLX.D\u0001x\u0015\tA\b#\u0001\u0006d_2dWm\u0019;j_:L!A_<\u0003\u0011%#XM]1u_JDq\u0001 \u0001\u0002\u0002\u0013\u0005Q0\u0001\u0005dC:,\u0015/^1m)\tyd\u0010C\u0004rw\u0006\u0005\t\u0019A7\t\u0013\u0005\u0005\u0001!!A\u0005B\u0005\r\u0011\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003\u001dD\u0011\"a\u0002\u0001\u0003\u0003%\t%!\u0003\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012!\u0018\u0005\n\u0003\u001b\u0001\u0011\u0011!C!\u0003\u001f\ta!Z9vC2\u001cHcA \u0002\u0012!A\u0011/a\u0003\u0002\u0002\u0003\u0007QnB\u0005\u0002\u0016\t\t\t\u0011#\u0001\u0002\u0018\u0005\u0019RI\u001d:peN+gn]8s\r>\u0014Xm\u001d;ssB\u0019Q#!\u0007\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u00037\u0019R!!\u0007\u0002\u001em\u0001b!a\b\u0002&\u0005\u0002TBAA\u0011\u0015\r\t\u0019\u0003E\u0001\beVtG/[7f\u0013\u0011\t9#!\t\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t\u0017\u0007C\u0004/\u00033!\t!a\u000b\u0015\u0005\u0005]\u0001BCA\u0004\u00033\t\t\u0011\"\u0012\u0002\n!Q\u0011\u0011GA\r\u0003\u0003%\t)a\r\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0007A\n)\u0004\u0003\u0004 \u0003_\u0001\r!\t\u0005\u000b\u0003s\tI\"!A\u0005\u0002\u0006m\u0012aB;oCB\u0004H.\u001f\u000b\u0005\u0003{\t\u0019\u0005\u0005\u0003\u0010\u0003\u007f\t\u0013bAA!!\t1q\n\u001d;j_:D\u0011\"!\u0012\u00028\u0005\u0005\t\u0019\u0001\u0019\u0002\u0007a$\u0003\u0007\u0003\u0006\u0002J\u0005e\u0011\u0011!C\u0005\u0003\u0017\n1B]3bIJ+7o\u001c7wKR\u0011\u0011Q\n\t\u0004=\u0006=\u0013bAA)?\n1qJ\u00196fGR\u0004")
public class ErrorSensorForestry implements ErrorSensor, Product, Serializable
{
    private final IErrorState state;
    
    public static Option<IErrorState> unapply(final ErrorSensorForestry x$0) {
        return ErrorSensorForestry$.MODULE$.unapply(x$0);
    }
    
    public static ErrorSensorForestry apply(final IErrorState state) {
        return ErrorSensorForestry$.MODULE$.apply(state);
    }
    
    public static <A> Function1<IErrorState, A> andThen(final Function1<ErrorSensorForestry, A> function1) {
        return (Function1<IErrorState, A>)ErrorSensorForestry$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, ErrorSensorForestry> compose(final Function1<A, IErrorState> function1) {
        return (Function1<A, ErrorSensorForestry>)ErrorSensorForestry$.MODULE$.compose((Function1)function1);
    }
    
    public IErrorState state() {
        return this.state;
    }
    
    @Override
    public String id() {
        return this.state().getUniqueName();
    }
    
    @Override
    public boolean isActive(final IErrorLogicSource te) {
        return te.getErrorLogic().contains(this.state());
    }
    
    @Override
    public String getUnLocalizedName() {
        return this.state().getUnlocalizedDescription();
    }
    
    public ErrorSensorForestry copy(final IErrorState state) {
        return new ErrorSensorForestry(state);
    }
    
    public IErrorState copy$default$1() {
        return this.state();
    }
    
    public String productPrefix() {
        return "ErrorSensorForestry";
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
                return this.state();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof ErrorSensorForestry;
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
            if (x$1 instanceof ErrorSensorForestry) {
                final ErrorSensorForestry errorSensorForestry = (ErrorSensorForestry)x$1;
                final IErrorState state = this.state();
                final IErrorState state2 = errorSensorForestry.state();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (state == null) {
                            if (state2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!state.equals(state2)) {
                            break Label_0076;
                        }
                        if (errorSensorForestry.canEqual(this)) {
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
    
    public ErrorSensorForestry(final IErrorState state) {
        this.state = state;
        Product$class.$init$((Product)this);
    }
}
