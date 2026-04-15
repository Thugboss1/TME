// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import java.util.HashMap;
import mekanism.common.util.ItemRegistryUtils;
import java.util.Iterator;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import mekanism.api.util.ItemInfo;
import java.util.Map;

public final class OreDictCache
{
    public static Map<ItemInfo, List<String>> cachedKeys;
    public static Map<String, List<ItemStack>> oreDictStacks;
    public static Map<String, List<ItemStack>> modIDStacks;
    
    public static List<String> getOreDictName(final ItemStack check) {
        if (check.func_190926_b()) {
            return new ArrayList<String>();
        }
        final ItemInfo info = ItemInfo.get(check);
        final List<String> cached = OreDictCache.cachedKeys.get(info);
        if (cached != null) {
            return cached;
        }
        final int[] idsFound = OreDictionary.getOreIDs(check);
        final List<String> ret = new ArrayList<String>();
        for (final Integer id : idsFound) {
            ret.add(OreDictionary.getOreName((int)id));
        }
        OreDictCache.cachedKeys.put(info, ret);
        return ret;
    }
    
    public static List<ItemStack> getOreDictStacks(final String oreName, final boolean forceBlock) {
        if (OreDictCache.oreDictStacks.get(oreName) != null) {
            return OreDictCache.oreDictStacks.get(oreName);
        }
        final List<String> keys = new ArrayList<String>();
        for (final String s : OreDictionary.getOreNames()) {
            if (s != null) {
                if (oreName.equals(s) || oreName.equals("*")) {
                    keys.add(s);
                }
                else if (oreName.endsWith("*") && !oreName.startsWith("*")) {
                    if (s.startsWith(oreName.substring(0, oreName.length() - 1))) {
                        keys.add(s);
                    }
                }
                else if (oreName.startsWith("*") && !oreName.endsWith("*")) {
                    if (s.endsWith(oreName.substring(1))) {
                        keys.add(s);
                    }
                }
                else if (oreName.startsWith("*") && oreName.endsWith("*") && s.contains(oreName.substring(1, oreName.length() - 1))) {
                    keys.add(s);
                }
            }
        }
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        for (final String key : keys) {
            for (final ItemStack stack : OreDictionary.getOres(key, false)) {
                final ItemStack toAdd = stack.func_77946_l();
                if (!stacks.contains(stack) && (!forceBlock || toAdd.func_77973_b() instanceof ItemBlock)) {
                    stacks.add(stack.func_77946_l());
                }
            }
        }
        OreDictCache.oreDictStacks.put(oreName, stacks);
        return stacks;
    }
    
    public static List<ItemStack> getModIDStacks(final String modName, final boolean forceBlock) {
        if (OreDictCache.modIDStacks.get(modName) != null) {
            return OreDictCache.modIDStacks.get(modName);
        }
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        for (final String key : OreDictionary.getOreNames()) {
            for (final ItemStack stack : OreDictionary.getOres(key, false)) {
                final ItemStack toAdd = stack.func_77946_l();
                final String s = ItemRegistryUtils.getMod(toAdd);
                if (!stacks.contains(stack) && toAdd.func_77973_b() instanceof ItemBlock) {
                    if (modName.equals(s) || modName.equals("*")) {
                        stacks.add(stack.func_77946_l());
                    }
                    else if (modName.endsWith("*") && !modName.startsWith("*")) {
                        if (!s.startsWith(modName.substring(0, modName.length() - 1))) {
                            continue;
                        }
                        stacks.add(stack.func_77946_l());
                    }
                    else if (modName.startsWith("*") && !modName.endsWith("*")) {
                        if (!s.endsWith(modName.substring(1))) {
                            continue;
                        }
                        stacks.add(stack.func_77946_l());
                    }
                    else {
                        if (!modName.startsWith("*") || !modName.endsWith("*") || !s.contains(modName.substring(1, modName.length() - 1))) {
                            continue;
                        }
                        stacks.add(stack.func_77946_l());
                    }
                }
            }
        }
        OreDictCache.modIDStacks.put(modName, stacks);
        return stacks;
    }
    
    static {
        OreDictCache.cachedKeys = new HashMap<ItemInfo, List<String>>();
        OreDictCache.oreDictStacks = new HashMap<String, List<ItemStack>>();
        OreDictCache.modIDStacks = new HashMap<String, List<ItemStack>>();
    }
}
