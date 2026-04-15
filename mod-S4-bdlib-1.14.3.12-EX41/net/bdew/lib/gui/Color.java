// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.Tuple3;
import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import scala.Predef$;
import scala.runtime.RichFloat$;
import net.bdew.lib.Misc$;
import org.lwjgl.opengl.GL11;
import scala.Tuple4;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u00055h\u0001B\u0001\u0003\u0001.\u0011QaQ8m_JT!a\u0001\u0003\u0002\u0007\u001d,\u0018N\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0005\u00011\u0011R\u0003\u0005\u0002\u000e!5\taBC\u0001\u0010\u0003\u0015\u00198-\u00197b\u0013\t\tbB\u0001\u0004B]f\u0014VM\u001a\t\u0003\u001bMI!\u0001\u0006\b\u0003\u000fA\u0013x\u000eZ;diB\u0011QBF\u0005\u0003/9\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001\"\u0007\u0001\u0003\u0016\u0004%\tAG\u0001\u0002eV\t1\u0004\u0005\u0002\u000e9%\u0011QD\u0004\u0002\u0006\r2|\u0017\r\u001e\u0005\t?\u0001\u0011\t\u0012)A\u00057\u0005\u0011!\u000f\t\u0005\tC\u0001\u0011)\u001a!C\u00015\u0005\tq\r\u0003\u0005$\u0001\tE\t\u0015!\u0003\u001c\u0003\t9\u0007\u0005\u0003\u0005&\u0001\tU\r\u0011\"\u0001\u001b\u0003\u0005\u0011\u0007\u0002C\u0014\u0001\u0005#\u0005\u000b\u0011B\u000e\u0002\u0005\t\u0004\u0003\u0002C\u0015\u0001\u0005+\u0007I\u0011\u0001\u000e\u0002\u0003\u0005D\u0001b\u000b\u0001\u0003\u0012\u0003\u0006IaG\u0001\u0003C\u0002BQ!\f\u0001\u0005\u00029\na\u0001P5oSRtD#B\u00182eM\"\u0004C\u0001\u0019\u0001\u001b\u0005\u0011\u0001\"B\r-\u0001\u0004Y\u0002\"B\u0011-\u0001\u0004Y\u0002\"B\u0013-\u0001\u0004Y\u0002bB\u0015-!\u0003\u0005\ra\u0007\u0005\u0006[\u0001!\tA\u000e\u000b\u0003_]BQ\u0001O\u001bA\u0002e\n\u0011a\u0019\t\u0006\u001biZ2dG\u0005\u0003w9\u0011a\u0001V;qY\u0016\u001c\u0004\"B\u0017\u0001\t\u0003iDCA\u0018?\u0011\u0015AD\b1\u0001@!\u0019i\u0001iG\u000e\u001c7%\u0011\u0011I\u0004\u0002\u0007)V\u0004H.\u001a\u001b\t\u000b\r\u0003A\u0011\u0001#\u0002\u0011\u0005\u001cG/\u001b<bi\u0016$\u0012!\u0012\t\u0003\u001b\u0019K!a\u0012\b\u0003\tUs\u0017\u000e\u001e\u0005\u0006\u0013\u0002!\tAS\u0001\u0007CN\f%k\u0012\"\u0016\u0003-\u0003\"!\u0004'\n\u00055s!aA%oi\")q\n\u0001C\u0001\u0015\u0006)\u0011m\u001d*H\u0005\"9\u0011\u000bAA\u0001\n\u0003\u0011\u0016\u0001B2paf$RaL*U+ZCq!\u0007)\u0011\u0002\u0003\u00071\u0004C\u0004\"!B\u0005\t\u0019A\u000e\t\u000f\u0015\u0002\u0006\u0013!a\u00017!9\u0011\u0006\u0015I\u0001\u0002\u0004Y\u0002b\u0002-\u0001#\u0003%\t!W\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005Q&FA\u000e\\W\u0005a\u0006CA/c\u001b\u0005q&BA0a\u0003%)hn\u00195fG.,GM\u0003\u0002b\u001d\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005\rt&!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9Q\rAI\u0001\n\u0003I\u0016AD2paf$C-\u001a4bk2$HE\r\u0005\bO\u0002\t\n\u0011\"\u0001Z\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIMBq!\u001b\u0001\u0012\u0002\u0013\u0005\u0011,\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001b\t\u000f-\u0004\u0011\u0011!C!Y\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012!\u001c\t\u0003]Nl\u0011a\u001c\u0006\u0003aF\fA\u0001\\1oO*\t!/\u0001\u0003kCZ\f\u0017B\u0001;p\u0005\u0019\u0019FO]5oO\"9a\u000fAA\u0001\n\u0003Q\u0015\u0001\u00049s_\u0012,8\r^!sSRL\bb\u0002=\u0001\u0003\u0003%\t!_\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\tQX\u0010\u0005\u0002\u000ew&\u0011AP\u0004\u0002\u0004\u0003:L\bb\u0002@x\u0003\u0003\u0005\raS\u0001\u0004q\u0012\n\u0004\"CA\u0001\u0001\u0005\u0005I\u0011IA\u0002\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014XCAA\u0003!\u0015\t9!!\u0004{\u001b\t\tIAC\u0002\u0002\f9\t!bY8mY\u0016\u001cG/[8o\u0013\u0011\ty!!\u0003\u0003\u0011%#XM]1u_JD\u0011\"a\u0005\u0001\u0003\u0003%\t!!\u0006\u0002\u0011\r\fg.R9vC2$B!a\u0006\u0002\u001eA\u0019Q\"!\u0007\n\u0007\u0005maBA\u0004C_>dW-\u00198\t\u0011y\f\t\"!AA\u0002iD\u0011\"!\t\u0001\u0003\u0003%\t%a\t\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012a\u0013\u0005\n\u0003O\u0001\u0011\u0011!C!\u0003S\t\u0001\u0002^8TiJLgn\u001a\u000b\u0002[\"I\u0011Q\u0006\u0001\u0002\u0002\u0013\u0005\u0013qF\u0001\u0007KF,\u0018\r\\:\u0015\t\u0005]\u0011\u0011\u0007\u0005\t}\u0006-\u0012\u0011!a\u0001u\u001e9\u0011Q\u0007\u0002\t\u0002\u0005]\u0012!B\"pY>\u0014\bc\u0001\u0019\u0002:\u00191\u0011A\u0001E\u0001\u0003w\u0019B!!\u000f\r+!9Q&!\u000f\u0005\u0002\u0005}BCAA\u001c\u0011!\t\u0019%!\u000f\u0005\u0002\u0005\u0015\u0013a\u00024s_6\u0014vI\u0011\u000b\n_\u0005\u001d\u0013\u0011JA&\u0003\u001bBa!GA!\u0001\u0004Y\u0005BB\u0011\u0002B\u0001\u00071\n\u0003\u0004&\u0003\u0003\u0002\ra\u0013\u0005\tS\u0005\u0005\u0003\u0013!a\u0001\u0017\"A\u0011\u0011KA\u001d\t\u0003\t\u0019&A\u0004ge>l\u0017J\u001c;\u0015\u0007=\n)\u0006C\u0004\u0002X\u0005=\u0003\u0019A&\u0002\u0003YD!\"a\u0017\u0002:\t\u0007IQAA/\u0003\u00159\b.\u001b;f+\u0005y\u0003\u0002CA1\u0003s\u0001\u000bQB\u0018\u0002\r]D\u0017\u000e^3!\u0011)\t)'!\u000fC\u0002\u0013\u0015\u0011QL\u0001\u0006E2\f7m\u001b\u0005\t\u0003S\nI\u0004)A\u0007_\u00051!\r\\1dW\u0002B!\"!\u001c\u0002:\t\u0007IQAA/\u0003\r\u0011X\r\u001a\u0005\t\u0003c\nI\u0004)A\u0007_\u0005!!/\u001a3!\u0011)\t)(!\u000fC\u0002\u0013\u0015\u0011QL\u0001\u0006OJ,WM\u001c\u0005\t\u0003s\nI\u0004)A\u0007_\u00051qM]3f]\u0002B!\"! \u0002:\t\u0007IQAA/\u0003\u0011\u0011G.^3\t\u0011\u0005\u0005\u0015\u0011\bQ\u0001\u000e=\nQA\u00197vK\u0002B!\"!\"\u0002:\t\u0007IQAA/\u0003\u0019IX\r\u001c7po\"A\u0011\u0011RA\u001dA\u00035q&A\u0004zK2dwn\u001e\u0011\t\u0015\u00055\u0015\u0011\bb\u0001\n\u000b\ti&\u0001\u0003ds\u0006t\u0007\u0002CAI\u0003s\u0001\u000bQB\u0018\u0002\u000b\rL\u0018M\u001c\u0011\t\u0015\u0005U\u0015\u0011\bb\u0001\n\u000b\ti&A\u0004nC\u001e,g\u000e^1\t\u0011\u0005e\u0015\u0011\bQ\u0001\u000e=\n\u0001\"\\1hK:$\u0018\r\t\u0005\u000b\u0003;\u000bID1A\u0005\u0006\u0005u\u0013\u0001B4sCfD\u0001\"!)\u0002:\u0001\u0006iaL\u0001\u0006OJ\f\u0017\u0010\t\u0005\u000b\u0003K\u000bID1A\u0005\u0006\u0005u\u0013!\u00037jO\"$xI]1z\u0011!\tI+!\u000f!\u0002\u001by\u0013A\u00037jO\"$xI]1zA!Q\u0011QVA\u001d\u0005\u0004%)!!\u0018\u0002\u0011\u0011\f'o[$sCfD\u0001\"!-\u0002:\u0001\u0006iaL\u0001\nI\u0006\u00148n\u0012:bs\u0002B!\"!.\u0002:\u0005\u0005I\u0011QA\\\u0003\u0015\t\u0007\u000f\u001d7z)%y\u0013\u0011XA^\u0003{\u000by\f\u0003\u0004\u001a\u0003g\u0003\ra\u0007\u0005\u0007C\u0005M\u0006\u0019A\u000e\t\r\u0015\n\u0019\f1\u0001\u001c\u0011!I\u00131\u0017I\u0001\u0002\u0004Y\u0002BCAb\u0003s\t\t\u0011\"!\u0002F\u00069QO\\1qa2LH\u0003BAd\u0003\u001b\u0004B!DAe\u007f%\u0019\u00111\u001a\b\u0003\r=\u0003H/[8o\u0011%\ty-!1\u0002\u0002\u0003\u0007q&A\u0002yIAB\u0011\"a5\u0002:E\u0005I\u0011A-\u00027\u0011bWm]:j]&$He\u001a:fCR,'\u000f\n3fM\u0006,H\u000e\u001e\u00135\u0011%\t9.!\u000f\u0012\u0002\u0013\u0005\u0011,A\bbaBd\u0017\u0010\n3fM\u0006,H\u000e\u001e\u00135\u0011)\tY.!\u000f\u0012\u0002\u0013\u0005\u0011Q\\\u0001\u0012MJ|WNU$CI\u0011,g-Y;mi\u0012\"TCAApU\tY5\f\u0003\u0006\u0002d\u0006e\u0012\u0011!C\u0005\u0003K\f1B]3bIJ+7o\u001c7wKR\u0011\u0011q\u001d\t\u0004]\u0006%\u0018bAAv_\n1qJ\u00196fGR\u0004")
public class Color implements Product, Serializable
{
    private final float r;
    private final float g;
    private final float b;
    private final float a;
    
