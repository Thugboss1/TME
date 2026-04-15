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

@ScalaSignature(bytes = "\u0006\u0001\u0005ub\u0001B\u0001\u0003\u00016\u0011!\u0002\u0013#Ik6LG-\u001b;z\u0015\t\u0019A!\u0001\u0004m_\u0006$WM\u001d\u0006\u0003\u000b\u0019\taaY8oM&<'BA\u0004\t\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011#\u0002\u0001\u000f)aY\u0002CA\b\u0013\u001b\u0005\u0001\"\"A\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005M\u0001\"AB!osJ+g\r\u0005\u0002\u0016-5\t!!\u0003\u0002\u0018\u0005\t\u0001\u0002*\u001b<f\t\u001647\u000b^1uK6,g\u000e\u001e\t\u0003\u001feI!A\u0007\t\u0003\u000fA\u0013x\u000eZ;diB\u0011q\u0002H\u0005\u0003;A\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001b\b\u0001\u0003\u0016\u0004%\t\u0001I\u0001\u000fQVl\u0017\u000eZ5us2+g/\u001a7t+\u0005\t\u0003c\u0001\u0012+[9\u00111\u0005\u000b\b\u0003I\u001dj\u0011!\n\u0006\u0003M1\ta\u0001\u0010:p_Rt\u0014\"A\t\n\u0005%\u0002\u0012a\u00029bG.\fw-Z\u0005\u0003W1\u0012A\u0001T5ti*\u0011\u0011\u0006\u0005\t\u0003]Er!aD\u0018\n\u0005A\u0002\u0012A\u0002)sK\u0012,g-\u0003\u00023g\t11\u000b\u001e:j]\u001eT!\u0001\r\t\t\u0011U\u0002!\u0011#Q\u0001\n\u0005\nq\u0002[;nS\u0012LG/\u001f'fm\u0016d7\u000f\t\u0005\u0006o\u0001!\t\u0001O\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0005eR\u0004CA\u000b\u0001\u0011\u0015yb\u00071\u0001\"\u0011\u001da\u0004!!A\u0005\u0002u\nAaY8qsR\u0011\u0011H\u0010\u0005\b?m\u0002\n\u00111\u0001\"\u0011\u001d\u0001\u0005!%A\u0005\u0002\u0005\u000babY8qs\u0012\"WMZ1vYR$\u0013'F\u0001CU\t\t3iK\u0001E!\t)%*D\u0001G\u0015\t9\u0005*A\u0005v]\u000eDWmY6fI*\u0011\u0011\nE\u0001\u000bC:tw\u000e^1uS>t\u0017BA&G\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b\u001b\u0002\t\t\u0011\"\u0011O\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\tq\n\u0005\u0002Q+6\t\u0011K\u0003\u0002S'\u0006!A.\u00198h\u0015\u0005!\u0016\u0001\u00026bm\u0006L!AM)\t\u000f]\u0003\u0011\u0011!C\u00011\u0006a\u0001O]8ek\u000e$\u0018I]5usV\t\u0011\f\u0005\u0002\u00105&\u00111\f\u0005\u0002\u0004\u0013:$\bbB/\u0001\u0003\u0003%\tAX\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\ty&\r\u0005\u0002\u0010A&\u0011\u0011\r\u0005\u0002\u0004\u0003:L\bbB2]\u0003\u0003\u0005\r!W\u0001\u0004q\u0012\n\u0004bB3\u0001\u0003\u0003%\tEZ\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\tq\rE\u0002iW~k\u0011!\u001b\u0006\u0003UB\t!bY8mY\u0016\u001cG/[8o\u0013\ta\u0017N\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001dq\u0007!!A\u0005\u0002=\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003aN\u0004\"aD9\n\u0005I\u0004\"a\u0002\"p_2,\u0017M\u001c\u0005\bG6\f\t\u00111\u0001`\u0011\u001d)\b!!A\u0005BY\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u00023\"9\u0001\u0010AA\u0001\n\u0003J\u0018\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003=Cqa\u001f\u0001\u0002\u0002\u0013\u0005C0\u0001\u0004fcV\fGn\u001d\u000b\u0003avDqa\u0019>\u0002\u0002\u0003\u0007ql\u0002\u0005\u0000\u0005\u0005\u0005\t\u0012AA\u0001\u0003)AE\tS;nS\u0012LG/\u001f\t\u0004+\u0005\ra\u0001C\u0001\u0003\u0003\u0003E\t!!\u0002\u0014\u000b\u0005\r\u0011qA\u000e\u0011\r\u0005%\u0011qB\u0011:\u001b\t\tYAC\u0002\u0002\u000eA\tqA];oi&lW-\u0003\u0003\u0002\u0012\u0005-!!E!cgR\u0014\u0018m\u0019;Gk:\u001cG/[8oc!9q'a\u0001\u0005\u0002\u0005UACAA\u0001\u0011!A\u00181AA\u0001\n\u000bJ\bBCA\u000e\u0003\u0007\t\t\u0011\"!\u0002\u001e\u0005)\u0011\r\u001d9msR\u0019\u0011(a\b\t\r}\tI\u00021\u0001\"\u0011)\t\u0019#a\u0001\u0002\u0002\u0013\u0005\u0015QE\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\t9#!\f\u0011\t=\tI#I\u0005\u0004\u0003W\u0001\"AB(qi&|g\u000eC\u0005\u00020\u0005\u0005\u0012\u0011!a\u0001s\u0005\u0019\u0001\u0010\n\u0019\t\u0015\u0005M\u00121AA\u0001\n\u0013\t)$A\u0006sK\u0006$'+Z:pYZ,GCAA\u001c!\r\u0001\u0016\u0011H\u0005\u0004\u0003w\t&AB(cU\u0016\u001cG\u000f")
public class HDHumidity implements HiveDefStatement, Product, Serializable
{
    private final List<String> humidityLevels;
    
    public static Option<List<String>> unapply(final HDHumidity x$0) {
        return HDHumidity$.MODULE$.unapply(x$0);
    }
    
    public static HDHumidity apply(final List<String> humidityLevels) {
        return HDHumidity$.MODULE$.apply(humidityLevels);
    }
    
    public static <A> Function1<List<String>, A> andThen(final Function1<HDHumidity, A> function1) {
        return (Function1<List<String>, A>)HDHumidity$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDHumidity> compose(final Function1<A, List<String>> function1) {
        return (Function1<A, HDHumidity>)HDHumidity$.MODULE$.compose((Function1)function1);
    }
    
    public List<String> humidityLevels() {
        return this.humidityLevels;
    }
    
    public HDHumidity copy(final List<String> humidityLevels) {
        return new HDHumidity(humidityLevels);
    }
    
    public List<String> copy$default$1() {
        return this.humidityLevels();
    }
    
    public String productPrefix() {
        return "HDHumidity";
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
                return this.humidityLevels();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDHumidity;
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
            if (x$1 instanceof HDHumidity) {
                final HDHumidity hdHumidity = (HDHumidity)x$1;
                final List<String> humidityLevels = this.humidityLevels();
                final List<String> humidityLevels2 = hdHumidity.humidityLevels();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (humidityLevels == null) {
                            if (humidityLevels2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!humidityLevels.equals(humidityLevels2)) {
                            break Label_0076;
                        }
                        if (hdHumidity.canEqual(this)) {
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
    
    public HDHumidity(final List<String> humidityLevels) {
        this.humidityLevels = humidityLevels;
        Product$class.$init$((Product)this);
    }
}
