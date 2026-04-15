// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.crafttweaker;

import java.util.ArrayList;
import appeng.util.Platform;
import java.util.Set;
import java.util.function.Function;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.Collection;
import java.util.Optional;
import crafttweaker.api.item.IIngredient;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import java.util.function.Consumer;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;
import java.util.List;
import appeng.integration.abstraction.ICraftTweaker;

public class CTModule implements ICraftTweaker
{
    static final List<IAction> MODIFICATIONS;
    
    @Override
    public void preInit() {
        CraftTweakerAPI.registerClass((Class)GrinderRecipes.class);
        CraftTweakerAPI.registerClass((Class)InscriberRecipes.class);
        CraftTweakerAPI.registerClass((Class)SpatialRegistry.class);
        CraftTweakerAPI.registerClass((Class)AttunementRegistry.class);
        CraftTweakerAPI.registerClass((Class)CannonRegistry.class);
    }
    
    @Override
    public void postInit() {
        CTModule.MODIFICATIONS.forEach(CraftTweakerAPI::apply);
    }
    
    public static ItemStack toStack(final IItemStack iStack) {
        if (iStack == null) {
            return ItemStack.field_190927_a;
        }
        return (ItemStack)iStack.getInternal();
    }
    
    public static List<ItemStack> toStackExpand(final IItemStack iStack) {
        if (iStack == null) {
            return Collections.emptyList();
        }
        final ItemStack is = (ItemStack)iStack.getInternal();
        if (!is.func_77984_f() && is.func_77952_i() == 32767) {
            final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            is.func_77973_b().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)ret);
            return ret.stream().map(i -> new ItemStack(i.func_77973_b(), iStack.getAmount(), i.func_77952_i())).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
        }
        return Collections.singletonList(is);
    }
    
    public static Optional<Collection<ItemStack>> toStacks(final IIngredient ingredient) {
        if (ingredient == null) {
            return Optional.empty();
        }
        final Set<ItemStack> ret = new TreeSet<ItemStack>(CTModule::compareItemStacks);
        ingredient.getItems().stream().map(CTModule::toStackExpand).forEach(ret::addAll);
        if (ret.isEmpty()) {
            return Optional.empty();
        }
        return (Optional<Collection<ItemStack>>)Optional.of(ret);
    }
    
    private static int compareItemStacks(final ItemStack a, final ItemStack b) {
        if (Platform.itemComparisons().isSameItem(a, b)) {
            return 0;
        }
        if (a == null) {
            return -1;
        }
        if (b == null) {
            return 1;
        }
        return System.identityHashCode(a) - System.identityHashCode(b);
    }
    
    static {
        MODIFICATIONS = new ArrayList<IAction>();
    }
}
