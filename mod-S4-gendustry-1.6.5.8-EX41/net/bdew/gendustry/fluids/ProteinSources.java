// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.fluids;

import scala.collection.mutable.Map;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001Y9Q!\u0001\u0002\t\u0002-\ta\u0002\u0015:pi\u0016LgnU8ve\u000e,7O\u0003\u0002\u0004\t\u00051a\r\\;jINT!!\u0002\u0004\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0001\"\u0001D\u0007\u000e\u0003\t1QA\u0004\u0002\t\u0002=\u0011a\u0002\u0015:pi\u0016LgnU8ve\u000e,7o\u0005\u0002\u000e!A\u0011A\"E\u0005\u0003%\t\u00111C\u00127vS\u0012\u001cv.\u001e:dKJ+w-[:uefDQ\u0001F\u0007\u0005\u0002U\ta\u0001P5oSRtD#A\u0006")
public final class ProteinSources
{
    public static int getValue(final ItemStack item) {
        return ProteinSources$.MODULE$.getValue(item);
    }
    
    public static Map<Object, Object> register(final Item item, final int damage, final int value) {
        return ProteinSources$.MODULE$.register(item, damage, value);
    }
    
    public static void register(final ItemStack stack, final int value) {
        ProteinSources$.MODULE$.register(stack, value);
    }
    
    public static Map<Item, Map<Object, Object>> values() {
        return ProteinSources$.MODULE$.values();
    }
}
