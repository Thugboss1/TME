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
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rf\u0001B\u0001\u0003\u00016\u0011aAV3si\u0016D(BA\u0002\u0005\u0003%\u0001(/[7ji&4XM\u0003\u0002\u0006\r\u00051!/\u001a8eKJT!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\u000f)]\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007CA\b\u0016\u0013\t1\u0002CA\u0004Qe>$Wo\u0019;\u0011\u0005=A\u0012BA\r\u0011\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!Y\u0002A!f\u0001\n\u0003a\u0012!\u0001=\u0016\u0003u\u0001\"a\u0004\u0010\n\u0005}\u0001\"!\u0002$m_\u0006$\b\u0002C\u0011\u0001\u0005#\u0005\u000b\u0011B\u000f\u0002\u0005a\u0004\u0003\u0002C\u0012\u0001\u0005+\u0007I\u0011\u0001\u000f\u0002\u0003eD\u0001\"\n\u0001\u0003\u0012\u0003\u0006I!H\u0001\u0003s\u0002B\u0001b\n\u0001\u0003\u0016\u0004%\t\u0001H\u0001\u0002u\"A\u0011\u0006\u0001B\tB\u0003%Q$\u0001\u0002{A!)1\u0006\u0001C\u0001Y\u00051A(\u001b8jiz\"B!L\u00181cA\u0011a\u0006A\u0007\u0002\u0005!)1D\u000ba\u0001;!)1E\u000ba\u0001;!)qE\u000ba\u0001;!)1\u0007\u0001C\u0001i\u0005Yq/\u001b;i)\u0016DH/\u001e:f)\r)\u0004H\u0012\t\u0003]YJ!a\u000e\u0002\u0003\u000fQ3VM\u001d;fq\")\u0011H\ra\u0001u\u000511\u000f\u001d:ji\u0016\u0004\"a\u000f#\u000e\u0003qR!!\u0010 \u0002\u000fQ,\u0007\u0010^;sK*\u0011q\bQ\u0001\te\u0016tG-\u001a:fe*\u0011\u0011IQ\u0001\u0007G2LWM\u001c;\u000b\u0005\rS\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t)EH\u0001\nUKb$XO]3Bi2\f7o\u00159sSR,\u0007\"B$3\u0001\u0004A\u0015AA;w!\tq\u0013*\u0003\u0002K\u0005\t\u0011QK\u0016\u0005\u0006\u0019\u0002!\t!T\u0001\u0014CB\u0004H.\u001f+sC:\u001chm\u001c:nCRLwN\u001c\u000b\u0003[9CQaT&A\u0002A\u000b\u0011\u0001\u001e\t\u0003#bk\u0011A\u0015\u0006\u0003'R\u000bQ!\\8eK2T!!\u0016,\u0002\r\r|W.\\8o\u0015\t9&\"\u0001\bnS:,7M]1gi\u001a|'oZ3\n\u0005e\u0013&aD%Ue\u0006t7OZ8s[\u0006$\u0018n\u001c8\t\u000bm\u0003A\u0011\u0001/\u0002\u0013Q\u0014\u0018M\\:g_JlGCA\u0017^\u0011\u0015q&\f1\u0001`\u00039!(/\u00198tM>\u0014X.\u0019;j_:\u0004Ba\u00041\u001e;%\u0011\u0011\r\u0005\u0002\n\rVt7\r^5p]FBqa\u0019\u0001\u0002\u0002\u0013\u0005A-\u0001\u0003d_BLH\u0003B\u0017fM\u001eDqa\u00072\u0011\u0002\u0003\u0007Q\u0004C\u0004$EB\u0005\t\u0019A\u000f\t\u000f\u001d\u0012\u0007\u0013!a\u0001;!9\u0011\u000eAI\u0001\n\u0003Q\u0017AD2paf$C-\u001a4bk2$H%M\u000b\u0002W*\u0012Q\u0004\\\u0016\u0002[B\u0011an]\u0007\u0002_*\u0011\u0001/]\u0001\nk:\u001c\u0007.Z2lK\u0012T!A\u001d\t\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002u_\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000fY\u0004\u0011\u0013!C\u0001U\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012\u0004b\u0002=\u0001#\u0003%\tA[\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00134\u0011\u001dQ\b!!A\u0005Bm\fQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#\u0001?\u0011\u0007u\f)!D\u0001\u007f\u0015\ry\u0018\u0011A\u0001\u0005Y\u0006twM\u0003\u0002\u0002\u0004\u0005!!.\u0019<b\u0013\r\t9A \u0002\u0007'R\u0014\u0018N\\4\t\u0013\u0005-\u0001!!A\u0005\u0002\u00055\u0011\u0001\u00049s_\u0012,8\r^!sSRLXCAA\b!\ry\u0011\u0011C\u0005\u0004\u0003'\u0001\"aA%oi\"I\u0011q\u0003\u0001\u0002\u0002\u0013\u0005\u0011\u0011D\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\u0011\tY\"!\t\u0011\u0007=\ti\"C\u0002\u0002 A\u00111!\u00118z\u0011)\t\u0019#!\u0006\u0002\u0002\u0003\u0007\u0011qB\u0001\u0004q\u0012\n\u0004\"CA\u0014\u0001\u0005\u0005I\u0011IA\u0015\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014XCAA\u0016!\u0019\ti#a\r\u0002\u001c5\u0011\u0011q\u0006\u0006\u0004\u0003c\u0001\u0012AC2pY2,7\r^5p]&!\u0011QGA\u0018\u0005!IE/\u001a:bi>\u0014\b\"CA\u001d\u0001\u0005\u0005I\u0011AA\u001e\u0003!\u0019\u0017M\\#rk\u0006dG\u0003BA\u001f\u0003\u0007\u00022aDA \u0013\r\t\t\u0005\u0005\u0002\b\u0005>|G.Z1o\u0011)\t\u0019#a\u000e\u0002\u0002\u0003\u0007\u00111\u0004\u0005\n\u0003\u000f\u0002\u0011\u0011!C!\u0003\u0013\n\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0003\u0003\u001fA\u0011\"!\u0014\u0001\u0003\u0003%\t%a\u0014\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012\u0001 \u0005\n\u0003'\u0002\u0011\u0011!C!\u0003+\na!Z9vC2\u001cH\u0003BA\u001f\u0003/B!\"a\t\u0002R\u0005\u0005\t\u0019AA\u000e\u000f%\tYFAA\u0001\u0012\u0003\ti&\u0001\u0004WKJ$X\r\u001f\t\u0004]\u0005}c\u0001C\u0001\u0003\u0003\u0003E\t!!\u0019\u0014\u000b\u0005}\u00131M\f\u0011\u0011\u0005\u0015\u00141N\u000f\u001e;5j!!a\u001a\u000b\u0007\u0005%\u0004#A\u0004sk:$\u0018.\\3\n\t\u00055\u0014q\r\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\u001c\u0004bB\u0016\u0002`\u0011\u0005\u0011\u0011\u000f\u000b\u0003\u0003;B!\"!\u0014\u0002`\u0005\u0005IQIA(\u0011)\t9(a\u0018\u0002\u0002\u0013\u0005\u0015\u0011P\u0001\u0006CB\u0004H.\u001f\u000b\b[\u0005m\u0014QPA@\u0011\u0019Y\u0012Q\u000fa\u0001;!11%!\u001eA\u0002uAaaJA;\u0001\u0004i\u0002BCAB\u0003?\n\t\u0011\"!\u0002\u0006\u00069QO\\1qa2LH\u0003BAD\u0003'\u0003RaDAE\u0003\u001bK1!a#\u0011\u0005\u0019y\u0005\u000f^5p]B1q\"a$\u001e;uI1!!%\u0011\u0005\u0019!V\u000f\u001d7fg!I\u0011QSAA\u0003\u0003\u0005\r!L\u0001\u0004q\u0012\u0002\u0004BCAM\u0003?\n\t\u0011\"\u0003\u0002\u001c\u0006Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\ti\nE\u0002~\u0003?K1!!)\u007f\u0005\u0019y%M[3di\u0002")
public class Vertex implements Product, Serializable
{
    private final float x;
    private final float y;
    private final float z;
    
