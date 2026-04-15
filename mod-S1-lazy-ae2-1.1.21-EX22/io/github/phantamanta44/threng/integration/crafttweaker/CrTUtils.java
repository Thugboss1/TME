// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.crafttweaker;

import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import crafttweaker.mc1120.item.MCItemStack;
import java.util.List;
import io.github.phantamanta44.libnine.util.helper.ItemUtils;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import javax.annotation.Nullable;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ModOnly;

@ModOnly("crafttweaker")
class CrTUtils
{
    static IDisplayableMatcher<ItemStack> matchInputItemStack(@Nullable final IIngredient input) {
        if (input == null) {
            return (IDisplayableMatcher<ItemStack>)ItemUtils.matchesWithWildcard(ItemStack.field_190927_a);
        }
        final List<ItemStack> display = (List<ItemStack>)input.getItems().stream().filter(i -> i instanceof MCItemStack).map(i -> i.getInternal()).collect(Collectors.toList());
        if (display.isEmpty()) {
            throw new IllegalArgumentException("Bad CraftTweaker item ingredient: " + input.toString());
        }
        return (IDisplayableMatcher<ItemStack>)IDisplayableMatcher.ofMany(() -> display, is -> input.matches(CraftTweakerMC.getIItemStack(is)));
    }
}
