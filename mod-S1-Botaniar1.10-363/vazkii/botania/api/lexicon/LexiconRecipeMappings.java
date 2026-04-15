// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon;

import java.util.HashMap;
import vazkii.botania.api.mana.IManaItem;
import net.minecraft.item.ItemStack;
import java.util.Map;

public final class LexiconRecipeMappings
{
    private static final Map<String, EntryData> mappings;
    
    public static void map(final ItemStack stack, final LexiconEntry entry, final int page, final boolean force) {
        final EntryData data = new EntryData(entry, page);
        final String str = stackToString(stack);
        if (force || !LexiconRecipeMappings.mappings.containsKey(str)) {
            LexiconRecipeMappings.mappings.put(str, data);
        }
        if (entry.getIcon().func_190926_b()) {
            entry.setIcon(stack.func_77946_l());
        }
    }
    
    public static void map(final ItemStack stack, final LexiconEntry entry, final int page) {
        map(stack, entry, page, false);
    }
    
    public static void remove(final ItemStack stack) {
        LexiconRecipeMappings.mappings.remove(stackToString(stack));
    }
    
    public static EntryData getDataForStack(final ItemStack stack) {
        final String wildKey = stackToString(stack, true);
        if (LexiconRecipeMappings.mappings.containsKey(wildKey)) {
            return LexiconRecipeMappings.mappings.get(wildKey);
        }
        return LexiconRecipeMappings.mappings.get(stackToString(stack));
    }
    
    public static String stackToString(final ItemStack stack) {
        return stackToString(stack, false);
    }
    
    public static String stackToString(final ItemStack stack, final boolean forceIgnore) {
        if (stack.func_190926_b()) {
            return "NULL";
        }
        if (stack.func_77942_o() && stack.func_77973_b() instanceof IRecipeKeyProvider) {
            return ((IRecipeKeyProvider)stack.func_77973_b()).getKey(stack);
        }
        return stack.func_77977_a() + ((forceIgnore || ignoreMeta(stack)) ? "" : ("~" + stack.func_77952_i()));
    }
    
    public static boolean ignoreMeta(final ItemStack stack) {
        return stack.func_77984_f() || stack.func_77973_b() instanceof IManaItem || stack.func_77952_i() == 32767;
    }
    
    static {
        mappings = new HashMap<String, EntryData>();
    }
    
    public static class EntryData
    {
        public final LexiconEntry entry;
        public final int page;
        
        public EntryData(final LexiconEntry entry, final int page) {
            this.entry = entry;
            this.page = page;
        }
    }
}
