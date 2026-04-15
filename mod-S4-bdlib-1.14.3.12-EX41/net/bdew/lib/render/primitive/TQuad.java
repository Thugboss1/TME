// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import net.minecraftforge.common.model.ITransformation;
import scala.Function1;
import scala.Tuple6;
import scala.Option;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005}h\u0001B\u0001\u0003\u00016\u0011Q\u0001V)vC\u0012T!a\u0001\u0003\u0002\u0013A\u0014\u0018.\\5uSZ,'BA\u0003\u0007\u0003\u0019\u0011XM\u001c3fe*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\b\u0015/A\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001a\u0004\"aD\u000b\n\u0005Y\u0001\"a\u0002)s_\u0012,8\r\u001e\t\u0003\u001faI!!\u0007\t\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011m\u0001!Q3A\u0005\u0002q\t\u0001B^3si\u0016DXm]\u000b\u0002;A\u0019adH\u0011\u000e\u0003\tI!\u0001\t\u0002\u0003\u000b1K7\u000f\u001e\u001b\u0011\u0005y\u0011\u0013BA\u0012\u0003\u0005\u001d!f+\u001a:uKbD\u0001\"\n\u0001\u0003\u0012\u0003\u0006I!H\u0001\nm\u0016\u0014H/\u001a=fg\u0002B\u0001b\n\u0001\u0003\u0016\u0004%\t\u0001K\u0001\u0005M\u0006\u001cW-F\u0001*!\tQs&D\u0001,\u0015\taS&\u0001\u0003vi&d'B\u0001\u0018\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u00021W\tQQI\\;n\r\u0006\u001c\u0017N\\4\t\u0011I\u0002!\u0011#Q\u0001\n%\nQAZ1dK\u0002B\u0001\u0002\u000e\u0001\u0003\u0016\u0004%\t!N\u0001\u0007gB\u0014\u0018\u000e^3\u0016\u0003Y\u0002\"a\u000e \u000e\u0003aR!!\u000f\u001e\u0002\u000fQ,\u0007\u0010^;sK*\u00111\bP\u0001\te\u0016tG-\u001a:fe*\u0011Q(L\u0001\u0007G2LWM\u001c;\n\u0005}B$A\u0005+fqR,(/Z!uY\u0006\u001c8\u000b\u001d:ji\u0016D\u0001\"\u0011\u0001\u0003\u0012\u0003\u0006IAN\u0001\bgB\u0014\u0018\u000e^3!\u0011!\u0019\u0005A!f\u0001\n\u0003!\u0015\u0001\u0002;j]R,\u0012!\u0012\t\u0003\u001f\u0019K!a\u0012\t\u0003\u0007%sG\u000f\u0003\u0005J\u0001\tE\t\u0015!\u0003F\u0003\u0015!\u0018N\u001c;!\u0011!Y\u0005A!f\u0001\n\u0003a\u0015aB:iC\u0012LgnZ\u000b\u0002\u001bB\u0011qBT\u0005\u0003\u001fB\u0011qAQ8pY\u0016\fg\u000e\u0003\u0005R\u0001\tE\t\u0015!\u0003N\u0003!\u0019\b.\u00193j]\u001e\u0004\u0003\u0002C*\u0001\u0005+\u0007I\u0011\u0001'\u0002\u001f\u0011LgMZ;tK2Kw\r\u001b;j]\u001eD\u0001\"\u0016\u0001\u0003\u0012\u0003\u0006I!T\u0001\u0011I&4g-^:f\u0019&<\u0007\u000e^5oO\u0002BQa\u0016\u0001\u0005\u0002a\u000ba\u0001P5oSRtDcB-[7rkfl\u0018\t\u0003=\u0001AQa\u0007,A\u0002uAQa\n,A\u0002%BQ\u0001\u000e,A\u0002YBqa\u0011,\u0011\u0002\u0003\u0007Q\tC\u0004L-B\u0005\t\u0019A'\t\u000fM3\u0006\u0013!a\u0001\u001b\")\u0011\r\u0001C\u0001E\u0006IAO]1og\u001a|'/\u001c\u000b\u00033\u000eDQ\u0001\u001a1A\u0002\u0015\f\u0011A\u001a\t\u0005\u001f\u0019\f\u0013%\u0003\u0002h!\tIa)\u001e8di&|g.\r\u0005\u0006S\u0002!\tA[\u0001\u0014CB\u0004H.\u001f+sC:\u001chm\u001c:nCRLwN\u001c\u000b\u00033.DQ\u0001\u001c5A\u00025\f\u0011\u0001\u001e\t\u0003]Vl\u0011a\u001c\u0006\u0003aF\fQ!\\8eK2T!A]:\u0002\r\r|W.\\8o\u0015\t!(\"\u0001\bnS:,7M]1gi\u001a|'oZ3\n\u0005Y|'aD%Ue\u0006t7OZ8s[\u0006$\u0018n\u001c8\t\u000fa\u0004\u0011\u0011!C\u0001s\u0006!1m\u001c9z)\u001dI&p\u001f?~}~DqaG<\u0011\u0002\u0003\u0007Q\u0004C\u0004(oB\u0005\t\u0019A\u0015\t\u000fQ:\b\u0013!a\u0001m!91i\u001eI\u0001\u0002\u0004)\u0005bB&x!\u0003\u0005\r!\u0014\u0005\b'^\u0004\n\u00111\u0001N\u0011%\t\u0019\u0001AI\u0001\n\u0003\t)!\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0005\u0005\u001d!fA\u000f\u0002\n-\u0012\u00111\u0002\t\u0005\u0003\u001b\t9\"\u0004\u0002\u0002\u0010)!\u0011\u0011CA\n\u0003%)hn\u00195fG.,GMC\u0002\u0002\u0016A\t!\"\u00198o_R\fG/[8o\u0013\u0011\tI\"a\u0004\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0005\u0002\u001e\u0001\t\n\u0011\"\u0001\u0002 \u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012TCAA\u0011U\rI\u0013\u0011\u0002\u0005\n\u0003K\u0001\u0011\u0013!C\u0001\u0003O\tabY8qs\u0012\"WMZ1vYR$3'\u0006\u0002\u0002*)\u001aa'!\u0003\t\u0013\u00055\u0002!%A\u0005\u0002\u0005=\u0012AD2paf$C-\u001a4bk2$H\u0005N\u000b\u0003\u0003cQ3!RA\u0005\u0011%\t)\u0004AI\u0001\n\u0003\t9$\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u001b\u0016\u0005\u0005e\"fA'\u0002\n!I\u0011Q\b\u0001\u0012\u0002\u0013\u0005\u0011qG\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00137\u0011%\t\t\u0005AA\u0001\n\u0003\n\u0019%A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0003\u0003\u000b\u0002B!a\u0012\u0002R5\u0011\u0011\u0011\n\u0006\u0005\u0003\u0017\ni%\u0001\u0003mC:<'BAA(\u0003\u0011Q\u0017M^1\n\t\u0005M\u0013\u0011\n\u0002\u0007'R\u0014\u0018N\\4\t\u0011\u0005]\u0003!!A\u0005\u0002\u0011\u000bA\u0002\u001d:pIV\u001cG/\u0011:jifD\u0011\"a\u0017\u0001\u0003\u0003%\t!!\u0018\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR!\u0011qLA3!\ry\u0011\u0011M\u0005\u0004\u0003G\u0002\"aA!os\"I\u0011qMA-\u0003\u0003\u0005\r!R\u0001\u0004q\u0012\n\u0004\"CA6\u0001\u0005\u0005I\u0011IA7\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014XCAA8!\u0019\t\t(a\u001e\u0002`5\u0011\u00111\u000f\u0006\u0004\u0003k\u0002\u0012AC2pY2,7\r^5p]&!\u0011\u0011PA:\u0005!IE/\u001a:bi>\u0014\b\"CA?\u0001\u0005\u0005I\u0011AA@\u0003!\u0019\u0017M\\#rk\u0006dGcA'\u0002\u0002\"Q\u0011qMA>\u0003\u0003\u0005\r!a\u0018\t\u0013\u0005\u0015\u0005!!A\u0005B\u0005\u001d\u0015\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003\u0015C\u0011\"a#\u0001\u0003\u0003%\t%!$\u0002\u0011Q|7\u000b\u001e:j]\u001e$\"!!\u0012\t\u0013\u0005E\u0005!!A\u0005B\u0005M\u0015AB3rk\u0006d7\u000fF\u0002N\u0003+C!\"a\u001a\u0002\u0010\u0006\u0005\t\u0019AA0\u000f%\tIJAA\u0001\u0012\u0003\tY*A\u0003U#V\fG\rE\u0002\u001f\u0003;3\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011qT\n\u0006\u0003;\u000b\tk\u0006\t\f\u0003G\u000bI+H\u00157\u000b6k\u0015,\u0004\u0002\u0002&*\u0019\u0011q\u0015\t\u0002\u000fI,h\u000e^5nK&!\u00111VAS\u0005E\t%m\u001d;sC\u000e$h)\u001e8di&|gN\u000e\u0005\b/\u0006uE\u0011AAX)\t\tY\n\u0003\u0006\u0002\f\u0006u\u0015\u0011!C#\u0003\u001bC!\"!.\u0002\u001e\u0006\u0005I\u0011QA\\\u0003\u0015\t\u0007\u000f\u001d7z)5I\u0016\u0011XA^\u0003{\u000by,!1\u0002D\"11$a-A\u0002uAaaJAZ\u0001\u0004I\u0003B\u0002\u001b\u00024\u0002\u0007a\u0007\u0003\u0005D\u0003g\u0003\n\u00111\u0001F\u0011!Y\u00151\u0017I\u0001\u0002\u0004i\u0005\u0002C*\u00024B\u0005\t\u0019A'\t\u0015\u0005\u001d\u0017QTA\u0001\n\u0003\u000bI-A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005-\u0017q\u001b\t\u0006\u001f\u00055\u0017\u0011[\u0005\u0004\u0003\u001f\u0004\"AB(qi&|g\u000eE\u0005\u0010\u0003'l\u0012FN#N\u001b&\u0019\u0011Q\u001b\t\u0003\rQ+\b\u000f\\37\u0011%\tI.!2\u0002\u0002\u0003\u0007\u0011,A\u0002yIAB!\"!8\u0002\u001eF\u0005I\u0011AA\u0018\u0003=\t\u0007\u000f\u001d7zI\u0011,g-Y;mi\u0012\"\u0004BCAq\u0003;\u000b\n\u0011\"\u0001\u00028\u0005y\u0011\r\u001d9ms\u0012\"WMZ1vYR$S\u0007\u0003\u0006\u0002f\u0006u\u0015\u0013!C\u0001\u0003o\tq\"\u00199qYf$C-\u001a4bk2$HE\u000e\u0005\u000b\u0003S\fi*%A\u0005\u0002\u0005=\u0012a\u0007\u0013mKN\u001c\u0018N\\5uI\u001d\u0014X-\u0019;fe\u0012\"WMZ1vYR$C\u0007\u0003\u0006\u0002n\u0006u\u0015\u0013!C\u0001\u0003o\t1\u0004\n7fgNLg.\u001b;%OJ,\u0017\r^3sI\u0011,g-Y;mi\u0012*\u0004BCAy\u0003;\u000b\n\u0011\"\u0001\u00028\u0005YB\u0005\\3tg&t\u0017\u000e\u001e\u0013he\u0016\fG/\u001a:%I\u00164\u0017-\u001e7uIYB!\"!>\u0002\u001e\u0006\u0005I\u0011BA|\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005e\b\u0003BA$\u0003wLA!!@\u0002J\t1qJ\u00196fGR\u0004")
public class TQuad implements Product, Serializable
{
    private final List4<TVertex> vertexes;
    private final EnumFacing face;
    private final TextureAtlasSprite sprite;
    private final int tint;
    private final boolean shading;
    private final boolean diffuseLighting;
    
