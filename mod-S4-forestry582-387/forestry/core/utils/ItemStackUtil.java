// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Arrays;
import net.minecraftforge.oredict.OreDictionary;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public abstract class ItemStackUtil
{
    public static boolean isIdenticalItem(final ItemStack lhs, final ItemStack rhs) {
        return lhs == rhs || (!lhs.func_190926_b() && !rhs.func_190926_b() && lhs.func_77973_b() == rhs.func_77973_b() && (lhs.func_77952_i() == 32767 || lhs.func_77952_i() == rhs.func_77952_i()) && ItemStack.func_77970_a(lhs, rhs));
    }
    
    @Nullable
    public static String getItemNameFromRegistryAsString(final Item item) {
        final ResourceLocation rl = item.getRegistryName();
        return (rl == null) ? null : rl.toString();
    }
    
    @Nullable
    public static String getStringForItemStack(final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            return null;
        }
        final Item item = itemStack.func_77973_b();
        final String itemStackString = getItemNameFromRegistryAsString(item);
        if (itemStackString == null) {
            return null;
        }
        final int meta = itemStack.func_77952_i();
        if (meta != 32767) {
            return itemStackString + ':' + meta;
        }
        return itemStackString;
    }
    
    public static void mergeStacks(final ItemStack giver, final ItemStack receptor) {
        if (receptor.func_190916_E() >= receptor.func_77976_d()) {
            return;
        }
        if (!receptor.func_77969_a(giver)) {
            return;
        }
        if (giver.func_190916_E() <= receptor.func_77976_d() - receptor.func_190916_E()) {
            receptor.func_190917_f(giver.func_190916_E());
            giver.func_190920_e(0);
            return;
        }
        final ItemStack temp = giver.func_77979_a(receptor.func_77976_d() - receptor.func_190916_E());
        receptor.func_190917_f(temp.func_190916_E());
        temp.func_190920_e(0);
    }
    
    public static ItemStack createCopyWithCount(final ItemStack stack, final int count) {
        final ItemStack copy = stack.func_77946_l();
        copy.func_190920_e(count);
        return copy;
    }
    
    public static NonNullList<ItemStack> condenseStacks(final NonNullList<ItemStack> stacks) {
        final NonNullList<ItemStack> condensed = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final ItemStack stack : stacks) {
            if (stack.func_190926_b()) {
                continue;
            }
            boolean matched = false;
            for (final ItemStack cached : condensed) {
                if (cached.func_77969_a(stack) && ItemStack.func_77970_a(cached, stack)) {
                    cached.func_190917_f(stack.func_190916_E());
                    matched = true;
                }
            }
            if (matched) {
                continue;
            }
            final ItemStack cached2 = stack.func_77946_l();
            condensed.add((Object)cached2);
        }
        return condensed;
    }
    
    public static Pair<NonNullList<ItemStack>, NonNullList<String>> condenseStacks(final NonNullList<ItemStack> stacks, final NonNullList<String> dicts) {
        final NonNullList<ItemStack> condensed = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final NonNullList<String> condensedDicts = (NonNullList<String>)NonNullList.func_191196_a();
        for (int i = 0; i < stacks.size(); ++i) {
            final ItemStack stack = (ItemStack)stacks.get(i);
            if (!stack.func_190926_b()) {
                boolean matched = false;
                for (final ItemStack cached : condensed) {
                    if (cached.func_77969_a(stack) && ItemStack.func_77970_a(cached, stack)) {
                        cached.func_190917_f(stack.func_190916_E());
                        matched = true;
                    }
                }
                if (!matched) {
                    final ItemStack cached2 = stack.func_77946_l();
                    condensed.add((Object)cached2);
                    condensedDicts.add(dicts.get(i));
                }
            }
        }
        return (Pair<NonNullList<ItemStack>, NonNullList<String>>)Pair.of((Object)condensed, (Object)condensedDicts);
    }
    
    public static boolean containsItemStack(final Iterable<ItemStack> list, final ItemStack itemStack) {
        for (final ItemStack listStack : list) {
            if (isIdenticalItem(listStack, itemStack)) {
                return true;
            }
        }
        return false;
    }
    
    public static int containsSets(final NonNullList<ItemStack> set, final NonNullList<ItemStack> stock) {
        return containsSets(set, stock, false, false);
    }
    
    public static int containsSets(final NonNullList<ItemStack> set, final NonNullList<ItemStack> stock, final boolean oreDictionary, final boolean craftingTools) {
        int totalSets = 0;
        final NonNullList<ItemStack> condensedRequired = condenseStacks(set);
        final NonNullList<ItemStack> condensedOffered = condenseStacks(stock);
        for (final ItemStack req : condensedRequired) {
            int reqCount = 0;
            for (final ItemStack offer : condensedOffered) {
                if (isCraftingEquivalent(req, offer, oreDictionary, craftingTools)) {
                    final int stackCount = (int)Math.floor(offer.func_190916_E() / req.func_190916_E());
                    reqCount = Math.max(reqCount, stackCount);
                }
            }
            if (reqCount == 0) {
                return 0;
            }
            if (totalSets == 0) {
                totalSets = reqCount;
            }
            else {
                if (totalSets <= reqCount) {
                    continue;
                }
                totalSets = reqCount;
            }
        }
        return totalSets;
    }
    
    public static int containsSets(final NonNullList<ItemStack> set, final NonNullList<ItemStack> stock, final NonNullList<String> oreDicts, final boolean craftingTools) {
        int totalSets = 0;
        final Pair<NonNullList<ItemStack>, NonNullList<String>> condensedRequired = condenseStacks(set, oreDicts);
        final NonNullList<String> condensedRequiredDicts = (NonNullList<String>)condensedRequired.getRight();
        final NonNullList<ItemStack> condensedRequiredStacks = (NonNullList<ItemStack>)condensedRequired.getLeft();
        final NonNullList<ItemStack> condensedOfferedStacks = condenseStacks(stock);
        for (int y = 0; y < condensedRequiredStacks.size(); ++y) {
            final ItemStack req = (ItemStack)condensedRequiredStacks.get(y);
            final String offerDict = (String)condensedRequiredDicts.get(y);
            int reqCount = 0;
            for (final ItemStack offer : condensedOfferedStacks) {
                if (isCraftingEquivalent(req, offer, offerDict, craftingTools)) {
                    final int stackCount = (int)Math.floor(offer.func_190916_E() / req.func_190916_E());
                    reqCount = Math.max(reqCount, stackCount);
                }
            }
            if (reqCount == 0) {
                return 0;
            }
            if (totalSets == 0) {
                totalSets = reqCount;
            }
            else if (totalSets > reqCount) {
                totalSets = reqCount;
            }
        }
        return totalSets;
    }
    
    public static boolean equalSets(final NonNullList<ItemStack> set1, final NonNullList<ItemStack> set2) {
        if (set1 == set2) {
            return true;
        }
        if (set1.size() != set2.size()) {
            return false;
        }
        for (int i = 0; i < set1.size(); ++i) {
            if (!isIdenticalItem((ItemStack)set1.get(i), (ItemStack)set2.get(i))) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isCraftingEquivalent(final ItemStack base, final ItemStack comparison) {
        return !base.func_190926_b() && !comparison.func_190926_b() && base.func_77973_b() == comparison.func_77973_b() && (base.func_77952_i() == 32767 || base.func_77952_i() == comparison.func_77952_i()) && (base.func_77978_p() == null || base.func_77978_p().func_82582_d() || ItemStack.func_77970_a(base, comparison));
    }
    
    public static boolean isCraftingEquivalent(final ItemStack base, final ItemStack comparison, final boolean oreDictionary, final boolean craftingTools) {
        if (isCraftingEquivalent(base, comparison, craftingTools)) {
            return true;
        }
        if (oreDictionary) {
            final int[] idsBase = OreDictionary.getOreIDs(base);
            Arrays.sort(idsBase);
            final int[] idsComp = OreDictionary.getOreIDs(comparison);
            Arrays.sort(idsComp);
            int iBase = 0;
            int iComp = 0;
            while (iBase < idsBase.length && iComp < idsComp.length) {
                if (idsBase[iBase] < idsComp[iComp]) {
                    ++iBase;
                }
                else {
                    if (idsBase[iBase] <= idsComp[iComp]) {
                        return true;
                    }
                    ++iComp;
                }
            }
            return false;
        }
        return false;
    }
    
    public static boolean isCraftingEquivalent(final ItemStack base, final ItemStack comparison, @Nullable final String oreDict, final boolean craftingTools) {
        if (isCraftingEquivalent(base, comparison, craftingTools)) {
            return true;
        }
        if (oreDict != null && !oreDict.isEmpty()) {
            final int[] validIds = OreDictionary.getOreIDs(comparison);
            final int validID = OreDictionary.getOreID(oreDict);
            for (final int id : validIds) {
                if (id == validID) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean isCraftingEquivalent(final ItemStack base, final ItemStack comparison, final boolean craftingTools) {
        return !base.func_190926_b() && !comparison.func_190926_b() && ((craftingTools && isCraftingToolEquivalent(base, comparison)) || isCraftingEquivalent(base, comparison));
    }
    
    public static boolean isCraftingToolEquivalent(final ItemStack base, final ItemStack comparison) {
        if (base.func_190926_b() || comparison.func_190926_b()) {
            return false;
        }
        final Item baseItem = base.func_77973_b();
        return baseItem == comparison.func_77973_b() && (base.func_77978_p() == null || base.func_77978_p().func_82582_d() || base.func_77952_i() == 32767 || base.func_77952_i() == comparison.func_77952_i());
    }
    
    public static void dropItemStackAsEntity(final ItemStack items, final World world, final double x, final double y, final double z) {
        dropItemStackAsEntity(items, world, x, y, z, 10);
    }
    
    public static void dropItemStackAsEntity(final ItemStack items, final World world, final BlockPos pos) {
        dropItemStackAsEntity(items, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), 10);
    }
    
    public static void dropItemStackAsEntity(final ItemStack items, final World world, final double x, final double y, final double z, final int delayForPickup) {
        if (items.func_190926_b() || world.field_72995_K) {
            return;
        }
        final float f1 = 0.7f;
        final double d = world.field_73012_v.nextFloat() * f1 + (1.0f - f1) * 0.5;
        final double d2 = world.field_73012_v.nextFloat() * f1 + (1.0f - f1) * 0.5;
        final double d3 = world.field_73012_v.nextFloat() * f1 + (1.0f - f1) * 0.5;
        final EntityItem entityitem = new EntityItem(world, x + d, y + d2, z + d3, items);
        entityitem.func_174867_a(delayForPickup);
        world.func_72838_d((Entity)entityitem);
    }
    
    public static ItemStack copyWithRandomSize(final ItemStack template, final int max, final Random rand) {
        final int size = (max <= 0) ? 1 : rand.nextInt(max);
        return createCopyWithCount(template, Math.min(size, template.func_77976_d()));
    }
    
    @Nullable
    public static Block getBlock(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        if (item instanceof ItemBlock) {
            return ((ItemBlock)item).func_179223_d();
        }
        return null;
    }
    
    public static boolean equals(final Block block, final ItemStack stack) {
        return block == getBlock(stack);
    }
    
    public static boolean equals(final IBlockState state, final ItemStack stack) {
        return state.func_177230_c() == getBlock(stack) && state.func_177230_c().func_176201_c(state) == stack.func_77952_i();
    }
    
    public static boolean equals(final Block block, final int meta, final ItemStack stack) {
        return block == getBlock(stack) && meta == stack.func_77952_i();
    }
    
    public static List<ItemStack> parseItemStackStrings(final String[] itemStackStrings, final int missingMetaValue) {
        final List<Stack> stacks = Stack.parseStackStrings(itemStackStrings, missingMetaValue);
        return getItemStacks(stacks);
    }
    
    public static List<ItemStack> parseItemStackStrings(final String itemStackStrings, final int missingMetaValue) {
        final List<Stack> stacks = Stack.parseStackStrings(itemStackStrings, missingMetaValue);
        return getItemStacks(stacks);
    }
    
    @Nullable
    public static ItemStack parseItemStackString(final String itemStackString, final int missingMetaValue) {
        final Stack stack = Stack.parseStackString(itemStackString, missingMetaValue);
        if (stack == null) {
            return null;
        }
        return getItemStack(stack);
    }
    
    private static List<ItemStack> getItemStacks(final List<Stack> stacks) {
        final List<ItemStack> itemStacks = new ArrayList<ItemStack>(stacks.size());
        for (final Stack stack : stacks) {
            final Item item = stack.getItem();
            if (item != null) {
                final int meta = stack.getMeta();
                final ItemStack itemStack = new ItemStack(item, 1, meta);
                itemStacks.add(itemStack);
            }
        }
        return itemStacks;
    }
    
    @Nullable
    private static ItemStack getItemStack(final Stack stack) {
        final Item item = stack.getItem();
        if (item != null) {
            final int meta = stack.getMeta();
            return new ItemStack(item, 1, meta);
        }
        return null;
    }
    
    public static boolean areItemStacksEqualIgnoreCount(final ItemStack a, final ItemStack b) {
        return (a.func_190926_b() && b.func_190926_b()) || (!a.func_190926_b() && !b.func_190926_b() && a.func_77973_b() == b.func_77973_b() && a.func_77952_i() == b.func_77952_i() && (a.func_77978_p() != null || b.func_77978_p() == null) && (a.func_77978_p() == null || a.func_77978_p().equals((Object)b.func_77978_p())) && a.areCapsCompatible(b));
    }
}
