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

@ScalaSignature(bytes = "\u0006\u0001\u0005}a\u0001B\u0001\u0003\u00016\u0011q\"\u0014*fcR+W\u000e]3sCR,(/\u001a\u0006\u0003\u0007\u0011\ta\u0001\\8bI\u0016\u0014(BA\u0003\u0007\u0003\u0019\u0019wN\u001c4jO*\u0011q\u0001C\u0001\nO\u0016tG-^:uefT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M!\u0001A\u0004\n\u0019!\ty\u0001#D\u0001\u0003\u0013\t\t\"AA\nNkR\fG/[8o%\u0016\fX/\u001b:f[\u0016tG\u000f\u0005\u0002\u0014-5\tACC\u0001\u0016\u0003\u0015\u00198-\u00197b\u0013\t9BCA\u0004Qe>$Wo\u0019;\u0011\u0005MI\u0012B\u0001\u000e\u0015\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!a\u0002A!f\u0001\n\u0003i\u0012a\u0003;f[B,'/\u0019;ve\u0016,\u0012A\b\t\u0003?\tr!a\u0005\u0011\n\u0005\u0005\"\u0012A\u0002)sK\u0012,g-\u0003\u0002$I\t11\u000b\u001e:j]\u001eT!!\t\u000b\t\u0011\u0019\u0002!\u0011#Q\u0001\ny\tA\u0002^3na\u0016\u0014\u0018\r^;sK\u0002BQ\u0001\u000b\u0001\u0005\u0002%\na\u0001P5oSRtDC\u0001\u0016,!\ty\u0001\u0001C\u0003\u001dO\u0001\u0007a\u0004C\u0004.\u0001\u0005\u0005I\u0011\u0001\u0018\u0002\t\r|\u0007/\u001f\u000b\u0003U=Bq\u0001\b\u0017\u0011\u0002\u0003\u0007a\u0004C\u00042\u0001E\u0005I\u0011\u0001\u001a\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\t1G\u000b\u0002\u001fi-\nQ\u0007\u0005\u00027w5\tqG\u0003\u00029s\u0005IQO\\2iK\u000e\\W\r\u001a\u0006\u0003uQ\t!\"\u00198o_R\fG/[8o\u0013\tatGA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016DqA\u0010\u0001\u0002\u0002\u0013\u0005s(A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002\u0001B\u0011\u0011IR\u0007\u0002\u0005*\u00111\tR\u0001\u0005Y\u0006twMC\u0001F\u0003\u0011Q\u0017M^1\n\u0005\r\u0012\u0005b\u0002%\u0001\u0003\u0003%\t!S\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002\u0015B\u00111cS\u0005\u0003\u0019R\u00111!\u00138u\u0011\u001dq\u0005!!A\u0005\u0002=\u000ba\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002Q'B\u00111#U\u0005\u0003%R\u00111!\u00118z\u0011\u001d!V*!AA\u0002)\u000b1\u0001\u001f\u00132\u0011\u001d1\u0006!!A\u0005B]\u000bq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u00021B\u0019\u0011\f\u0018)\u000e\u0003iS!a\u0017\u000b\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002^5\nA\u0011\n^3sCR|'\u000fC\u0004`\u0001\u0005\u0005I\u0011\u00011\u0002\u0011\r\fg.R9vC2$\"!\u00193\u0011\u0005M\u0011\u0017BA2\u0015\u0005\u001d\u0011un\u001c7fC:Dq\u0001\u00160\u0002\u0002\u0003\u0007\u0001\u000bC\u0004g\u0001\u0005\u0005I\u0011I4\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012A\u0013\u0005\bS\u0002\t\t\u0011\"\u0011k\u0003!!xn\u0015;sS:<G#\u0001!\t\u000f1\u0004\u0011\u0011!C![\u00061Q-];bYN$\"!\u00198\t\u000fQ[\u0017\u0011!a\u0001!\u001e9\u0001OAA\u0001\u0012\u0003\t\u0018aD'SKF$V-\u001c9fe\u0006$XO]3\u0011\u0005=\u0011haB\u0001\u0003\u0003\u0003E\ta]\n\u0004eRD\u0002\u0003B;y=)j\u0011A\u001e\u0006\u0003oR\tqA];oi&lW-\u0003\u0002zm\n\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u0019\t\u000b!\u0012H\u0011A>\u0015\u0003EDq!\u001b:\u0002\u0002\u0013\u0015#\u000eC\u0004\u007fe\u0006\u0005I\u0011Q@\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u0007)\n\t\u0001C\u0003\u001d{\u0002\u0007a\u0004C\u0005\u0002\u0006I\f\t\u0011\"!\u0002\b\u00059QO\\1qa2LH\u0003BA\u0005\u0003\u001f\u0001BaEA\u0006=%\u0019\u0011Q\u0002\u000b\u0003\r=\u0003H/[8o\u0011%\t\t\"a\u0001\u0002\u0002\u0003\u0007!&A\u0002yIAB\u0011\"!\u0006s\u0003\u0003%I!a\u0006\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u00033\u00012!QA\u000e\u0013\r\tiB\u0011\u0002\u0007\u001f\nTWm\u0019;")
public class MReqTemperature extends MutationRequirement implements Product, Serializable
{
    private final String temperature;
    
    public static Option<String> unapply(final MReqTemperature x$0) {
        return MReqTemperature$.MODULE$.unapply(x$0);
    }
    
    public static MReqTemperature apply(final String temperature) {
        return MReqTemperature$.MODULE$.apply(temperature);
    }
    
    public static <A> Function1<String, A> andThen(final Function1<MReqTemperature, A> function1) {
        return (Function1<String, A>)MReqTemperature$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, MReqTemperature> compose(final Function1<A, String> function1) {
        return (Function1<A, MReqTemperature>)MReqTemperature$.MODULE$.compose((Function1)function1);
    }
    
    public String temperature() {
        return this.temperature;
    }
    
    public MReqTemperature copy(final String temperature) {
        return new MReqTemperature(temperature);
    }
    
    public String copy$default$1() {
        return this.temperature();
    }
    
    public String productPrefix() {
        return "MReqTemperature";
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
                return this.temperature();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof MReqTemperature;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof MReqTemperature) {
                final MReqTemperature mReqTemperature = (MReqTemperature)x$1;
                final String temperature = this.temperature();
                final String temperature2 = mReqTemperature.temperature();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (temperature == null) {
                            if (temperature2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!temperature.equals(temperature2)) {
                            break Label_0076;
                        }
                        if (mReqTemperature.canEqual(this)) {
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
    
    public MReqTemperature(final String temperature) {
        this.temperature = temperature;
        Product$class.$init$((Product)this);
    }
}