    public static boolean $lessinit$greater$default$6() {
        return TQuad$.MODULE$.$lessinit$greater$default$6();
    }
    
    public static boolean $lessinit$greater$default$5() {
        return TQuad$.MODULE$.$lessinit$greater$default$5();
    }
    
    public static int $lessinit$greater$default$4() {
        return TQuad$.MODULE$.$lessinit$greater$default$4();
    }
    
    public static boolean apply$default$6() {
        return TQuad$.MODULE$.apply$default$6();
    }
    
    public static boolean apply$default$5() {
        return TQuad$.MODULE$.apply$default$5();
    }
    
    public static int apply$default$4() {
        return TQuad$.MODULE$.apply$default$4();
    }
    
    public static Option<Tuple6<List4<TVertex>, EnumFacing, TextureAtlasSprite, Object, Object, Object>> unapply(final TQuad x$0) {
        return TQuad$.MODULE$.unapply(x$0);
    }
    
    public static TQuad apply(final List4<TVertex> vertexes, final EnumFacing face, final TextureAtlasSprite sprite, final int tint, final boolean shading, final boolean diffuseLighting) {
        return TQuad$.MODULE$.apply(vertexes, face, sprite, tint, shading, diffuseLighting);
    }
    
    public static Function1<Tuple6<List4<TVertex>, EnumFacing, TextureAtlasSprite, Object, Object, Object>, TQuad> tupled() {
        return (Function1<Tuple6<List4<TVertex>, EnumFacing, TextureAtlasSprite, Object, Object, Object>, TQuad>)TQuad$.MODULE$.tupled();
    }
    
