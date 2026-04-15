// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import javax.vecmath.Tuple4f;
import javax.vecmath.Vector4f;
import net.minecraftforge.common.model.ITransformation;
import scala.Function1;
import scala.Tuple5;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015e\u0001B\u0001\u0003\u00016\u0011q\u0001\u0016,feR,\u0007P\u0003\u0002\u0004\t\u0005I\u0001O]5nSRLg/\u001a\u0006\u0003\u000b\u0019\taA]3oI\u0016\u0014(BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0003\u0001\u001dQ9\u0002CA\b\u0013\u001b\u0005\u0001\"\"A\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005M\u0001\"AB!osJ+g\r\u0005\u0002\u0010+%\u0011a\u0003\u0005\u0002\b!J|G-^2u!\ty\u0001$\u0003\u0002\u001a!\ta1+\u001a:jC2L'0\u00192mK\"A1\u0004\u0001BK\u0002\u0013\u0005A$A\u0001y+\u0005i\u0002CA\b\u001f\u0013\ty\u0002CA\u0003GY>\fG\u000f\u0003\u0005\"\u0001\tE\t\u0015!\u0003\u001e\u0003\tA\b\u0005\u0003\u0005$\u0001\tU\r\u0011\"\u0001\u001d\u0003\u0005I\b\u0002C\u0013\u0001\u0005#\u0005\u000b\u0011B\u000f\u0002\u0005e\u0004\u0003\u0002C\u0014\u0001\u0005+\u0007I\u0011\u0001\u000f\u0002\u0003iD\u0001\"\u000b\u0001\u0003\u0012\u0003\u0006I!H\u0001\u0003u\u0002B\u0001b\u000b\u0001\u0003\u0016\u0004%\t\u0001H\u0001\u0002k\"AQ\u0006\u0001B\tB\u0003%Q$\u0001\u0002vA!Aq\u0006\u0001BK\u0002\u0013\u0005A$A\u0001w\u0011!\t\u0004A!E!\u0002\u0013i\u0012A\u0001<!\u0011\u0015\u0019\u0004\u0001\"\u00015\u0003\u0019a\u0014N\\5u}Q1Qg\u000e\u001d:um\u0002\"A\u000e\u0001\u000e\u0003\tAQa\u0007\u001aA\u0002uAQa\t\u001aA\u0002uAQa\n\u001aA\u0002uAQa\u000b\u001aA\u0002uAQa\f\u001aA\u0002uAQ!\u0010\u0001\u0005\u0002y\n1#\u00199qYf$&/\u00198tM>\u0014X.\u0019;j_:$\"!N \t\u000b\u0001c\u0004\u0019A!\u0002\u0003Q\u0004\"AQ%\u000e\u0003\rS!\u0001R#\u0002\u000b5|G-\u001a7\u000b\u0005\u0019;\u0015AB2p[6|gN\u0003\u0002I\u0015\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017B\u0001&D\u0005=IEK]1og\u001a|'/\\1uS>t\u0007b\u0002'\u0001\u0003\u0003%\t!T\u0001\u0005G>\u0004\u0018\u0010\u0006\u00046\u001d>\u0003\u0016K\u0015\u0005\b7-\u0003\n\u00111\u0001\u001e\u0011\u001d\u00193\n%AA\u0002uAqaJ&\u0011\u0002\u0003\u0007Q\u0004C\u0004,\u0017B\u0005\t\u0019A\u000f\t\u000f=Z\u0005\u0013!a\u0001;!9A\u000bAI\u0001\n\u0003)\u0016AD2paf$C-\u001a4bk2$H%M\u000b\u0002-*\u0012QdV\u0016\u00021B\u0011\u0011LX\u0007\u00025*\u00111\fX\u0001\nk:\u001c\u0007.Z2lK\u0012T!!\u0018\t\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002`5\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000f\u0005\u0004\u0011\u0013!C\u0001+\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012\u0004bB2\u0001#\u0003%\t!V\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00134\u0011\u001d)\u0007!%A\u0005\u0002U\u000babY8qs\u0012\"WMZ1vYR$C\u0007C\u0004h\u0001E\u0005I\u0011A+\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%k!9\u0011\u000eAA\u0001\n\u0003R\u0017!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001l!\ta\u0017/D\u0001n\u0015\tqw.\u0001\u0003mC:<'\"\u00019\u0002\t)\fg/Y\u0005\u0003e6\u0014aa\u0015;sS:<\u0007b\u0002;\u0001\u0003\u0003%\t!^\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002mB\u0011qb^\u0005\u0003qB\u00111!\u00138u\u0011\u001dQ\b!!A\u0005\u0002m\fa\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002}\u007fB\u0011q\"`\u0005\u0003}B\u00111!\u00118z\u0011!\t\t!_A\u0001\u0002\u00041\u0018a\u0001=%c!I\u0011Q\u0001\u0001\u0002\u0002\u0013\u0005\u0013qA\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\u0011\u0011\u0011\u0002\t\u0006\u0003\u0017\t\t\u0002`\u0007\u0003\u0003\u001bQ1!a\u0004\u0011\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0005\u0003'\tiA\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011%\t9\u0002AA\u0001\n\u0003\tI\"\u0001\u0005dC:,\u0015/^1m)\u0011\tY\"!\t\u0011\u0007=\ti\"C\u0002\u0002 A\u0011qAQ8pY\u0016\fg\u000eC\u0005\u0002\u0002\u0005U\u0011\u0011!a\u0001y\"I\u0011Q\u0005\u0001\u0002\u0002\u0013\u0005\u0013qE\u0001\tQ\u0006\u001c\bnQ8eKR\ta\u000fC\u0005\u0002,\u0001\t\t\u0011\"\u0011\u0002.\u0005AAo\\*ue&tw\rF\u0001l\u0011%\t\t\u0004AA\u0001\n\u0003\n\u0019$\u0001\u0004fcV\fGn\u001d\u000b\u0005\u00037\t)\u0004C\u0005\u0002\u0002\u0005=\u0012\u0011!a\u0001y\u001eI\u0011\u0011\b\u0002\u0002\u0002#\u0005\u00111H\u0001\b)Z+'\u000f^3y!\r1\u0014Q\b\u0004\t\u0003\t\t\t\u0011#\u0001\u0002@M)\u0011QHA!/AQ\u00111IA%;uiR$H\u001b\u000e\u0005\u0005\u0015#bAA$!\u00059!/\u001e8uS6,\u0017\u0002BA&\u0003\u000b\u0012\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c86\u0011\u001d\u0019\u0014Q\bC\u0001\u0003\u001f\"\"!a\u000f\t\u0015\u0005-\u0012QHA\u0001\n\u000b\ni\u0003\u0003\u0006\u0002V\u0005u\u0012\u0011!CA\u0003/\nQ!\u00199qYf$2\"NA-\u00037\ni&a\u0018\u0002b!11$a\u0015A\u0002uAaaIA*\u0001\u0004i\u0002BB\u0014\u0002T\u0001\u0007Q\u0004\u0003\u0004,\u0003'\u0002\r!\b\u0005\u0007_\u0005M\u0003\u0019A\u000f\t\u0015\u0005\u0015\u0014QHA\u0001\n\u0003\u000b9'A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005%\u0014Q\u000f\t\u0006\u001f\u0005-\u0014qN\u0005\u0004\u0003[\u0002\"AB(qi&|g\u000e\u0005\u0005\u0010\u0003cjR$H\u000f\u001e\u0013\r\t\u0019\b\u0005\u0002\u0007)V\u0004H.Z\u001b\t\u0013\u0005]\u00141MA\u0001\u0002\u0004)\u0014a\u0001=%a!Q\u00111PA\u001f\u0003\u0003%I!! \u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003\u007f\u00022\u0001\\AA\u0013\r\t\u0019)\u001c\u0002\u0007\u001f\nTWm\u0019;")
public class TVertex implements Product, Serializable
{
    private final float x;
    private final float y;
    private final float z;
    private final float u;
    private final float v;
    
