// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.collection.immutable.IndexedSeq$;
import scala.Predef$;
import scala.runtime.RichInt$;
import scala.collection.IndexedSeq;
import scala.Tuple2;
import scala.Option;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005=d\u0001B\u0001\u0003\u00016\u0011q\u0001V3yiV\u0014XM\u0003\u0002\u0004\t\u0005I\u0001O]5nSRLg/\u001a\u0006\u0003\u000b\u0019\taA]3oI\u0016\u0014(BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0003\u0001\u001dQ9\u0002CA\b\u0013\u001b\u0005\u0001\"\"A\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005M\u0001\"AB!osJ+g\r\u0005\u0002\u0010+%\u0011a\u0003\u0005\u0002\b!J|G-^2u!\ty\u0001$\u0003\u0002\u001a!\ta1+\u001a:jC2L'0\u00192mK\"A1\u0004\u0001BK\u0002\u0013\u0005A$\u0001\u0004taJLG/Z\u000b\u0002;A\u0011adJ\u0007\u0002?)\u0011\u0001%I\u0001\bi\u0016DH/\u001e:f\u0015\t\u00113%\u0001\u0005sK:$WM]3s\u0015\t!S%\u0001\u0004dY&,g\u000e\u001e\u0006\u0003M)\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005!z\"A\u0005+fqR,(/Z!uY\u0006\u001c8\u000b\u001d:ji\u0016D\u0001B\u000b\u0001\u0003\u0012\u0003\u0006I!H\u0001\bgB\u0014\u0018\u000e^3!\u0011!a\u0003A!f\u0001\n\u0003i\u0013AA;w+\u0005q\u0003cA\u00181e5\t!!\u0003\u00022\u0005\t)A*[:uiA\u0011qfM\u0005\u0003i\t\u0011!!\u0016,\t\u0011Y\u0002!\u0011#Q\u0001\n9\n1!\u001e<!\u0011\u0015A\u0004\u0001\"\u0001:\u0003\u0019a\u0014N\\5u}Q\u0019!h\u000f\u001f\u0011\u0005=\u0002\u0001\"B\u000e8\u0001\u0004i\u0002\"\u0002\u00178\u0001\u0004q\u0003\"\u0002 \u0001\t\u0003y\u0014A\u0002:pi\u0006$X\r\u0006\u0002;\u0001\")\u0011)\u0010a\u0001\u0005\u0006\ta\u000e\u0005\u0002\u0010\u0007&\u0011A\t\u0005\u0002\u0004\u0013:$\b\"\u0002$\u0001\t\u00039\u0015!\u0005:fM2,7\r\u001e%pe&TxN\u001c;bYR\t!\bC\u0003J\u0001\u0011\u0005q)A\bsK\u001adWm\u0019;WKJ$\u0018nY1m\u0011\u001dY\u0005!!A\u0005\u00021\u000bAaY8qsR\u0019!(\u0014(\t\u000fmQ\u0005\u0013!a\u0001;!9AF\u0013I\u0001\u0002\u0004q\u0003b\u0002)\u0001#\u0003%\t!U\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005\u0011&FA\u000fTW\u0005!\u0006CA+[\u001b\u00051&BA,Y\u0003%)hn\u00195fG.,GM\u0003\u0002Z!\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005m3&!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9Q\fAI\u0001\n\u0003q\u0016AD2paf$C-\u001a4bk2$HEM\u000b\u0002?*\u0012af\u0015\u0005\bC\u0002\t\t\u0011\"\u0011c\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\t1\r\u0005\u0002eS6\tQM\u0003\u0002gO\u0006!A.\u00198h\u0015\u0005A\u0017\u0001\u00026bm\u0006L!A[3\u0003\rM#(/\u001b8h\u0011\u001da\u0007!!A\u0005\u00025\fA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012A\u0011\u0005\b_\u0002\t\t\u0011\"\u0001q\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"!\u001d;\u0011\u0005=\u0011\u0018BA:\u0011\u0005\r\te.\u001f\u0005\bk:\f\t\u00111\u0001C\u0003\rAH%\r\u0005\bo\u0002\t\t\u0011\"\u0011y\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#A=\u0011\u0007il\u0018/D\u0001|\u0015\ta\b#\u0001\u0006d_2dWm\u0019;j_:L!A`>\u0003\u0011%#XM]1u_JD\u0011\"!\u0001\u0001\u0003\u0003%\t!a\u0001\u0002\u0011\r\fg.R9vC2$B!!\u0002\u0002\fA\u0019q\"a\u0002\n\u0007\u0005%\u0001CA\u0004C_>dW-\u00198\t\u000fU|\u0018\u0011!a\u0001c\"I\u0011q\u0002\u0001\u0002\u0002\u0013\u0005\u0013\u0011C\u0001\tQ\u0006\u001c\bnQ8eKR\t!\tC\u0005\u0002\u0016\u0001\t\t\u0011\"\u0011\u0002\u0018\u0005AAo\\*ue&tw\rF\u0001d\u0011%\tY\u0002AA\u0001\n\u0003\ni\"\u0001\u0004fcV\fGn\u001d\u000b\u0005\u0003\u000b\ty\u0002\u0003\u0005v\u00033\t\t\u00111\u0001r\u000f\u001d\t\u0019C\u0001E\u0001\u0003K\tq\u0001V3yiV\u0014X\rE\u00020\u0003O1a!\u0001\u0002\t\u0002\u0005%2\u0003BA\u0014\u001d]Aq\u0001OA\u0014\t\u0003\ti\u0003\u0006\u0002\u0002&!A\u0011\u0011GA\u0014\t\u0003\t\u0019$A\u0003baBd\u0017\u0010F\u0002;\u0003kAaaGA\u0018\u0001\u0004i\u0002\u0002CA\u0019\u0003O!\t!!\u000f\u0015\u000fi\nY$!\u0010\u0002B!11$a\u000eA\u0002uAq!a\u0010\u00028\u0001\u0007!'A\u0002vmFBq!a\u0011\u00028\u0001\u0007!'A\u0002vmJB!\"!\r\u0002(\u0005\u0005I\u0011QA$)\u0015Q\u0014\u0011JA&\u0011\u0019Y\u0012Q\ta\u0001;!1A&!\u0012A\u00029B!\"a\u0014\u0002(\u0005\u0005I\u0011QA)\u0003\u001d)h.\u00199qYf$B!a\u0015\u0002`A)q\"!\u0016\u0002Z%\u0019\u0011q\u000b\t\u0003\r=\u0003H/[8o!\u0015y\u00111L\u000f/\u0013\r\ti\u0006\u0005\u0002\u0007)V\u0004H.\u001a\u001a\t\u0013\u0005\u0005\u0014QJA\u0001\u0002\u0004Q\u0014a\u0001=%a!Q\u0011QMA\u0014\u0003\u0003%I!a\u001a\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003S\u00022\u0001ZA6\u0013\r\ti'\u001a\u0002\u0007\u001f\nTWm\u0019;")
public class Texture implements Product, Serializable
{
    private final TextureAtlasSprite sprite;
    private final List4<UV> uv;
    
