// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.gui;

import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00014A!\u0001\u0002\u0001\u0017\tiA*\u00192fY\u000e+g\u000e^3sK\u0012T!a\u0001\u0003\u0002\u0007\u001d,\u0018N\u0003\u0002\u0006\r\u00059!.Z5cK\u0016\u001c(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019\"\u0001\u0001\u0007\u0011\u00055qQ\"\u0001\u0002\n\u0005=\u0011!!\u0002'bE\u0016d\u0007\u0002C\t\u0001\u0005\u0003\u0005\u000b\u0011\u0002\n\u0002\u0003a\u0004\"a\u0005\f\u000e\u0003QQ\u0011!F\u0001\u0006g\u000e\fG.Y\u0005\u0003/Q\u00111!\u00138u\u0011%I\u0002A!A!\u0002\u0013\u0011\"$A\u0001z\u0013\tI2$\u0003\u0002\u001d\u0005\ta!+Z2ja\u0016<\u0016\u000eZ4fi\"Aa\u0004\u0001B\u0001B\u0003%q$\u0001\u0003uKb$\bC\u0001\u0011$\u001d\t\u0019\u0012%\u0003\u0002#)\u00051\u0001K]3eK\u001aL!\u0001J\u0013\u0003\rM#(/\u001b8h\u0015\t\u0011C\u0003\u0003\u0005(\u0001\t\u0005\t\u0015!\u0003\u0013\u0003\u0015\u0019w\u000e\\8s\u0011!I\u0003A!A!\u0002\u0013Q\u0013AB:iC\u0012|w\u000f\u0005\u0002\u0014W%\u0011A\u0006\u0006\u0002\b\u0005>|G.Z1o\u0011!q\u0003A!A!\u0002\u0013y\u0013a\u0002;p_2$\u0016\u000e\u001d\t\u0004aazbBA\u00197\u001d\t\u0011T'D\u00014\u0015\t!$\"\u0001\u0004=e>|GOP\u0005\u0002+%\u0011q\u0007F\u0001\ba\u0006\u001c7.Y4f\u0013\tI$H\u0001\u0003MSN$(BA\u001c\u0015\u0011\u0015a\u0004\u0001\"\u0001>\u0003\u0019a\u0014N\\5u}Q9ah\u0010!B\u0005\u000e#\u0005CA\u0007\u0001\u0011\u0015\t2\b1\u0001\u0013\u0011\u0015I2\b1\u0001\u0013\u0011\u0015q2\b1\u0001 \u0011\u001593\b1\u0001\u0013\u0011\u001dI3\b%AA\u0002)BqAL\u001e\u0011\u0002\u0003\u0007qfB\u0004G\u0005\u0005\u0005\t\u0012A$\u0002\u001b1\u000b'-\u001a7DK:$XM]3e!\ti\u0001JB\u0004\u0002\u0005\u0005\u0005\t\u0012A%\u0014\u0005!S\u0005CA\nL\u0013\taEC\u0001\u0004B]f\u0014VM\u001a\u0005\u0006y!#\tA\u0014\u000b\u0002\u000f\"9\u0001\u000bSI\u0001\n\u0003\t\u0016a\u0007\u0013mKN\u001c\u0018N\\5uI\u001d\u0014X-\u0019;fe\u0012\"WMZ1vYR$S'F\u0001SU\tQ3kK\u0001U!\t)&,D\u0001W\u0015\t9\u0006,A\u0005v]\u000eDWmY6fI*\u0011\u0011\fF\u0001\u000bC:tw\u000e^1uS>t\u0017BA.W\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b;\"\u000b\n\u0011\"\u0001_\u0003m!C.Z:tS:LG\u000fJ4sK\u0006$XM\u001d\u0013eK\u001a\fW\u000f\u001c;%mU\tqL\u000b\u00020'\u0002")
public class LabelCentered extends Label
{
    public static List<String> $lessinit$greater$default$6() {
        return LabelCentered$.MODULE$.$lessinit$greater$default$6();
    }
    
    public static boolean $lessinit$greater$default$5() {
        return LabelCentered$.MODULE$.$lessinit$greater$default$5();
    }
    
    public LabelCentered(final int x, final int y, final String text, final int color, final boolean shadow, final List<String> toolTip) {
        super(x - LabelHelper$.MODULE$.fontRenderer().func_78256_a(text) / 2, y, text, color, shadow, toolTip);
    }
}
