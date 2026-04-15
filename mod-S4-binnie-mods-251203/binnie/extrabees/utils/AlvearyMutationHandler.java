// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.utils;

import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.init.Items;
import java.util.function.Function;
import java.util.Comparator;
import org.apache.commons.lang3.ObjectUtils;
import net.minecraft.init.Blocks;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;

public class AlvearyMutationHandler
{
    private static final int MUTATIONS_CAPACITY = 10;
    private static final List<Pair<ItemStack, Float>> MUTATIONS;
    
    public static boolean isMutationItem(final ItemStack item) {
        return getMutationMult(item) > 1.0f;
    }
    
    public static float getMutationMult(final ItemStack item) {
        if (!item.func_190926_b()) {
            for (final Pair<ItemStack, Float> comp : AlvearyMutationHandler.MUTATIONS) {
                final ItemStack key = (ItemStack)comp.getKey();
                if (item.func_77969_a(key) && ItemStack.func_77970_a(item, key)) {
                    return (float)comp.getValue();
                }
            }
        }
        return 1.0f;
    }
    
    public static void addMutationItem(@Nullable final Item item, final float chance) {
        addMutationItem(new ItemStack((Item)ObjectUtils.firstNonNull((Object[])new Item[] { item, Item.func_150898_a(Blocks.field_150350_a) })), chance);
    }
    
    public static void addMutationItem(final ItemStack item, final float chance) {
        if (item.func_190926_b()) {
            return;
        }
        AlvearyMutationHandler.MUTATIONS.add((Pair<ItemStack, Float>)Pair.of((Object)item, (Object)chance));
        AlvearyMutationHandler.MUTATIONS.sort(Comparator.comparing((Function<? super Pair<ItemStack, Float>, ? extends Comparable>)Pair::getValue));
    }
    
    public static void registerMutationItems() {
        addMutationItem(new ItemStack(Blocks.field_150425_aM), 1.5f);
        addMutationItem(new ItemStack(Items.field_151079_bi), 2.0f);
        addMutationItem(new ItemStack(Items.field_151061_bv), 4.0f);
        addMutationItem(Utils.getIC2Item("UranFuel"), 4.0f);
        addMutationItem(Utils.getIC2Item("MOXFuel"), 10.0f);
        addMutationItem(Utils.getIC2Item("Plutonium"), 8.0f);
        addMutationItem(Utils.getIC2Item("smallPlutonium"), 5.0f);
        addMutationItem(Utils.getIC2Item("Uran235"), 4.0f);
        addMutationItem(Utils.getIC2Item("smallUran235"), 2.5f);
        addMutationItem(Utils.getIC2Item("Uran238"), 2.0f);
    }
    
    public static List<Pair<ItemStack, Float>> getMutagens() {
        return Collections.unmodifiableList((List<? extends Pair<ItemStack, Float>>)AlvearyMutationHandler.MUTATIONS);
    }
    
    static {
        MUTATIONS = new ArrayList<Pair<ItemStack, Float>>(10);
    }
}
