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

@ScalaSignature(bytes = "\u0006\u0001\u0005}a\u0001B\u0001\u0003\u00016\u0011Q\u0002\u0013#Ta\u0006<hn\u00115b]\u000e,'BA\u0002\u0005\u0003\u0019aw.\u00193fe*\u0011QAB\u0001\u0007G>tg-[4\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u000b\u0001qA\u0003G\u000e\u0011\u0005=\u0011R\"\u0001\t\u000b\u0003E\tQa]2bY\u0006L!a\u0005\t\u0003\r\u0005s\u0017PU3g!\t)b#D\u0001\u0003\u0013\t9\"A\u0001\tISZ,G)\u001a4Ti\u0006$X-\\3oiB\u0011q\"G\u0005\u00035A\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u00109%\u0011Q\u0004\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t?\u0001\u0011)\u001a!C\u0001A\u000511\r[1oG\u0016,\u0012!\t\t\u0003\u001f\tJ!a\t\t\u0003\u000b\u0019cw.\u0019;\t\u0011\u0015\u0002!\u0011#Q\u0001\n\u0005\nqa\u00195b]\u000e,\u0007\u0005C\u0003(\u0001\u0011\u0005\u0001&\u0001\u0004=S:LGO\u0010\u000b\u0003S)\u0002\"!\u0006\u0001\t\u000b}1\u0003\u0019A\u0011\t\u000f1\u0002\u0011\u0011!C\u0001[\u0005!1m\u001c9z)\tIc\u0006C\u0004 WA\u0005\t\u0019A\u0011\t\u000fA\u0002\u0011\u0013!C\u0001c\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\nT#\u0001\u001a+\u0005\u0005\u001a4&\u0001\u001b\u0011\u0005URT\"\u0001\u001c\u000b\u0005]B\u0014!C;oG\",7m[3e\u0015\tI\u0004#\u0001\u0006b]:|G/\u0019;j_:L!a\u000f\u001c\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0004>\u0001\u0005\u0005I\u0011\t \u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005y\u0004C\u0001!F\u001b\u0005\t%B\u0001\"D\u0003\u0011a\u0017M\\4\u000b\u0003\u0011\u000bAA[1wC&\u0011a)\u0011\u0002\u0007'R\u0014\u0018N\\4\t\u000f!\u0003\u0011\u0011!C\u0001\u0013\u0006a\u0001O]8ek\u000e$\u0018I]5usV\t!\n\u0005\u0002\u0010\u0017&\u0011A\n\u0005\u0002\u0004\u0013:$\bb\u0002(\u0001\u0003\u0003%\taT\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\t\u00016\u000b\u0005\u0002\u0010#&\u0011!\u000b\u0005\u0002\u0004\u0003:L\bb\u0002+N\u0003\u0003\u0005\rAS\u0001\u0004q\u0012\n\u0004b\u0002,\u0001\u0003\u0003%\teV\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\t\u0001\fE\u0002Z9Bk\u0011A\u0017\u0006\u00037B\t!bY8mY\u0016\u001cG/[8o\u0013\ti&L\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001dy\u0006!!A\u0005\u0002\u0001\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003C\u0012\u0004\"a\u00042\n\u0005\r\u0004\"a\u0002\"p_2,\u0017M\u001c\u0005\b)z\u000b\t\u00111\u0001Q\u0011\u001d1\u0007!!A\u0005B\u001d\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002\u0015\"9\u0011\u000eAA\u0001\n\u0003R\u0017\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003}Bq\u0001\u001c\u0001\u0002\u0002\u0013\u0005S.\u0001\u0004fcV\fGn\u001d\u000b\u0003C:Dq\u0001V6\u0002\u0002\u0003\u0007\u0001kB\u0004q\u0005\u0005\u0005\t\u0012A9\u0002\u001b!#5\u000b]1x]\u000eC\u0017M\\2f!\t)\"OB\u0004\u0002\u0005\u0005\u0005\t\u0012A:\u0014\u0007I$8\u0004\u0005\u0003vq\u0006JS\"\u0001<\u000b\u0005]\u0004\u0012a\u0002:v]RLW.Z\u0005\u0003sZ\u0014\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c82\u0011\u00159#\u000f\"\u0001|)\u0005\t\bbB5s\u0003\u0003%)E\u001b\u0005\b}J\f\t\u0011\"!\u0000\u0003\u0015\t\u0007\u000f\u001d7z)\rI\u0013\u0011\u0001\u0005\u0006?u\u0004\r!\t\u0005\n\u0003\u000b\u0011\u0018\u0011!CA\u0003\u000f\tq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002\n\u0005=\u0001\u0003B\b\u0002\f\u0005J1!!\u0004\u0011\u0005\u0019y\u0005\u000f^5p]\"I\u0011\u0011CA\u0002\u0003\u0003\u0005\r!K\u0001\u0004q\u0012\u0002\u0004\"CA\u000be\u0006\u0005I\u0011BA\f\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005e\u0001c\u0001!\u0002\u001c%\u0019\u0011QD!\u0003\r=\u0013'.Z2u\u0001")
public class HDSpawnChance implements HiveDefStatement, Product, Serializable
{
    private final float chance;
    
    public static Option<Object> unapply(final HDSpawnChance x$0) {
        return HDSpawnChance$.MODULE$.unapply(x$0);
    }
    
    public static HDSpawnChance apply(final float chance) {
        return HDSpawnChance$.MODULE$.apply(chance);
    }
    
    public static <A> Function1<Object, A> andThen(final Function1<HDSpawnChance, A> function1) {
        return (Function1<Object, A>)HDSpawnChance$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDSpawnChance> compose(final Function1<A, Object> function1) {
        return (Function1<A, HDSpawnChance>)HDSpawnChance$.MODULE$.compose((Function1)function1);
    }
    
    public float chance() {
        return this.chance;
    }
    
    public HDSpawnChance copy(final float chance) {
        return new HDSpawnChance(chance);
    }
    
    public float copy$default$1() {
        return this.chance();
    }
    
    public String productPrefix() {
        return "HDSpawnChance";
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
                return BoxesRunTime.boxToFloat(this.chance());
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDSpawnChance;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(-889275714, Statics.floatHash(this.chance())), 1);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof HDSpawnChance) {
                final HDSpawnChance hdSpawnChance = (HDSpawnChance)x$1;
                if (this.chance() == hdSpawnChance.chance() && hdSpawnChance.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public HDSpawnChance(final float chance) {
        this.chance = chance;
        Product$class.$init$((Product)this);
    }
}
