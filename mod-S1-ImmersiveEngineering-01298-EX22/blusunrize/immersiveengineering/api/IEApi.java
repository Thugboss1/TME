// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import java.util.ArrayList;
import com.google.common.collect.Lists;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import java.util.function.Predicate;
import net.minecraft.potion.Potion;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import java.util.List;

public class IEApi
{
    public static List<String> modPreference;
    public static HashMap<String, ItemStack> oreOutputPreference;
    public static int revolverTextureSheetID;
    public static HashMap<String, Integer[]> prefixToIngotMap;
    public static Potion[] potions;
    public static List<Runnable> renderCacheClearers;
    public static List<Predicate<ItemStack>> forbiddenInCrates;
    
    public static ItemStack getPreferredOreStack(final String oreName) {
        if (!IEApi.oreOutputPreference.containsKey(oreName)) {
            final ItemStack preferredStack = ApiUtils.isExistingOreName(oreName) ? getPreferredStackbyMod((Collection<ItemStack>)OreDictionary.getOres(oreName)) : ItemStack.field_190927_a;
            if (preferredStack.func_77960_j() == 32767) {
                preferredStack.func_77964_b(0);
            }
            IEApi.oreOutputPreference.put(oreName, preferredStack);
            return preferredStack;
        }
        final ItemStack s = IEApi.oreOutputPreference.get(oreName);
        return (s == null) ? ItemStack.field_190927_a : s.func_77946_l();
    }
    
    public static ItemStack getPreferredStackbyMod(final Collection<ItemStack> list) {
        ItemStack preferredStack = ItemStack.field_190927_a;
        int lastPref = -1;
        for (final ItemStack stack : list) {
            if (!stack.func_190926_b()) {
                final ResourceLocation rl = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b());
                if (rl == null) {
                    continue;
                }
                final String modId = rl.func_110624_b();
                final int idx = (modId == null || modId.isEmpty()) ? -1 : IEApi.modPreference.indexOf(modId);
                if (!preferredStack.func_190926_b() && (idx < 0 || (lastPref >= 0 && idx >= lastPref))) {
                    continue;
                }
                preferredStack = stack;
                lastPref = idx;
            }
        }
        return preferredStack.func_77946_l();
    }
    
    public static ItemStack getPreferredStackbyMod(final ItemStack[] array) {
        return getPreferredStackbyMod(Lists.newArrayList((Object[])array));
    }
    
    public static boolean isAllowedInCrate(final ItemStack stack) {
        for (final Predicate<ItemStack> check : IEApi.forbiddenInCrates) {
            if (check.test(stack)) {
                return false;
            }
        }
        return true;
    }
    
    static {
        IEApi.oreOutputPreference = new HashMap<String, ItemStack>();
        IEApi.prefixToIngotMap = new HashMap<String, Integer[]>();
        IEApi.renderCacheClearers = new ArrayList<Runnable>();
        IEApi.forbiddenInCrates = new ArrayList<Predicate<ItemStack>>();
    }
}
