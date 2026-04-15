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
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005]a\u0001B\u0001\u0003\u00016\u0011q\u0001\u0013#MS\u001eDGO\u0003\u0002\u0004\t\u00051An\\1eKJT!!\u0002\u0004\u0002\r\r|gNZ5h\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0015\u0001a\u0002\u0006\r\u001c!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fMB\u0011QCF\u0007\u0002\u0005%\u0011qC\u0001\u0002\u0011\u0011&4X\rR3g'R\fG/Z7f]R\u0004\"aD\r\n\u0005i\u0001\"a\u0002)s_\u0012,8\r\u001e\t\u0003\u001fqI!!\b\t\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011}\u0001!Q3A\u0005\u0002\u0001\nQ\u0001\\3wK2,\u0012!\t\t\u0003\u001f\tJ!a\t\t\u0003\u0007%sG\u000f\u0003\u0005&\u0001\tE\t\u0015!\u0003\"\u0003\u0019aWM^3mA!)q\u0005\u0001C\u0001Q\u00051A(\u001b8jiz\"\"!\u000b\u0016\u0011\u0005U\u0001\u0001\"B\u0010'\u0001\u0004\t\u0003b\u0002\u0017\u0001\u0003\u0003%\t!L\u0001\u0005G>\u0004\u0018\u0010\u0006\u0002*]!9qd\u000bI\u0001\u0002\u0004\t\u0003b\u0002\u0019\u0001#\u0003%\t!M\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005\u0011$FA\u00114W\u0005!\u0004CA\u001b;\u001b\u00051$BA\u001c9\u0003%)hn\u00195fG.,GM\u0003\u0002:!\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005m2$!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9Q\bAA\u0001\n\u0003r\u0014!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001@!\t\u0001U)D\u0001B\u0015\t\u00115)\u0001\u0003mC:<'\"\u0001#\u0002\t)\fg/Y\u0005\u0003\r\u0006\u0013aa\u0015;sS:<\u0007b\u0002%\u0001\u0003\u0003%\t\u0001I\u0001\raJ|G-^2u\u0003JLG/\u001f\u0005\b\u0015\u0002\t\t\u0011\"\u0001L\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"\u0001T(\u0011\u0005=i\u0015B\u0001(\u0011\u0005\r\te.\u001f\u0005\b!&\u000b\t\u00111\u0001\"\u0003\rAH%\r\u0005\b%\u0002\t\t\u0011\"\u0011T\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#\u0001+\u0011\u0007UCF*D\u0001W\u0015\t9\u0006#\u0001\u0006d_2dWm\u0019;j_:L!!\u0017,\u0003\u0011%#XM]1u_JDqa\u0017\u0001\u0002\u0002\u0013\u0005A,\u0001\u0005dC:,\u0015/^1m)\ti\u0006\r\u0005\u0002\u0010=&\u0011q\f\u0005\u0002\b\u0005>|G.Z1o\u0011\u001d\u0001&,!AA\u00021CqA\u0019\u0001\u0002\u0002\u0013\u00053-\u0001\u0005iCND7i\u001c3f)\u0005\t\u0003bB3\u0001\u0003\u0003%\tEZ\u0001\ti>\u001cFO]5oOR\tq\bC\u0004i\u0001\u0005\u0005I\u0011I5\u0002\r\u0015\fX/\u00197t)\ti&\u000eC\u0004QO\u0006\u0005\t\u0019\u0001'\b\u000f1\u0014\u0011\u0011!E\u0001[\u00069\u0001\n\u0012'jO\"$\bCA\u000bo\r\u001d\t!!!A\t\u0002=\u001c2A\u001c9\u001c!\u0011\tH/I\u0015\u000e\u0003IT!a\u001d\t\u0002\u000fI,h\u000e^5nK&\u0011QO\u001d\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\f\u0004\"B\u0014o\t\u00039H#A7\t\u000f\u0015t\u0017\u0011!C#M\"9!P\\A\u0001\n\u0003[\u0018!B1qa2LHCA\u0015}\u0011\u0015y\u0012\u00101\u0001\"\u0011\u001dqh.!A\u0005\u0002~\fq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002\u0002\u0005\u001d\u0001\u0003B\b\u0002\u0004\u0005J1!!\u0002\u0011\u0005\u0019y\u0005\u000f^5p]\"A\u0011\u0011B?\u0002\u0002\u0003\u0007\u0011&A\u0002yIAB\u0011\"!\u0004o\u0003\u0003%I!a\u0004\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003#\u00012\u0001QA\n\u0013\r\t)\"\u0011\u0002\u0007\u001f\nTWm\u0019;")
public class HDLight implements HiveDefStatement, Product, Serializable
{
    private final int level;
    
    public static Option<Object> unapply(final HDLight x$0) {
        return HDLight$.MODULE$.unapply(x$0);
    }
    
    public static HDLight apply(final int level) {
        return HDLight$.MODULE$.apply(level);
    }
    
    public static <A> Function1<Object, A> andThen(final Function1<HDLight, A> function1) {
        return (Function1<Object, A>)HDLight$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDLight> compose(final Function1<A, Object> function1) {
        return (Function1<A, HDLight>)HDLight$.MODULE$.compose((Function1)function1);
    }
    
    public int level() {
        return this.level;
    }
    
    public HDLight copy(final int level) {
        return new HDLight(level);
    }
    
    public int copy$default$1() {
        return this.level();
    }
    
    public String productPrefix() {
        return "HDLight";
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
                return BoxesRunTime.boxToInteger(this.level());
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDLight;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(-889275714, this.level()), 1);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof HDLight) {
                final HDLight hdLight = (HDLight)x$1;
                if (this.level() == hdLight.level() && hdLight.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public HDLight(final int level) {
        this.level = level;
        Product$class.$init$((Product)this);
    }
}