    public static int fromRGB$default$4() {
        return Color$.MODULE$.fromRGB$default$4();
    }
    
    public static float apply$default$4() {
        return Color$.MODULE$.apply$default$4();
    }
    
    public static float $lessinit$greater$default$4() {
        return Color$.MODULE$.$lessinit$greater$default$4();
    }
    
    public static Option<Tuple4<Object, Object, Object, Object>> unapply(final Color x$0) {
        return Color$.MODULE$.unapply(x$0);
    }
    
    public static Color apply(final float r, final float g, final float b, final float a) {
        return Color$.MODULE$.apply(r, g, b, a);
    }
    
    public static Color darkGray() {
        return Color$.MODULE$.darkGray();
    }
    
    public static Color lightGray() {
        return Color$.MODULE$.lightGray();
    }
    
    public static Color gray() {
        return Color$.MODULE$.gray();
    }
    
    public static Color magenta() {
        return Color$.MODULE$.magenta();
    }
    
    public static Color cyan() {
        return Color$.MODULE$.cyan();
    }
    
    public static Color yellow() {
        return Color$.MODULE$.yellow();
    }
    
    public static Color blue() {
        return Color$.MODULE$.blue();
    }
    
    public static Color green() {
        return Color$.MODULE$.green();
    }
    
    public static Color red() {
        return Color$.MODULE$.red();
    }
    