    public static Option<Tuple3<Object, Object, Object>> unapply(final Vertex x$0) {
        return Vertex$.MODULE$.unapply(x$0);
    }
    
    public static Vertex apply(final float x, final float y, final float z) {
        return Vertex$.MODULE$.apply(x, y, z);
    }
    
    public static Function1<Tuple3<Object, Object, Object>, Vertex> tupled() {
        return (Function1<Tuple3<Object, Object, Object>, Vertex>)Vertex$.MODULE$.tupled();
    }
    
    public static Function1<Object, Function1<Object, Function1<Object, Vertex>>> curried() {
        return (Function1<Object, Function1<Object, Function1<Object, Vertex>>>)Vertex$.MODULE$.curried();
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
    
    public TVertex withTexture(final TextureAtlasSprite sprite, final UV uv) {
        return new TVertex(this.x(), this.y(), this.z(), sprite.func_94214_a((double)uv.u()), sprite.func_94207_b((double)uv.v()));
    }
    
    public Vertex applyTransformation(final ITransformation t) {
        final Vector4f tmp = new Vector4f(this.x(), this.y(), this.z(), 1.0f);
        t.getMatrix().transform((Tuple4f)tmp);
        if (Math.abs(tmp.w - 1.0f) > 1.0E-5) {
            tmp.scale(1.0f / tmp.w);
        }
        return new Vertex(tmp.x, tmp.y, tmp.z);
    }
    
    public Vertex transform(final Function1<Object, Object> transformation) {
        return new Vertex(transformation.apply$mcFF$sp(this.x()), transformation.apply$mcFF$sp(this.y()), transformation.apply$mcFF$sp(this.z()));
    }
    
    public Vertex copy(final float x, final float y, final float z) {
        return new Vertex(x, y, z);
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
    
    public String productPrefix() {
        return "Vertex";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToFloat(this.z());
            case 1 -> BoxesRunTime.boxToFloat(this.y());
            case 0 -> BoxesRunTime.boxToFloat(this.x());
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof Vertex;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.floatHash(this.x())), Statics.floatHash(this.y())), Statics.floatHash(this.z())), 3);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof Vertex) {
                final Vertex vertex = (Vertex)x$1;
                if (this.x() == vertex.x() && this.y() == vertex.y() && this.z() == vertex.z() && vertex.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public Vertex(final float x, final float y, final float z) {
        this.x = x;
        this.y = y;
        this.z = z;
        Product$class.$init$((Product)this);
    }
}
