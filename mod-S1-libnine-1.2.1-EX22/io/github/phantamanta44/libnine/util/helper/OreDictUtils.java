// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.helper;

import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import javax.annotation.Nullable;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import java.util.List;

public class OreDictUtils
{
    private static final List<NonNullList<ItemStack>> idToStack;
    
    @Nullable
    public static ItemStack getStack(final String entry, final int qty) {
        final List<ItemStack> items = (List<ItemStack>)OreDictionary.getOres(entry, false);
        if (items.isEmpty()) {
            return null;
        }
        final ItemStack stack = items.get(0).func_77946_l();
        stack.func_190920_e(qty);
        return stack;
    }
    
    public static boolean exists(final String entry) {
        return !OreDictionary.getOres(entry, false).isEmpty();
    }
    
    public static boolean matchesOredict(final ItemStack stack, final String ore) {
        if (stack.func_190926_b()) {
            return false;
        }
        final int targetId = OreDictionary.getOreID(ore);
        for (final int id : OreDictionary.getOreIDs(stack)) {
            if (id == targetId) {
                return true;
            }
        }
        return false;
    }
    
    public static IDisplayableMatcher<ItemStack> matchesOredict(final String ore) {
        return IDisplayableMatcher.ofMany(() -> OreDictionary.getOres(ore, false), s -> matchesOredict(s, ore));
    }
    
    @Nullable
    public static List<ItemStack> getOresById(final int id) {
        return (List)OreDictUtils.idToStack.get(id);
    }
    
    static {
        idToStack = MirrorUtils.reflectField(OreDictionary.class, "idToStack").get(null);
    }
}