    public static Color black() {
        return Color$.MODULE$.black();
    }
    
    public static Color white() {
        return Color$.MODULE$.white();
    }
    
    public static Color fromInt(final int v) {
        return Color$.MODULE$.fromInt(v);
    }
    
    public static Color fromRGB(final int r, final int g, final int b, final int a) {
        return Color$.MODULE$.fromRGB(r, g, b, a);
    }
    
    public float r() {
        return this.r;
    }
    
    public float g() {
        return this.g;
    }
    
    public float b() {
        return this.b;
    }
    
    public float a() {
        return this.a;
    }
    
    public void activate() {
        GL11.glColor4f(this.r(), this.g(), this.b(), this.a());
    }
    
    public int asARGB() {
        return BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(this.a() * 255))), BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger(255), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$)) << 24 | BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(this.r() * 255))), BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger(255), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$)) << 16 | BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(this.g() * 255))), BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger(255), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$)) << 8 | BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(this.b() * 255))), BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger(255), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$));
    }
    
    public int asRGB() {
        return BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(this.r() * 255))), BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger(255), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$)) << 16 | BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(this.g() * 255))), BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger(255), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$)) << 8 | BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(this.b() * 255))), BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger(255), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$));
    }
    
    public Color copy(final float r, final float g, final float b, final float a) {
        return new Color(r, g, b, a);
    }
    
    public float copy$default$1() {
        return this.r();
    }
    
    public float copy$default$2() {
        return this.g();
    }
    
    public float copy$default$3() {
        return this.b();
    }
    
    public float copy$default$4() {
        return this.a();
    }
    
    public String productPrefix() {
        return "Color";
    }
    
    public int productArity() {
        return 4;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 3 -> BoxesRunTime.boxToFloat(this.a());
            case 2 -> BoxesRunTime.boxToFloat(this.b());
            case 1 -> BoxesRunTime.boxToFloat(this.g());
            case 0 -> BoxesRunTime.boxToFloat(this.r());
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof Color;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.floatHash(this.r())), Statics.floatHash(this.g())), Statics.floatHash(this.b())), Statics.floatHash(this.a())), 4);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof Color) {
                final Color color = (Color)x$1;
                if (this.r() == color.r() && this.g() == color.g() && this.b() == color.b() && this.a() == color.a() && color.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public Color(final float r, final float g, final float b, final float a) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
        Product$class.$init$((Product)this);
    }
    
    public Color(final Tuple3<Object, Object, Object> c) {
        this(BoxesRunTime.unboxToFloat(c._1()), BoxesRunTime.unboxToFloat(c._2()), BoxesRunTime.unboxToFloat(c._3()), Color$.MODULE$.$lessinit$greater$default$4());
    }
    
    public Color(final Tuple4<Object, Object, Object, Object> c) {
        this(BoxesRunTime.unboxToFloat(c._1()), BoxesRunTime.unboxToFloat(c._2()), BoxesRunTime.unboxToFloat(c._3()), BoxesRunTime.unboxToFloat(c._4()));
    }
}
