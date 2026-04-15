// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tooltip;

import scala.collection.Iterable;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001u2q!\u0001\u0002\u0011\u0002G\u00051BA\bU_>dG/\u001b9Qe>4\u0018\u000eZ3s\u0015\t\u0019A!A\u0004u_>dG/\u001b9\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\t\u0001A\u0002\u0005\u0002\u000e!5\taBC\u0001\u0010\u0003\u0015\u00198-\u00197b\u0013\t\tbB\u0001\u0004B]f\u0014VM\u001a\u0005\u0006'\u00011\t\u0001F\u0001\u0014g\"|W\u000f\u001c3IC:$G.\u001a+p_2$\u0018\u000e\u001d\u000b\u0003+a\u0001\"!\u0004\f\n\u0005]q!a\u0002\"p_2,\u0017M\u001c\u0005\u00063I\u0001\rAG\u0001\u0006gR\f7m\u001b\t\u00037\u0001j\u0011\u0001\b\u0006\u0003;y\tA!\u001b;f[*\u0011q\u0004C\u0001\n[&tWm\u0019:bMRL!!\t\u000f\u0003\u0013%#X-\\*uC\u000e\\\u0007\"B\u0012\u0001\r\u0003!\u0013!\u00045b]\u0012dW\rV8pYRL\u0007\u000f\u0006\u0003&qeZ\u0004c\u0001\u0014/c9\u0011q\u0005\f\b\u0003Q-j\u0011!\u000b\u0006\u0003U)\ta\u0001\u0010:p_Rt\u0014\"A\b\n\u00055r\u0011a\u00029bG.\fw-Z\u0005\u0003_A\u0012\u0001\"\u0013;fe\u0006\u0014G.\u001a\u0006\u0003[9\u0001\"AM\u001b\u000f\u00055\u0019\u0014B\u0001\u001b\u000f\u0003\u0019\u0001&/\u001a3fM&\u0011ag\u000e\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005Qr\u0001\"B\r#\u0001\u0004Q\u0002\"\u0002\u001e#\u0001\u0004)\u0012\u0001C1em\u0006t7-\u001a3\t\u000bq\u0012\u0003\u0019A\u000b\u0002\u000bMD\u0017N\u001a;")
public interface TooltipProvider
{
    boolean shouldHandleTooltip(final ItemStack p0);
    
    Iterable<String> handleTooltip(final ItemStack p0, final boolean p1, final boolean p2);
}
