// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.misc;

import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001!;Q!\u0001\u0002\t\u0002-\t\u0011dR3oKRL7mU;cif\u0004X-\u00138uKJ\u0004(/\u001a;fe*\u00111\u0001B\u0001\u0005[&\u001c8M\u0003\u0002\u0006\r\u00059!.Z5cK\u0016\u001c(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0001\"\u0001D\u0007\u000e\u0003\t1QA\u0004\u0002\t\u0002=\u0011\u0011dR3oKRL7mU;cif\u0004X-\u00138uKJ\u0004(/\u001a;feN\u0019Q\u0002\u0005\r\u0011\u0005E1R\"\u0001\n\u000b\u0005M!\u0012\u0001\u00027b]\u001eT\u0011!F\u0001\u0005U\u00064\u0018-\u0003\u0002\u0018%\t1qJ\u00196fGR\u0004\"!G\u0016\u000f\u0005iAcBA\u000e&\u001d\ta\"E\u0004\u0002\u001eA5\taD\u0003\u0002 \u0015\u00051AH]8pizJ\u0011!I\u0001\u0005[\u0016T(0\u0003\u0002$I\u0005\u0019!.Z5\u000b\u0003\u0005J!AJ\u0014\u0002\u0007\u0005\u0004\u0018N\u0003\u0002$I%\u0011\u0011FK\u0001\u0011\u0013N+(\r^=qKJ+w-[:uefT!AJ\u0014\n\u00051j#aE%Tk\n$\u0018\u0010]3J]R,'\u000f\u001d:fi\u0016\u0014(BA\u0015+\u0011\u0015yS\u0002\"\u00011\u0003\u0019a\u0014N\\5u}Q\t1\u0002C\u00033\u001b\u0011\u00053'A\u0003baBd\u0017\u0010\u0006\u00025}A\u0011Qg\u000f\b\u0003mej\u0011a\u000e\u0006\u0002q\u0005)1oY1mC&\u0011!hN\u0001\u0007!J,G-\u001a4\n\u0005qj$AB*ue&twM\u0003\u0002;o!)q(\ra\u0001\u0001\u0006I\u0011\u000e^3n'R\f7m\u001b\t\u0003\u0003\u001ak\u0011A\u0011\u0006\u0003\u0007\u0012\u000bA!\u001b;f[*\u0011Q\tC\u0001\n[&tWm\u0019:bMRL!a\u0012\"\u0003\u0013%#X-\\*uC\u000e\\\u0007")
public final class GeneticSubtypeInterpreter
{
    public static String apply(final ItemStack itemStack) {
        return GeneticSubtypeInterpreter$.MODULE$.apply(itemStack);
    }
    
    @Nullable
    @Deprecated
    public static String getSubtypeInfo(final ItemStack itemStack) {
        return GeneticSubtypeInterpreter$.MODULE$.getSubtypeInfo(itemStack);
    }
    
    public static <V> Function<ItemStack, V> andThen(final Function<? super String, ? extends V> function) {
        return GeneticSubtypeInterpreter$.MODULE$.andThen((Function)function);
    }
    
    public static <V> Function<V, String> compose(final Function<? super V, ? extends ItemStack> function) {
        return GeneticSubtypeInterpreter$.MODULE$.compose((Function)function);
    }
}