    public static Function1 curried() {
        return TQuad$.MODULE$.curried();
    }
    
    public List4<TVertex> vertexes() {
        return this.vertexes;
    }
    
    public EnumFacing face() {
        return this.face;
    }
    
    public TextureAtlasSprite sprite() {
        return this.sprite;
    }
    
    public int tint() {
        return this.tint;
    }
    
    public boolean shading() {
        return this.shading;
    }
    
    public boolean diffuseLighting() {
        return this.diffuseLighting;
    }
    
    public TQuad transform(final Function1<TVertex, TVertex> f) {
        return this.copy(this.vertexes().map(f), this.copy$default$2(), this.copy$default$3(), this.copy$default$4(), this.copy$default$5(), this.copy$default$6());
    }
    
    public TQuad applyTransformation(final ITransformation t) {
        return this.copy(this.vertexes().map((scala.Function1<TVertex, TVertex>)new TQuad$$anonfun$applyTransformation.TQuad$$anonfun$applyTransformation$2(this, t)), t.rotate(this.face()), this.copy$default$3(), this.copy$default$4(), this.copy$default$5(), this.copy$default$6());
    }
    
    public TQuad copy(final List4<TVertex> vertexes, final EnumFacing face, final TextureAtlasSprite sprite, final int tint, final boolean shading, final boolean diffuseLighting) {
        return new TQuad(vertexes, face, sprite, tint, shading, diffuseLighting);
    }
    