    public static Option<Tuple2<TextureAtlasSprite, List4<UV>>> unapply(final Texture x$0) {
        return Texture$.MODULE$.unapply(x$0);
    }
    
    public static Texture apply(final TextureAtlasSprite sprite, final List4<UV> uv) {
        return Texture$.MODULE$.apply(sprite, uv);
    }
    
    public static Texture apply(final TextureAtlasSprite sprite, final UV uv1, final UV uv2) {
        return Texture$.MODULE$.apply(sprite, uv1, uv2);
    }
    
    public static Texture apply(final TextureAtlasSprite sprite) {
        return Texture$.MODULE$.apply(sprite);
    }
    
    public TextureAtlasSprite sprite() {
        return this.sprite;
    }
    
    public List4<UV> uv() {
        return this.uv;
    }
    
    public Texture rotate(final int n) {
        final List4 x$1 = List4$.MODULE$.apply((scala.collection.IndexedSeq<Object>)RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), 4).map((Function1)new Texture$$anonfun.Texture$$anonfun$1(this, n), IndexedSeq$.MODULE$.canBuildFrom()));
        final TextureAtlasSprite x$2 = this.copy$default$1();
        return this.copy(x$2, x$1);
    }
    
    public Texture reflectHorizontal() {
        final List4 x$3 = new List4((T)this.uv().v4(), (T)this.uv().v3(), (T)this.uv().v2(), (T)this.uv().v1());
        final TextureAtlasSprite x$4 = this.copy$default$1();
        return this.copy(x$4, x$3);
    }
    
    public Texture reflectVertical() {
        final List4 x$5 = new List4((T)this.uv().v2(), (T)this.uv().v1(), (T)this.uv().v4(), (T)this.uv().v3());
        final TextureAtlasSprite x$6 = this.copy$default$1();
        return this.copy(x$6, x$5);
    }
    
    public Texture copy(final TextureAtlasSprite sprite, final List4<UV> uv) {
        return new Texture(sprite, uv);
    }
    
    public TextureAtlasSprite copy$default$1() {
        return this.sprite();
    }
    
    public List4<UV> copy$default$2() {
        return this.uv();
    }
    
    public String productPrefix() {
        return "Texture";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.uv();
            case 0 -> this.sprite();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof Texture;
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
            if (x$1 instanceof Texture) {
                final Texture texture = (Texture)x$1;
                final TextureAtlasSprite sprite = this.sprite();
                final TextureAtlasSprite sprite2 = texture.sprite();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (sprite == null) {
                            if (sprite2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!sprite.equals(sprite2)) {
                            break Label_0108;
                        }
                        final List4<UV> uv = this.uv();
                        final List4<UV> uv2 = texture.uv();
                        if (uv == null) {
                            if (uv2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!uv.equals(uv2)) {
                            break Label_0108;
                        }
                        if (texture.canEqual(this)) {
                            b = true;
                            break Label_0109;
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
    
    public Texture(final TextureAtlasSprite sprite, final List4<UV> uv) {
        this.sprite = sprite;
        this.uv = uv;
        Product$class.$init$((Product)this);
    }
}