    public static Option<Tuple5<Object, Object, Object, Object, Object>> unapply(final TVertex x$0) {
        return TVertex$.MODULE$.unapply(x$0);
    }
    
    public static TVertex apply(final float x, final float y, final float z, final float u, final float v) {
        return TVertex$.MODULE$.apply(x, y, z, u, v);
    }
    
    public static Function1<Tuple5<Object, Object, Object, Object, Object>, TVertex> tupled() {
        return (Function1<Tuple5<Object, Object, Object, Object, Object>, TVertex>)TVertex$.MODULE$.tupled();
    }
    
    public static Function1<Object, Function1<Object, Function1<Object, Function1<Object, Function1<Object, TVertex>>>>> curried() {
        return (Function1<Object, Function1<Object, Function1<Object, Function1<Object, Function1<Object, TVertex>>>>>)TVertex$.MODULE$.curried();
    }
    
    public float x() {
        return this.x;
    }
    
    public float y() {
        return this.y;
    }
    
    public float z() {
        return this.z;
    }
    
    public float u() {
        return this.u;
    }
    
    public float v() {
        return this.v;
    }
    
    public TVertex applyTransformation(final ITransformation t) {
        final Vector4f tmp = new Vector4f(this.x(), this.y(), this.z(), 1.0f);
        t.getMatrix().transform((Tuple4f)tmp);
        if (Math.abs(tmp.w - 1.0f) > 1.0E-5) {
            tmp.scale(1.0f / tmp.w);
        }
        return this.copy(tmp.x, tmp.y, tmp.z, this.copy$default$4(), this.copy$default$5());
    }
    
    public TVertex copy(final float x, final float y, final float z, final float u, final float v) {
        return new TVertex(x, y, z, u, v);
    }
    
    public float copy$default$1() {
        return this.x();
    }
    
    public float copy$default$2() {
        return this.y();
    }
    
    public float copy$default$3() {
        return this.z();
    }
    
    public float copy$default$4() {
        return this.u();
    }
    
    public float copy$default$5() {
        return this.v();
    }
    
    public String productPrefix() {
        return "TVertex";
    }
    
    public int productArity() {
        return 5;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 4 -> BoxesRunTime.boxToFloat(this.v());
            case 3 -> BoxesRunTime.boxToFloat(this.u());
            case 2 -> BoxesRunTime.boxToFloat(this.z());
            case 1 -> BoxesRunTime.boxToFloat(this.y());
            case 0 -> BoxesRunTime.boxToFloat(this.x());
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof TVertex;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.floatHash(this.x())), Statics.floatHash(this.y())), Statics.floatHash(this.z())), Statics.floatHash(this.u())), Statics.floatHash(this.v())), 5);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof TVertex) {
                final TVertex tVertex = (TVertex)x$1;
                if (this.x() == tVertex.x() && this.y() == tVertex.y() && this.z() == tVertex.z() && this.u() == tVertex.u() && this.v() == tVertex.v() && tVertex.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public TVertex(final float x, final float y, final float z, final float u, final float v) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.u = u;
        this.v = v;
        Product$class.$init$((Product)this);
    }
}
