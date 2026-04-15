// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.inputs;

import java.util.HashMap;
import mekanism.common.util.StackUtils;
import mekanism.common.OreDictCache;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.Map;

public abstract class MachineInput<INPUT extends MachineInput<INPUT>>
{
    public static final ItemStackIngredientMatcher DEFAULT_MATCHER;
    private static final Map<Class<? extends Item>, ItemStackIngredientMatcher> ITEM_MATCHER_OVERRIDES;
    
    public static void addCustomItemMatcher(final Class<? extends Item> clazz, final ItemStackIngredientMatcher matcher) {
        MachineInput.ITEM_MATCHER_OVERRIDES.put(clazz, matcher);
    }
    
    public static boolean inputContains(final ItemStack container, final ItemStack contained) {
        return !container.func_190926_b() && container.func_190916_E() >= contained.func_190916_E() && inputItemMatches(container, contained);
    }
    
    public abstract boolean isValid();
    
    public abstract INPUT copy();
    
    public abstract int hashIngredients();
    
    public abstract void load(final NBTTagCompound p0);
    
    public abstract boolean testEquality(final INPUT p0);
    
    public static boolean inputItemMatches(final ItemStack container, final ItemStack contained) {
        return MachineInput.ITEM_MATCHER_OVERRIDES.getOrDefault(container.func_77973_b().getClass(), MachineInput.DEFAULT_MATCHER).test(container, contained);
    }
    
    private static boolean inputItemMatchesDefault(final ItemStack container, final ItemStack contained) {
        if (OreDictCache.getOreDictName(container).contains("treeSapling")) {
            return StackUtils.equalsWildcard(container, contained);
        }
        return StackUtils.equalsWildcardWithNBT(container, contained);
    }
    
    @Override
    public int hashCode() {
        return this.hashIngredients();
    }
    
    @Override
    public boolean equals(final Object other) {
        return this.isInstance(other) && this.testEquality((INPUT)other);
    }
    
    public abstract boolean isInstance(final Object p0);
    
    static {
        DEFAULT_MATCHER = MachineInput::inputItemMatchesDefault;
        ITEM_MATCHER_OVERRIDES = new HashMap<Class<? extends Item>, ItemStackIngredientMatcher>();
    }
    
    @FunctionalInterface
    public interface ItemStackIngredientMatcher
    {
        boolean test(final ItemStack p0, final ItemStack p1);
    }
}
