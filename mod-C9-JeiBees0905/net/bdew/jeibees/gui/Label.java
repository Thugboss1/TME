// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.gui;

import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001M4A!\u0001\u0002\u0001\u0017\t)A*\u00192fY*\u00111\u0001B\u0001\u0004OVL'BA\u0003\u0007\u0003\u001dQW-\u001b2fKNT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001\u0001\u0004\t\u0003\u001b9i\u0011AA\u0005\u0003\u001f\t\u0011ABU3dSB,w+\u001b3hKRD\u0011\"\u0005\u0001\u0003\u0002\u0003\u0006IA\u0005\r\u0002\u0003a\u0004\"a\u0005\f\u000e\u0003QQ\u0011!F\u0001\u0006g\u000e\fG.Y\u0005\u0003/Q\u00111!\u00138u\u0013\t\tb\u0002C\u0005\u001b\u0001\t\u0005\t\u0015!\u0003\u00137\u0005\t\u00110\u0003\u0002\u001b\u001d!AQ\u0004\u0001B\u0001B\u0003%a$\u0001\u0003uKb$\bCA\u0010#\u001d\t\u0019\u0002%\u0003\u0002\")\u00051\u0001K]3eK\u001aL!a\t\u0013\u0003\rM#(/\u001b8h\u0015\t\tC\u0003\u0003\u0005'\u0001\t\u0005\t\u0015!\u0003\u0013\u0003\u0015\u0019w\u000e\\8s\u0011!A\u0003A!A!\u0002\u0013I\u0013AB:iC\u0012|w\u000f\u0005\u0002\u0014U%\u00111\u0006\u0006\u0002\b\u0005>|G.Z1o\u0011!i\u0003A!A!\u0002\u0013q\u0013a\u0002;p_2$\u0016\u000e\u001d\t\u0004_]rbB\u0001\u00196\u001d\t\tD'D\u00013\u0015\t\u0019$\"\u0001\u0004=e>|GOP\u0005\u0002+%\u0011a\u0007F\u0001\ba\u0006\u001c7.Y4f\u0013\tA\u0014H\u0001\u0003MSN$(B\u0001\u001c\u0015\u0011\u0015Y\u0004\u0001\"\u0001=\u0003\u0019a\u0014N\\5u}Q9QHP A\u0003\n\u001b\u0005CA\u0007\u0001\u0011\u0015\t\"\b1\u0001\u0013\u0011\u0015Q\"\b1\u0001\u0013\u0011\u0015i\"\b1\u0001\u001f\u0011\u00151#\b1\u0001\u0013\u0011\u001dA#\b%AA\u0002%Bq!\f\u001e\u0011\u0002\u0003\u0007a\u0006C\u0003F\u0001\u0011\u0005c)\u0001\u0003ee\u0006<HcA$K\u0019B\u00111\u0003S\u0005\u0003\u0013R\u0011A!\u00168ji\")1\n\u0012a\u0001%\u0005\u0011Q\u000e\u001f\u0005\u0006\u001b\u0012\u0003\rAE\u0001\u0003[fDQa\u0014\u0001\u0005BA\u000bqa\u00197jG.,G\rF\u0002*#JCQa\u0013(A\u0002IAQ!\u0014(A\u0002IAQ\u0001\u0016\u0001\u0005BU\u000b!bZ3u)>|G\u000e^5q)\rqck\u0016\u0005\u0006\u0017N\u0003\rA\u0005\u0005\u0006\u001bN\u0003\rAE\u0004\b3\n\t\t\u0011#\u0001[\u0003\u0015a\u0015MY3m!\ti1LB\u0004\u0002\u0005\u0005\u0005\t\u0012\u0001/\u0014\u0005mk\u0006CA\n_\u0013\tyFC\u0001\u0004B]f\u0014VM\u001a\u0005\u0006wm#\t!\u0019\u000b\u00025\"91mWI\u0001\n\u0003!\u0017a\u0007\u0013mKN\u001c\u0018N\\5uI\u001d\u0014X-\u0019;fe\u0012\"WMZ1vYR$S'F\u0001fU\tIcmK\u0001h!\tAW.D\u0001j\u0015\tQ7.A\u0005v]\u000eDWmY6fI*\u0011A\u000eF\u0001\u000bC:tw\u000e^1uS>t\u0017B\u00018j\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\ban\u000b\n\u0011\"\u0001r\u0003m!C.Z:tS:LG\u000fJ4sK\u0006$XM\u001d\u0013eK\u001a\fW\u000f\u001c;%mU\t!O\u000b\u0002/M\u0002")
public class Label extends RecipeWidget
{
    private final String text;
    private final int color;
    private final boolean shadow;
    private final List<String> toolTip;
    
    public static List<String> $lessinit$greater$default$6() {
        return Label$.MODULE$.$lessinit$greater$default$6();
    }
    
    public static boolean $lessinit$greater$default$5() {
        return Label$.MODULE$.$lessinit$greater$default$5();
    }
    
    @Override
    public void draw(final int mx, final int my) {
        LabelHelper$.MODULE$.fontRenderer().func_175065_a(this.text, (float)super.x(), (float)super.y(), this.color, this.shadow);
    }
    
    @Override
    public boolean clicked(final int mx, final int my) {
        return false;
    }
    
    @Override
    public List<String> getTooltip(final int mx, final int my) {
        return this.toolTip;
    }
    
    public Label(final int x, final int y, final String text, final int color, final boolean shadow, final List<String> toolTip) {
        this.text = text;
        this.color = color;
        this.shadow = shadow;
        this.toolTip = toolTip;
        super(x, y, LabelHelper$.MODULE$.fontRenderer().func_78256_a(text), LabelHelper$.MODULE$.fontRenderer().field_78288_b);
    }
}
