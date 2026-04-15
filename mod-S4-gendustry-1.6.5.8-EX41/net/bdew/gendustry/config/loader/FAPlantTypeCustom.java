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
import scala.collection.immutable.Set;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005-b\u0001B\u0001\u0003\u00016\u0011\u0011CR!QY\u0006tG\u000fV=qK\u000e+8\u000f^8n\u0015\t\u0019A!\u0001\u0004m_\u0006$WM\u001d\u0006\u0003\u000b\u0019\taaY8oM&<'BA\u0004\t\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011#\u0002\u0001\u000f)aY\u0002CA\b\u0013\u001b\u0005\u0001\"\"A\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005M\u0001\"AB!osJ+g\r\u0005\u0002\u0016-5\t!!\u0003\u0002\u0018\u0005\tYa)\u0011)mC:$H+\u001f9f!\ty\u0011$\u0003\u0002\u001b!\t9\u0001K]8ek\u000e$\bCA\b\u001d\u0013\ti\u0002C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005 \u0001\tU\r\u0011\"\u0001!\u0003\u0015Y\u0017N\u001c3t+\u0005\t\u0003c\u0001\u0012&Q9\u0011qbI\u0005\u0003IA\ta\u0001\u0015:fI\u00164\u0017B\u0001\u0014(\u0005\r\u0019V\r\u001e\u0006\u0003IA\u0001\"AI\u0015\n\u0005):#AB*ue&tw\r\u0003\u0005-\u0001\tE\t\u0015!\u0003\"\u0003\u0019Y\u0017N\u001c3tA!)a\u0006\u0001C\u0001_\u00051A(\u001b8jiz\"\"\u0001M\u0019\u0011\u0005U\u0001\u0001\"B\u0010.\u0001\u0004\t\u0003bB\u001a\u0001\u0003\u0003%\t\u0001N\u0001\u0005G>\u0004\u0018\u0010\u0006\u00021k!9qD\rI\u0001\u0002\u0004\t\u0003bB\u001c\u0001#\u0003%\t\u0001O\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005I$FA\u0011;W\u0005Y\u0004C\u0001\u001fB\u001b\u0005i$B\u0001 @\u0003%)hn\u00195fG.,GM\u0003\u0002A!\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005\tk$!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9A\tAA\u0001\n\u0003*\u0015!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001G!\t9E*D\u0001I\u0015\tI%*\u0001\u0003mC:<'\"A&\u0002\t)\fg/Y\u0005\u0003U!CqA\u0014\u0001\u0002\u0002\u0013\u0005q*\u0001\u0007qe>$Wo\u0019;Be&$\u00180F\u0001Q!\ty\u0011+\u0003\u0002S!\t\u0019\u0011J\u001c;\t\u000fQ\u0003\u0011\u0011!C\u0001+\u0006q\u0001O]8ek\u000e$X\t\\3nK:$HC\u0001,Z!\tyq+\u0003\u0002Y!\t\u0019\u0011I\\=\t\u000fi\u001b\u0016\u0011!a\u0001!\u0006\u0019\u0001\u0010J\u0019\t\u000fq\u0003\u0011\u0011!C!;\u0006y\u0001O]8ek\u000e$\u0018\n^3sCR|'/F\u0001_!\ry&MV\u0007\u0002A*\u0011\u0011\rE\u0001\u000bG>dG.Z2uS>t\u0017BA2a\u0005!IE/\u001a:bi>\u0014\bbB3\u0001\u0003\u0003%\tAZ\u0001\tG\u0006tW)];bYR\u0011qM\u001b\t\u0003\u001f!L!!\u001b\t\u0003\u000f\t{w\u000e\\3b]\"9!\fZA\u0001\u0002\u00041\u0006b\u00027\u0001\u0003\u0003%\t%\\\u0001\tQ\u0006\u001c\bnQ8eKR\t\u0001\u000bC\u0004p\u0001\u0005\u0005I\u0011\t9\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012A\u0012\u0005\be\u0002\t\t\u0011\"\u0011t\u0003\u0019)\u0017/^1mgR\u0011q\r\u001e\u0005\b5F\f\t\u00111\u0001W\u000f\u001d1(!!A\t\u0002]\f\u0011CR!QY\u0006tG\u000fV=qK\u000e+8\u000f^8n!\t)\u0002PB\u0004\u0002\u0005\u0005\u0005\t\u0012A=\u0014\u0007aT8\u0004\u0005\u0003|}\u0006\u0002T\"\u0001?\u000b\u0005u\u0004\u0012a\u0002:v]RLW.Z\u0005\u0003\u007fr\u0014\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c82\u0011\u0019q\u0003\u0010\"\u0001\u0002\u0004Q\tq\u000fC\u0004pq\u0006\u0005IQ\t9\t\u0013\u0005%\u00010!A\u0005\u0002\u0006-\u0011!B1qa2LHc\u0001\u0019\u0002\u000e!1q$a\u0002A\u0002\u0005B\u0011\"!\u0005y\u0003\u0003%\t)a\u0005\u0002\u000fUt\u0017\r\u001d9msR!\u0011QCA\u000e!\u0011y\u0011qC\u0011\n\u0007\u0005e\u0001C\u0001\u0004PaRLwN\u001c\u0005\n\u0003;\ty!!AA\u0002A\n1\u0001\u001f\u00131\u0011%\t\t\u0003_A\u0001\n\u0013\t\u0019#A\u0006sK\u0006$'+Z:pYZ,GCAA\u0013!\r9\u0015qE\u0005\u0004\u0003SA%AB(cU\u0016\u001cG\u000f")
public class FAPlantTypeCustom implements FAPlantType, Product, Serializable
{
    private final Set<String> kinds;
    
    public static Option<Set<String>> unapply(final FAPlantTypeCustom x$0) {
        return FAPlantTypeCustom$.MODULE$.unapply(x$0);
    }
    
    public static FAPlantTypeCustom apply(final Set<String> kinds) {
        return FAPlantTypeCustom$.MODULE$.apply(kinds);
    }
    
    public static <A> Function1<Set<String>, A> andThen(final Function1<FAPlantTypeCustom, A> function1) {
        return (Function1<Set<String>, A>)FAPlantTypeCustom$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, FAPlantTypeCustom> compose(final Function1<A, Set<String>> function1) {
        return (Function1<A, FAPlantTypeCustom>)FAPlantTypeCustom$.MODULE$.compose((Function1)function1);
    }
    
    public Set<String> kinds() {
        return this.kinds;
    }
    
    public FAPlantTypeCustom copy(final Set<String> kinds) {
        return new FAPlantTypeCustom(kinds);
    }
    
    public Set<String> copy$default$1() {
        return this.kinds();
    }
    
    public String productPrefix() {
        return "FAPlantTypeCustom";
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
                return this.kinds();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof FAPlantTypeCustom;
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
            if (x$1 instanceof FAPlantTypeCustom) {
                final FAPlantTypeCustom faPlantTypeCustom = (FAPlantTypeCustom)x$1;
                final Set<String> kinds = this.kinds();
                final Set<String> kinds2 = faPlantTypeCustom.kinds();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (kinds == null) {
                            if (kinds2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!kinds.equals(kinds2)) {
                            break Label_0076;
                        }
                        if (faPlantTypeCustom.canEqual(this)) {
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
    
    public FAPlantTypeCustom(final Set<String> kinds) {
        this.kinds = kinds;
        Product$class.$init$((Product)this);
    }
}
