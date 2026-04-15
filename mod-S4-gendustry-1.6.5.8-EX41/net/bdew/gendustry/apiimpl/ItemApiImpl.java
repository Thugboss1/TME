// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.apiimpl;

import forestry.api.genetics.IGenome;
import net.bdew.gendustry.api.items.IGeneSample;
import java.util.List;
import net.bdew.gendustry.forestry.GeneSampleInfo;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001%<Q!\u0001\u0002\t\u0002-\t1\"\u0013;f[\u0006\u0003\u0018.S7qY*\u00111\u0001B\u0001\bCBL\u0017.\u001c9m\u0015\t)a!A\u0005hK:$Wo\u001d;ss*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001!\taQ\"D\u0001\u0003\r\u0015q!\u0001#\u0001\u0010\u0005-IE/Z7Ba&LU\u000e\u001d7\u0014\u00075\u0001\u0002\u0004\u0005\u0002\u0012-5\t!C\u0003\u0002\u0014)\u0005!A.\u00198h\u0015\u0005)\u0012\u0001\u00026bm\u0006L!a\u0006\n\u0003\r=\u0013'.Z2u!\tIb$D\u0001\u001b\u0015\tYB$A\u0003ji\u0016l7O\u0003\u0002\u001e\t\u0005\u0019\u0011\r]5\n\u0005}Q\"\u0001C%Ji\u0016l\u0017\tU%\t\u000b\u0005jA\u0011\u0001\u0012\u0002\rqJg.\u001b;?)\u0005Y\u0001\"\u0002\u0013\u000e\t\u0003*\u0013!D5t\u000b6\u0004H/_*b[BdW\r\u0006\u0002'YA\u0011qEK\u0007\u0002Q)\t\u0011&A\u0003tG\u0006d\u0017-\u0003\u0002,Q\t9!i\\8mK\u0006t\u0007\"B\u0017$\u0001\u0004q\u0013!B:uC\u000e\\\u0007CA\u00185\u001b\u0005\u0001$BA\u00193\u0003\u0011IG/Z7\u000b\u0005MB\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t)\u0004GA\u0005Ji\u0016l7\u000b^1dW\")q'\u0004C!q\u0005a\u0011n\u001d$vY2\u001c\u0016-\u001c9mKR\u0011a%\u000f\u0005\u0006[Y\u0002\rA\f\u0005\u0006w5!\t\u0005P\u0001\u0010SN,U\u000e\u001d;z)\u0016l\u0007\u000f\\1uKR\u0011a%\u0010\u0005\u0006[i\u0002\rA\f\u0005\u0006\u007f5!\t\u0005Q\u0001\u000fSN4U\u000f\u001c7UK6\u0004H.\u0019;f)\t1\u0013\tC\u0003.}\u0001\u0007a\u0006C\u0003D\u001b\u0011\u0005C)\u0001\njg\u000e{W\u000e\u001d7fi\u0016$V-\u001c9mCR,GC\u0001\u0014F\u0011\u0015i#\t1\u0001/\u0011\u00159U\u0002\"\u0011I\u0003E9W\r\u001e+f[Bd\u0017\r^3HK:|W.\u001a\u000b\u0003\u0013J\u0003\"A\u0013)\u000e\u0003-S!\u0001T'\u0002\u0011\u001d,g.\u001a;jGNT!!\b(\u000b\u0003=\u000b\u0001BZ8sKN$(/_\u0005\u0003#.\u0013q!S$f]>lW\rC\u0003.\r\u0002\u0007a\u0006C\u0003U\u001b\u0011\u0005S+\u0001\nhKR$V-\u001c9mCR,7+Y7qY\u0016\u001cHC\u0001,`!\r9&\fX\u0007\u00021*\u0011\u0011\fF\u0001\u0005kRLG.\u0003\u0002\\1\n!A*[:u!\tIR,\u0003\u0002_5\tY\u0011jR3oKN\u000bW\u000e\u001d7f\u0011\u0015i3\u000b1\u0001/\u0011\u0015\tW\u0002\"\u0011c\u000359W\r^*b[BdW-\u00138g_R\u00111\r\u001b\t\u0003I\u001al\u0011!\u001a\u0006\u0003\u001f\u0012I!aZ3\u0003\u001d\u001d+g.Z*b[BdW-\u00138g_\")Q\u0006\u0019a\u0001]\u0001")
public final class ItemApiImpl
{
    public static GeneSampleInfo getSampleInfo(final ItemStack stack) {
        return ItemApiImpl$.MODULE$.getSampleInfo(stack);
    }
    
    public static List<IGeneSample> getTemplateSamples(final ItemStack stack) {
        return ItemApiImpl$.MODULE$.getTemplateSamples(stack);
    }
    
    public static IGenome getTemplateGenome(final ItemStack stack) {
        return ItemApiImpl$.MODULE$.getTemplateGenome(stack);
    }
    
    public static boolean isCompleteTemplate(final ItemStack stack) {
        return ItemApiImpl$.MODULE$.isCompleteTemplate(stack);
    }
    
    public static boolean isFullTemplate(final ItemStack stack) {
        return ItemApiImpl$.MODULE$.isFullTemplate(stack);
    }
    
    public static boolean isEmptyTemplate(final ItemStack stack) {
        return ItemApiImpl$.MODULE$.isEmptyTemplate(stack);
    }
    
    public static boolean isFullSample(final ItemStack stack) {
        return ItemApiImpl$.MODULE$.isFullSample(stack);
    }
    
    public static boolean isEmptySample(final ItemStack stack) {
        return ItemApiImpl$.MODULE$.isEmptySample(stack);
    }
}
