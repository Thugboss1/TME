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
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005}a\u0001B\u0001\u0003\u00016\u0011A\"\u0014*fc\"+X.\u001b3jifT!a\u0001\u0003\u0002\r1|\u0017\rZ3s\u0015\t)a!\u0001\u0004d_:4\u0017n\u001a\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0005\u00019\u0011\u0002\u0004\u0005\u0002\u0010!5\t!!\u0003\u0002\u0012\u0005\t\u0019R*\u001e;bi&|gNU3rk&\u0014X-\\3oiB\u00111CF\u0007\u0002))\tQ#A\u0003tG\u0006d\u0017-\u0003\u0002\u0018)\t9\u0001K]8ek\u000e$\bCA\n\u001a\u0013\tQBC\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001d\u0001\tU\r\u0011\"\u0001\u001e\u0003!AW/\\5eSRLX#\u0001\u0010\u0011\u0005}\u0011cBA\n!\u0013\t\tC#\u0001\u0004Qe\u0016$WMZ\u0005\u0003G\u0011\u0012aa\u0015;sS:<'BA\u0011\u0015\u0011!1\u0003A!E!\u0002\u0013q\u0012!\u00035v[&$\u0017\u000e^=!\u0011\u0015A\u0003\u0001\"\u0001*\u0003\u0019a\u0014N\\5u}Q\u0011!f\u000b\t\u0003\u001f\u0001AQ\u0001H\u0014A\u0002yAq!\f\u0001\u0002\u0002\u0013\u0005a&\u0001\u0003d_BLHC\u0001\u00160\u0011\u001daB\u0006%AA\u0002yAq!\r\u0001\u0012\u0002\u0013\u0005!'\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003MR#A\b\u001b,\u0003U\u0002\"AN\u001e\u000e\u0003]R!\u0001O\u001d\u0002\u0013Ut7\r[3dW\u0016$'B\u0001\u001e\u0015\u0003)\tgN\\8uCRLwN\\\u0005\u0003y]\u0012\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001dq\u0004!!A\u0005B}\nQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#\u0001!\u0011\u0005\u00053U\"\u0001\"\u000b\u0005\r#\u0015\u0001\u00027b]\u001eT\u0011!R\u0001\u0005U\u00064\u0018-\u0003\u0002$\u0005\"9\u0001\nAA\u0001\n\u0003I\u0015\u0001\u00049s_\u0012,8\r^!sSRLX#\u0001&\u0011\u0005MY\u0015B\u0001'\u0015\u0005\rIe\u000e\u001e\u0005\b\u001d\u0002\t\t\u0011\"\u0001P\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"\u0001U*\u0011\u0005M\t\u0016B\u0001*\u0015\u0005\r\te.\u001f\u0005\b)6\u000b\t\u00111\u0001K\u0003\rAH%\r\u0005\b-\u0002\t\t\u0011\"\u0011X\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#\u0001-\u0011\u0007ec\u0006+D\u0001[\u0015\tYF#\u0001\u0006d_2dWm\u0019;j_:L!!\u0018.\u0003\u0011%#XM]1u_JDqa\u0018\u0001\u0002\u0002\u0013\u0005\u0001-\u0001\u0005dC:,\u0015/^1m)\t\tG\r\u0005\u0002\u0014E&\u00111\r\u0006\u0002\b\u0005>|G.Z1o\u0011\u001d!f,!AA\u0002ACqA\u001a\u0001\u0002\u0002\u0013\u0005s-\u0001\u0005iCND7i\u001c3f)\u0005Q\u0005bB5\u0001\u0003\u0003%\tE[\u0001\ti>\u001cFO]5oOR\t\u0001\tC\u0004m\u0001\u0005\u0005I\u0011I7\u0002\r\u0015\fX/\u00197t)\t\tg\u000eC\u0004UW\u0006\u0005\t\u0019\u0001)\b\u000fA\u0014\u0011\u0011!E\u0001c\u0006aQJU3r\u0011Vl\u0017\u000eZ5usB\u0011qB\u001d\u0004\b\u0003\t\t\t\u0011#\u0001t'\r\u0011H\u000f\u0007\t\u0005kbt\"&D\u0001w\u0015\t9H#A\u0004sk:$\u0018.\\3\n\u0005e4(!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8oc!)\u0001F\u001dC\u0001wR\t\u0011\u000fC\u0004je\u0006\u0005IQ\t6\t\u000fy\u0014\u0018\u0011!CA\u007f\u0006)\u0011\r\u001d9msR\u0019!&!\u0001\t\u000bqi\b\u0019\u0001\u0010\t\u0013\u0005\u0015!/!A\u0005\u0002\u0006\u001d\u0011aB;oCB\u0004H.\u001f\u000b\u0005\u0003\u0013\ty\u0001\u0005\u0003\u0014\u0003\u0017q\u0012bAA\u0007)\t1q\n\u001d;j_:D\u0011\"!\u0005\u0002\u0004\u0005\u0005\t\u0019\u0001\u0016\u0002\u0007a$\u0003\u0007C\u0005\u0002\u0016I\f\t\u0011\"\u0003\u0002\u0018\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\tI\u0002E\u0002B\u00037I1!!\bC\u0005\u0019y%M[3di\u0002")
public class MReqHumidity extends MutationRequirement implements Product, Serializable
{
    private final String humidity;
    
    public static Option<String> unapply(final MReqHumidity x$0) {
        return MReqHumidity$.MODULE$.unapply(x$0);
    }
    
    public static MReqHumidity apply(final String humidity) {
        return MReqHumidity$.MODULE$.apply(humidity);
    }
    
    public static <A> Function1<String, A> andThen(final Function1<MReqHumidity, A> function1) {
        return (Function1<String, A>)MReqHumidity$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, MReqHumidity> compose(final Function1<A, String> function1) {
        return (Function1<A, MReqHumidity>)MReqHumidity$.MODULE$.compose((Function1)function1);
    }
    
    public String humidity() {
        return this.humidity;
    }
    
    public MReqHumidity copy(final String humidity) {
        return new MReqHumidity(humidity);
    }
    
    public String copy$default$1() {
        return this.humidity();
    }
    
    public String productPrefix() {
        return "MReqHumidity";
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
                return this.humidity();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof MReqHumidity;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof MReqHumidity) {
                final MReqHumidity mReqHumidity = (MReqHumidity)x$1;
                final String humidity = this.humidity();
                final String humidity2 = mReqHumidity.humidity();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (humidity == null) {
                            if (humidity2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!humidity.equals(humidity2)) {
                            break Label_0076;
                        }
                        if (mReqHumidity.canEqual(this)) {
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
    
    public MReqHumidity(final String humidity) {
        this.humidity = humidity;
        Product$class.$init$((Product)this);
    }
}
