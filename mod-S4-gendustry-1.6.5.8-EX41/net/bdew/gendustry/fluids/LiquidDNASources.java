// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.fluids;

import scala.collection.mutable.Map;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001Y9Q!\u0001\u0002\t\u0002-\t\u0001\u0003T5rk&$GIT!T_V\u00148-Z:\u000b\u0005\r!\u0011A\u00024mk&$7O\u0003\u0002\u0006\r\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\r\u001b5\t!AB\u0003\u000f\u0005!\u0005qB\u0001\tMSF,\u0018\u000e\u001a#O\u0003N{WO]2fgN\u0011Q\u0002\u0005\t\u0003\u0019EI!A\u0005\u0002\u0003'\u0019cW/\u001b3T_V\u00148-\u001a*fO&\u001cHO]=\t\u000bQiA\u0011A\u000b\u0002\rqJg.\u001b;?)\u0005Y\u0001")
public final class LiquidDNASources
{
    public static int getValue(final ItemStack item) {
        return LiquidDNASources$.MODULE$.getValue(item);
    }
    
    public static Map<Object, Object> register(final Item item, final int damage, final int value) {
        return LiquidDNASources$.MODULE$.register(item, damage, value);
    }
    
    public static void register(final ItemStack stack, final int value) {
        LiquidDNASources$.MODULE$.register(stack, value);
    }
    
    public static Map<Item, Map<Object, Object>> values() {
        return LiquidDNASources$.MODULE$.values();
    }
}