    public List4<TVertex> copy$default$1() {
        return this.vertexes();
    }
    
    public EnumFacing copy$default$2() {
        return this.face();
    }
    
    public TextureAtlasSprite copy$default$3() {
        return this.sprite();
    }
    
    public int copy$default$4() {
        return this.tint();
    }
    
    public boolean copy$default$5() {
        return this.shading();
    }
    
    public boolean copy$default$6() {
        return this.diffuseLighting();
    }
    
    public String productPrefix() {
        return "TQuad";
    }
    
    public int productArity() {
        return 6;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 5 -> BoxesRunTime.boxToBoolean(this.diffuseLighting());
            case 4 -> BoxesRunTime.boxToBoolean(this.shading());
            case 3 -> BoxesRunTime.boxToInteger(this.tint());
            case 2 -> this.sprite();
            case 1 -> this.face();
            case 0 -> this.vertexes();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof TQuad;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.vertexes())), Statics.anyHash((Object)this.face())), Statics.anyHash((Object)this.sprite())), this.tint()), this.shading() ? 1231 : 1237), this.diffuseLighting() ? 1231 : 1237), 6);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof TQuad) {
                final TQuad tQuad = (TQuad)x$1;
                final List4<TVertex> vertexes = this.vertexes();
                final List4<TVertex> vertexes2 = tQuad.vertexes();
                boolean b = false;
                Label_0177: {
                    Label_0176: {
                        if (vertexes == null) {
                            if (vertexes2 != null) {
                                break Label_0176;
                            }
                        }
                        else if (!vertexes.equals(vertexes2)) {
                            break Label_0176;
                        }
                        final EnumFacing face = this.face();
                        final EnumFacing face2 = tQuad.face();
                        if (face == null) {
                            if (face2 != null) {
                                break Label_0176;
                            }
                        }
                        else if (!face.equals(face2)) {
                            break Label_0176;
                        }
                        final TextureAtlasSprite sprite = this.sprite();
                        final TextureAtlasSprite sprite2 = tQuad.sprite();
                        if (sprite == null) {
                            if (sprite2 != null) {
                                break Label_0176;
                            }
                        }
                        else if (!sprite.equals(sprite2)) {
                            break Label_0176;
                        }
                        if (this.tint() == tQuad.tint() && this.shading() == tQuad.shading() && this.diffuseLighting() == tQuad.diffuseLighting() && tQuad.canEqual(this)) {
                            b = true;
                            break Label_0177;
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
    
    public TQuad(final List4<TVertex> vertexes, final EnumFacing face, final TextureAtlasSprite sprite, final int tint, final boolean shading, final boolean diffuseLighting) {
        this.vertexes = vertexes;
        this.face = face;
        this.sprite = sprite;
        this.tint = tint;
        this.shading = shading;
        this.diffuseLighting = diffuseLighting;
        Product$class.$init$((Product)this);
    }
}
