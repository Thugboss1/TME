// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.api;

import org.apache.logging.log4j.LogManager;
import com.google.common.cache.CacheBuilder;
import java.util.function.Supplier;
import java.util.function.BooleanSupplier;
import net.minecraftforge.items.ItemHandlerHelper;
import it.unimi.dsi.fastutil.objects.ObjectRBTreeSet;
import java.util.function.Function;
import java.util.Objects;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.NonNullList;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import java.lang.reflect.Constructor;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntRBTreeMap;
import java.util.Comparator;
import org.apache.commons.lang3.tuple.Triple;
import net.minecraft.item.Item;
import com.google.common.collect.Lists;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Arrays;
import net.minecraftforge.items.IItemHandler;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.inventory.IInventory;
import org.apache.logging.log4j.Logger;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.cache.Cache;

public class MiscUtil
{
    private static final Cache<NBTTagCompound, IRecipeInfo> RECIPE_CACHE;
    private static final Logger LOGGER;
    
    private MiscUtil() {
    }
    
    public static List<ItemStack> condenseStacks(final IInventory inventory) {
        final List<ItemStack> stacks = new ArrayList<ItemStack>(inventory.func_70302_i_());
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            stacks.add(inventory.func_70301_a(i));
        }
        return condenseStacks(stacks);
    }
    
    public static List<ItemStack> condenseStacks(final IItemHandler itemHandler) {
        final List<ItemStack> stacks = new ArrayList<ItemStack>(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); ++i) {
            stacks.add(itemHandler.getStackInSlot(i));
        }
        return condenseStacks(stacks);
    }
    
    public static List<ItemStack> condenseStacks(final ItemStack... stacks) {
        return condenseStacks(Arrays.asList(stacks));
    }
    
    public static List<ItemStack> condenseStacks(final Stream<ItemStack> stacks) {
        return condenseStacks((List<ItemStack>)stacks.collect((Collector<? super ItemStack, ?, List<? super ItemStack>>)Collectors.toList()));
    }
    
    public static List<ItemStack> condenseStacks(final Iterable<ItemStack> stacks) {
        return condenseStacks((stacks instanceof List) ? ((List)stacks) : Lists.newArrayList((Iterable)stacks));
    }
    
    public static List<ItemStack> condenseStacks(final List<ItemStack> stacks) {
        return condenseStacks(stacks, false);
    }
    
    public static List<ItemStack> condenseStacks(final List<ItemStack> stacks, final boolean ignoreStackSize) {
        Triple<Item, Integer, NBTTagCompound> triple = null;
        final Object2IntRBTreeMap<Triple<Item, Integer, NBTTagCompound>> map = (Object2IntRBTreeMap<Triple<Item, Integer, NBTTagCompound>>)new Object2IntRBTreeMap((Comparator)Comparator.comparing(triple -> Triple.of((Object)((Item)triple.getLeft()).getRegistryName(), triple.getMiddle(), (Object)("" + triple.getRight()))));
        for (final ItemStack stack : stacks) {
            if (stack.func_190926_b()) {
                continue;
            }
            triple = (Triple<Item, Integer, NBTTagCompound>)Triple.of((Object)stack.func_77973_b(), (Object)stack.func_77960_j(), (Object)stack.func_77978_p());
            if (!map.containsKey((Object)triple)) {
                map.put((Object)triple, 0);
            }
            map.addTo((Object)triple, stack.func_190916_E());
        }
        final List<ItemStack> list = new ArrayList<ItemStack>();
        for (final Object2IntMap.Entry<Triple<Item, Integer, NBTTagCompound>> entry : map.object2IntEntrySet()) {
            final Triple<Item, Integer, NBTTagCompound> triple2 = (Triple<Item, Integer, NBTTagCompound>)entry.getKey();
            int count = entry.getIntValue();
            final Item item = (Item)triple2.getLeft();
            final int meta = (int)triple2.getMiddle();
            final NBTTagCompound nbt = (NBTTagCompound)triple2.getRight();
            if (ignoreStackSize) {
                final ItemStack toAdd = new ItemStack(item, count, meta);
                toAdd.func_77982_d(nbt);
                list.add(toAdd);
            }
            else {
                while (count > 0) {
                    final ItemStack toAdd = new ItemStack(item, 1, meta);
                    toAdd.func_77982_d(nbt);
                    final int limit = item.getItemStackLimit(toAdd);
                    toAdd.func_190920_e(Math.min(count, limit));
                    list.add(toAdd);
                    count -= limit;
                }
            }
        }
        map.clear();
        return list;
    }
    
    public static NBTTagList saveAllItems(final NBTTagList tagList, final List<ItemStack> list) {
        for (int i = 0; i < list.size(); ++i) {
            ItemStack stack = list.get(i);
            final boolean empty = stack.func_190926_b();
            if (!empty || i == list.size() - 1) {
                if (empty) {
                    stack = new ItemStack((Item)null);
                }
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74774_a("Index", (byte)i);
                stack.func_77955_b(nbt);
                tagList.func_74742_a((NBTBase)nbt);
            }
        }
        return tagList;
    }
    
    public static void loadAllItems(final NBTTagList tagList, final List<ItemStack> list) {
        list.clear();
        for (int i = 0; i < tagList.func_74745_c(); ++i) {
            final NBTTagCompound nbt = tagList.func_150305_b(i);
            final int j = nbt.func_74771_c("Index") & 0xFF;
            while (j >= list.size()) {
                list.add(ItemStack.field_190927_a);
            }
            if (j >= 0) {
                final ItemStack stack = new ItemStack(nbt);
                list.set(j, stack.func_190926_b() ? ItemStack.field_190927_a : stack);
            }
        }
    }
    
    public static IPackagePattern getPatternHelper(final IRecipeInfo recipeInfo, final int index) {
        try {
            final Class<? extends IPackagePattern> helperClass = (Class<? extends IPackagePattern>)Class.forName("thelm.packagedauto.util.PatternHelper");
            final Constructor<? extends IPackagePattern> helperConstructor = helperClass.getConstructor(IRecipeInfo.class, Integer.TYPE);
            return (IPackagePattern)helperConstructor.newInstance(recipeInfo, index);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static List<ItemStack> getRemainingItems(final IInventory inventory) {
        return getRemainingItems((List<ItemStack>)IntStream.range(0, inventory.func_70302_i_()).mapToObj((IntFunction<?>)inventory::func_70301_a).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    public static List<ItemStack> getRemainingItems(final IInventory inventory, final int minInclusive, final int maxExclusive) {
        return getRemainingItems((List<ItemStack>)IntStream.range(minInclusive, maxExclusive).mapToObj((IntFunction<?>)inventory::func_70301_a).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    public static List<ItemStack> getRemainingItems(final ItemStack... stacks) {
        return getRemainingItems(Arrays.asList(stacks));
    }
    
    public static List<ItemStack> getRemainingItems(final List<ItemStack> stacks) {
        final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191197_a(stacks.size(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < ret.size(); ++i) {
            ret.set(i, (Object)getContainerItem(stacks.get(i)));
        }
        return (List<ItemStack>)ret;
    }
    
    public static ItemStack getContainerItem(ItemStack stack) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (stack.func_77973_b().hasContainerItem(stack)) {
            stack = stack.func_77973_b().getContainerItem(stack);
            if (!stack.func_190926_b() && stack.func_77984_f() && stack.func_77960_j() > stack.func_77958_k()) {
                return ItemStack.field_190927_a;
            }
            return stack;
        }
        else {
            if (stack.func_190916_E() > 1) {
                stack = stack.func_77946_l();
                stack.func_190920_e(stack.func_190916_E() - 1);
                return stack;
            }
            return ItemStack.field_190927_a;
        }
    }
    
    public static ItemStack cloneStack(final ItemStack stack, final int stackSize) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack retStack = stack.func_77946_l();
        retStack.func_190920_e(stackSize);
        return retStack;
    }
    
    public static boolean isEmpty(final IItemHandler itemHandler) {
        for (int i = 0; i < itemHandler.getSlots(); ++i) {
            if (!itemHandler.getStackInSlot(i).func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public static NBTTagCompound writeRecipeToNBT(final NBTTagCompound nbt, final IRecipeInfo recipe) {
        nbt.func_74778_a("RecipeType", recipe.getRecipeType().getName().toString());
        recipe.writeToNBT(nbt);
        return nbt;
    }
    
    public static IRecipeInfo readRecipeFromNBT(final NBTTagCompound nbt) {
        IRecipeInfo recipe = (IRecipeInfo)MiscUtil.RECIPE_CACHE.getIfPresent((Object)nbt);
        if (recipe != null && recipe.isValid()) {
            return recipe;
        }
        final IRecipeType recipeType = RecipeTypeRegistry.getRecipeType(new ResourceLocation(nbt.func_74779_i("RecipeType")));
        if (recipeType != null) {
            recipe = recipeType.getNewRecipeInfo();
            recipe.readFromNBT(nbt);
            MiscUtil.RECIPE_CACHE.put((Object)nbt, (Object)recipe);
            if (recipe.isValid()) {
                return recipe;
            }
        }
        return null;
    }
    
    public static boolean recipeEquals(final IRecipeInfo recipeA, final Object recipeInternalA, final IRecipeInfo recipeB, final Object recipeInternalB) {
        if (!Objects.equals(recipeInternalA, recipeInternalB)) {
            return false;
        }
        final List<ItemStack> inputsA = recipeA.getInputs();
        final List<ItemStack> inputsB = recipeB.getInputs();
        if (inputsA.size() != inputsB.size()) {
            return false;
        }
        final List<ItemStack> outputsA = recipeA.getOutputs();
        final List<ItemStack> outputsB = recipeB.getOutputs();
        if (outputsA.size() != outputsB.size()) {
            return false;
        }
        for (int i = 0; i < inputsA.size(); ++i) {
            if (!ItemStack.areItemStacksEqualUsingNBTShareTag((ItemStack)inputsA.get(i), (ItemStack)inputsB.get(i))) {
                return false;
            }
        }
        for (int i = 0; i < outputsA.size(); ++i) {
            if (!ItemStack.areItemStacksEqualUsingNBTShareTag((ItemStack)outputsA.get(i), (ItemStack)outputsB.get(i))) {
                return false;
            }
        }
        return true;
    }
    
    public static int recipeHashCode(final IRecipeInfo recipe, final Object recipeInternal) {
        final List<ItemStack> inputs = recipe.getInputs();
        final List<ItemStack> outputs = recipe.getOutputs();
        final Function<ItemStack, Object[]> decompose = (Function<ItemStack, Object[]>)(stack -> new Object[] { stack.func_77973_b(), stack.func_77952_i(), stack.func_190916_E(), stack.func_77978_p() });
        final Object[] toHash = { recipeInternal, inputs.stream().map((Function<? super Object, ?>)decompose).toArray(), outputs.stream().map((Function<? super Object, ?>)decompose).toArray() };
        return Arrays.deepHashCode(toHash);
    }
    
    public static boolean removeExactSet(final List<ItemStack> offered, final List<ItemStack> required, final boolean simulate) {
        final List<ItemStack> condensedRequired = condenseStacks(required, true);
        final List<ItemStack> condensedOffered = condenseStacks(offered, true);
    Label_0021:
        for (final ItemStack req : condensedRequired) {
            for (final ItemStack offer : condensedOffered) {
                if (req.func_190916_E() <= offer.func_190916_E() && req.func_77973_b() == offer.func_77973_b() && offer.func_77952_i() == req.func_77952_i()) {
                    if (!req.func_77942_o()) {
                        continue Label_0021;
                    }
                    if (ItemStack.areItemStackShareTagsEqual(req, offer)) {
                        continue Label_0021;
                    }
                    continue;
                }
            }
            return false;
        }
        if (simulate) {
            return true;
        }
        for (final ItemStack req : condensedRequired) {
            int count = req.func_190916_E();
            for (final ItemStack offer2 : offered) {
                if (!offer2.func_190926_b() && req.func_77973_b() == offer2.func_77973_b() && offer2.func_77952_i() == req.func_77952_i() && (!req.func_77942_o() || ItemStack.areItemStackShareTagsEqual(req, offer2))) {
                    final int toRemove = Math.min(count, offer2.func_190916_E());
                    offer2.func_190918_g(toRemove);
                    count -= toRemove;
                    if (count == 0) {
                        continue;
                    }
                    continue;
                }
            }
        }
        return true;
    }
    
    public static boolean arePatternsDisjoint(final List<IPackagePattern> patternList) {
        final ObjectRBTreeSet<Triple<Item, Integer, NBTTagCompound>> set = (ObjectRBTreeSet<Triple<Item, Integer, NBTTagCompound>>)new ObjectRBTreeSet((Comparator)Comparator.comparing(triple -> Triple.of((Object)((Item)triple.getLeft()).getRegistryName(), triple.getMiddle(), (Object)("" + triple.getRight()))));
        for (final IPackagePattern pattern : patternList) {
            final List<ItemStack> condensedInputs = condenseStacks(pattern.getInputs(), true);
            for (final ItemStack stack : condensedInputs) {
                final Triple<Item, Integer, NBTTagCompound> toAdd = (Triple<Item, Integer, NBTTagCompound>)Triple.of((Object)stack.func_77973_b(), (Object)stack.func_77952_i(), (Object)stack.func_77978_p());
                if (set.contains((Object)toAdd)) {
                    return false;
                }
                set.add((Object)toAdd);
            }
        }
        set.clear();
        return true;
    }
    
    public static ItemStack insertItem(final IItemHandler itemHandler, ItemStack stack, final boolean requireEmptySlot, final boolean simulate) {
        if (itemHandler == null || stack.func_190926_b()) {
            return stack;
        }
        if (!requireEmptySlot) {
            return ItemHandlerHelper.insertItem(itemHandler, stack, simulate);
        }
        for (int slot = 0; slot < itemHandler.getSlots(); ++slot) {
            if (itemHandler.getStackInSlot(slot).func_190926_b()) {
                stack = itemHandler.insertItem(slot, stack, simulate);
                if (stack.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
            }
        }
        return stack;
    }
    
    public static Runnable conditionalRunnable(final BooleanSupplier conditionSupplier, final Supplier<Runnable> trueRunnable, final Supplier<Runnable> falseRunnable) {
        return () -> (conditionSupplier.getAsBoolean() ? trueRunnable : falseRunnable).get().run();
    }
    
    public static <T> Supplier<T> conditionalSupplier(final BooleanSupplier conditionSupplier, final Supplier<Supplier<T>> trueSupplier, final Supplier<Supplier<T>> falseSupplier) {
        return (Supplier<T>)(() -> (conditionSupplier.getAsBoolean() ? trueSupplier : falseSupplier).get().get());
    }
    
    static {
        RECIPE_CACHE = CacheBuilder.newBuilder().maximumSize(500L).build();
        LOGGER = LogManager.getLogger();
    }
}
