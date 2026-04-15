// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import java.awt.Point;
import scala.Tuple2;
import scala.math.Numeric;
import scala.Function1;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015r!B\u0001\u0003\u0011\u0003Y\u0011a\u00029bG.\fw-\u001a\u0006\u0003\u0007\u0011\t1aZ;j\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001A\u0011A\"D\u0007\u0002\u0005\u0019)aB\u0001E\u0001\u001f\t9\u0001/Y2lC\u001e,7CA\u0007\u0011!\t\tB#D\u0001\u0013\u0015\u0005\u0019\u0012!B:dC2\f\u0017BA\u000b\u0013\u0005\u0019\te.\u001f*fM\")q#\u0004C\u00011\u00051A(\u001b8jiz\"\u0012aC\u0003\u000555\u00011D\u0001\u0003SK\u000e$\bc\u0001\u0007\u001d=%\u0011QD\u0001\u0002\t\u0005\u0006\u001cXMU3diB\u0011\u0011cH\u0005\u0003AI\u0011QA\u00127pCR,AAI\u0007\u0001G\t)\u0001k\\5oiB\u0019A\u0002\n\u0010\n\u0005\u0015\u0012!!\u0003\"bg\u0016\u0004v.\u001b8u\u0011\u00159S\u0002b\u0001)\u0003%\tw\u000f\u001e\u001aq_&tG\u000f\u0006\u0002*[A\u0019A\u0002\n\u0016\u0011\u0005EY\u0013B\u0001\u0017\u0013\u0005\rIe\u000e\u001e\u0005\u0006]\u0019\u0002\raL\u0001\u0002aB\u0011\u0001'N\u0007\u0002c)\u0011!gM\u0001\u0004C^$(\"\u0001\u001b\u0002\t)\fg/Y\u0005\u0003EEBQaN\u0007\u0005\u0004a\n\u0011\u0002]8j]R\u0014\u0014m\u001e;\u0015\u0005=J\u0004\"\u0002\u00187\u0001\u0004I\u0003\"B\u001e\u000e\t\u0007a\u0014a\u0003;va2,'\u0007]8j]R,\"!\u0010\"\u0015\u0005yBFCA L!\raA\u0005\u0011\t\u0003\u0003\nc\u0001\u0001B\u0003Du\t\u0007AIA\u0001U#\t)\u0005\n\u0005\u0002\u0012\r&\u0011qI\u0005\u0002\b\u001d>$\b.\u001b8h!\t\t\u0012*\u0003\u0002K%\t\u0019\u0011I\\=\t\u000f1S\u0014\u0011!a\u0002\u001b\u0006QQM^5eK:\u001cW\rJ\u0019\u0011\u00079+\u0006I\u0004\u0002P):\u0011\u0001kU\u0007\u0002#*\u0011!KC\u0001\u0007yI|w\u000e\u001e \n\u0003MI!!\u0001\n\n\u0005Y;&a\u0002(v[\u0016\u0014\u0018n\u0019\u0006\u0003\u0003IAQA\f\u001eA\u0002e\u0003B!\u0005.A\u0001&\u00111L\u0005\u0002\u0007)V\u0004H.\u001a\u001a\t\u000bukA1\u00010\u0002\u0019A|\u0017N\u001c;D_:4XM\u001d;\u0016\u0007}\u001b'\u000e\u0006\u0002a_R\u0019\u0011\r\u001a7\u0011\u00071!#\r\u0005\u0002BG\u0012)1\t\u0018b\u0001\t\")Q\r\u0018a\u0002M\u0006\ta\r\u0005\u0003\u0012O&\u0014\u0017B\u00015\u0013\u0005%1UO\\2uS>t\u0017\u0007\u0005\u0002BU\u0012)1\u000e\u0018b\u0001\t\n\t!\u000bC\u0003n9\u0002\u000fa.A\u0001o!\rqUK\u0019\u0005\u0006ar\u0003\r!]\u0001\u0002CB\u0019A\u0002J5\t\u000bMlA1\u0001;\u0002\u0017I,7\r^\"p]Z,'\u000f^\u000b\u0004kflHc\u0001<\u0002\u0002Q\u0019qO\u001f@\u0011\u00071a\u0002\u0010\u0005\u0002Bs\u0012)1I\u001db\u0001\t\")QM\u001da\u0002wB!\u0011c\u001a?y!\t\tU\u0010B\u0003le\n\u0007A\tC\u0003ne\u0002\u000fq\u0010E\u0002O+bDa\u0001\u001d:A\u0002\u0005\r\u0001c\u0001\u0007\u001dy\"9\u0011qA\u0007\u0005\u0002\u0005%\u0011\u0001\u0002*fGR$\u0012bGA\u0006\u0003\u001f\t\u0019\"a\u0006\t\u000f\u00055\u0011Q\u0001a\u0001=\u0005\t\u0001\u0010C\u0004\u0002\u0012\u0005\u0015\u0001\u0019\u0001\u0010\u0002\u0003eDq!!\u0006\u0002\u0006\u0001\u0007a$A\u0001x\u0011\u001d\tI\"!\u0002A\u0002y\t\u0011\u0001\u001b\u0005\b\u0003;iA\u0011AA\u0010\u0003\u0015\u0001v.\u001b8u)\u0015\u0019\u0013\u0011EA\u0012\u0011\u001d\ti!a\u0007A\u0002yAq!!\u0005\u0002\u001c\u0001\u0007a\u0004")
public final class package
{
    public static BasePoint<Object> Point(final float x, final float y) {
        return package$.MODULE$.Point(x, y);
    }
    
    public static BaseRect<Object> Rect(final float x, final float y, final float w, final float h) {
        return package$.MODULE$.Rect(x, y, w, h);
    }
    
    public static <T, R> BaseRect<T> rectConvert(final BaseRect<R> a, final Function1<R, T> f, final Numeric<T> n) {
        return package$.MODULE$.rectConvert(a, f, n);
    }
    
    public static <T, R> BasePoint<T> pointConvert(final BasePoint<R> a, final Function1<R, T> f, final Numeric<T> n) {
        return package$.MODULE$.pointConvert(a, f, n);
    }
    
    public static <T> BasePoint<T> tuple2point(final Tuple2<T, T> p2, final Numeric<T> evidence$1) {
        return package$.MODULE$.tuple2point(p2, evidence$1);
    }
    
    public static Point point2awt(final BasePoint<Object> p) {
        return package$.MODULE$.point2awt(p);
    }
    
    public static BasePoint<Object> awt2point(final Point p) {
        return package$.MODULE$.awt2point(p);
    }
}
