// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTBase;
import java.util.ArrayList;
import mezz.jei.util.Log;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import java.util.Arrays;
import net.minecraft.item.crafting.Ingredient;
import mezz.jei.util.ErrorUtil;
import java.util.Collections;
import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;
import mezz.jei.api.gui.IGuiIngredient;
import javax.annotation.Nullable;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.EnumMap;
import net.minecraft.item.ItemStack;
import java.util.Map;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.recipe.IStackHelper;

public class StackHelper implements IStackHelper
{
    private final ISubtypeRegistry subtypeRegistry;
    private final Map<UidMode, Map<ItemStack, String>> uidCache;
    private boolean uidCacheEnabled;
    
    public StackHelper(final ISubtypeRegistry subtypeRegistry) {
        this.uidCache = new EnumMap<UidMode, Map<ItemStack, String>>(UidMode.class);
        this.uidCacheEnabled = true;
        this.subtypeRegistry = subtypeRegistry;
        for (final UidMode mode : UidMode.values()) {
            this.uidCache.put(mode, new IdentityHashMap<ItemStack, String>());
        }
    }
    
    public void enableUidCache() {
        this.uidCacheEnabled = true;
    }
    
    public void disableUidCache() {
        for (final UidMode mode : UidMode.values()) {
            this.uidCache.put(mode, new IdentityHashMap<ItemStack, String>());
        }
        this.uidCacheEnabled = false;
    }
    
    @Nullable
    public String getOreDictEquivalent(final Collection<ItemStack> itemStacks) {
        if (itemStacks.size() < 2) {
            return null;
        }
        final ItemStack firstStack = itemStacks.iterator().next();
        if (firstStack != null) {
            for (final int oreId : OreDictionary.getOreIDs(firstStack)) {
                final String oreName = OreDictionary.getOreName(oreId);
                List<ItemStack> ores = (List<ItemStack>)OreDictionary.getOres(oreName);
                ores = this.getAllSubtypes(ores);
                if (this.containsSameStacks(itemStacks, ores)) {
                    return oreName;
                }
            }
        }
        return null;
    }
    
    public MatchingItemsResult getMatchingItems(final Map<Integer, ItemStack> availableItemStacks, final Map<Integer, ? extends IGuiIngredient<ItemStack>> ingredientsMap) {
        final MatchingItemsResult matchingItemResult = new MatchingItemsResult();
        int recipeSlotNumber = -1;
        final SortedSet<Integer> keys = new TreeSet<Integer>(ingredientsMap.keySet());
        for (final Integer key : keys) {
            final IGuiIngredient<ItemStack> ingredient = (IGuiIngredient<ItemStack>)ingredientsMap.get(key);
            if (!ingredient.isInput()) {
                continue;
            }
            ++recipeSlotNumber;
            final List<ItemStack> requiredStacks = ingredient.getAllIngredients();
            if (requiredStacks.isEmpty()) {
                continue;
            }
            final Integer matching = this.containsAnyStackIndexed(availableItemStacks, requiredStacks);
            if (matching == null) {
                matchingItemResult.missingItems.add(key);
            }
            else {
                final ItemStack matchingStack = availableItemStacks.get(matching);
                matchingStack.func_190918_g(1);
                if (matchingStack.func_190916_E() == 0) {
                    availableItemStacks.remove(matching);
                }
                matchingItemResult.matchingItems.put(recipeSlotNumber, matching);
            }
        }
        return matchingItemResult;
    }
    
    public boolean containsSameStacks(final Collection<ItemStack> stacks, final Collection<ItemStack> contains) {
        return this.containsSameStacks((Iterable<ItemStackMatchable<Object>>)new MatchingIterable(stacks), (Iterable<ItemStackMatchable<Object>>)new MatchingIterable(contains));
    }
    
    public <R> boolean containsSameStacks(final Iterable<ItemStackMatchable<R>> stacks, final Iterable<ItemStackMatchable<R>> contains) {
        for (final ItemStackMatchable stack : contains) {
            if (this.containsStack(stacks, stack) == null) {
                return false;
            }
        }
        for (final ItemStackMatchable stack : stacks) {
            if (this.containsStack(contains, stack) == null) {
                return false;
            }
        }
        return true;
    }
    
    @Nullable
    public Integer containsAnyStackIndexed(final Map<Integer, ItemStack> stacks, final Iterable<ItemStack> contains) {
        final MatchingIndexed matchingStacks = new MatchingIndexed(stacks);
        final MatchingIterable matchingContains = new MatchingIterable(contains);
        return this.containsStackMatchable((Iterable<ItemStackMatchable<Integer>>)matchingStacks, (Iterable<ItemStackMatchable<Object>>)matchingContains);
    }
    
    @Nullable
    public ItemStack containsStack(final Iterable<ItemStack> stacks, final ItemStack contains) {
        final List<ItemStack> containsList = Collections.singletonList(contains);
        return this.containsAnyStack(stacks, containsList);
    }
    
    @Nullable
    @Override
    public ItemStack containsAnyStack(final Iterable<ItemStack> stacks, final Iterable<ItemStack> contains) {
        ErrorUtil.checkNotNull(stacks, "stacks");
        ErrorUtil.checkNotNull(contains, "contains");
        final MatchingIterable matchingStacks = new MatchingIterable(stacks);
        final MatchingIterable matchingContains = new MatchingIterable(contains);
        return this.containsStackMatchable((Iterable<ItemStackMatchable<ItemStack>>)matchingStacks, (Iterable<ItemStackMatchable<Object>>)matchingContains);
    }
    
    @Nullable
    public <R, T> R containsStackMatchable(final Iterable<ItemStackMatchable<R>> stacks, final Iterable<ItemStackMatchable<T>> contains) {
        for (final ItemStackMatchable<?> containStack : contains) {
            final R matchingStack = this.containsStack(stacks, containStack);
            if (matchingStack != null) {
                return matchingStack;
            }
        }
        return null;
    }
    
    @Nullable
    public <R> R containsStack(final Iterable<ItemStackMatchable<R>> stacks, final ItemStackMatchable<?> contains) {
        for (final ItemStackMatchable<R> stack : stacks) {
            if (this.isEquivalent(contains.getStack(), stack.getStack())) {
                return stack.getResult();
            }
        }
        return null;
    }
    
    @Override
    public boolean isEquivalent(@Nullable final ItemStack lhs, @Nullable final ItemStack rhs) {
        if (lhs == rhs) {
            return true;
        }
        if (lhs == null || rhs == null) {
            return false;
        }
        if (lhs.func_77973_b() != rhs.func_77973_b()) {
            return false;
        }
        final String keyLhs = this.getUniqueIdentifierForStack(lhs, UidMode.NORMAL);
        final String keyRhs = this.getUniqueIdentifierForStack(rhs, UidMode.NORMAL);
        return keyLhs.equals(keyRhs);
    }
    
    public List<ItemStack> getMatchingStacks(final Ingredient ingredient) {
        if (ingredient == Ingredient.field_193370_a) {
            return Collections.emptyList();
        }
        final ItemStack[] matchingStacks = ingredient.func_193365_a();
        if (matchingStacks == null) {
            return Collections.emptyList();
        }
        if (matchingStacks.length > 0) {
            return Arrays.asList(matchingStacks);
        }
        return this.getAllSubtypes(Arrays.asList(ingredient.field_193371_b));
    }
    
    @Override
    public List<ItemStack> getSubtypes(@Nullable final ItemStack itemStack) {
        if (itemStack == null || itemStack.func_190926_b()) {
            return Collections.emptyList();
        }
        if (itemStack.func_77952_i() != 32767) {
            return Collections.singletonList(itemStack);
        }
        final NonNullList<ItemStack> subtypes = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.addSubtypesToList((List<ItemStack>)subtypes, itemStack);
        return (List<ItemStack>)subtypes;
    }
    
    private void addSubtypesToList(final List<ItemStack> subtypeList, final ItemStack itemStack) {
        final Item item = itemStack.func_77973_b();
        final int stackSize = itemStack.func_190916_E();
        for (final CreativeTabs itemTab : item.getCreativeTabs()) {
            if (itemTab == null) {
                final ItemStack copy = itemStack.func_77946_l();
                copy.func_77964_b(0);
                subtypeList.add(copy);
            }
            else {
                this.addSubtypesFromCreativeTabToList(subtypeList, item, stackSize, itemTab);
            }
        }
    }
    
    public void addSubtypesToList(final List<ItemStack> subtypeList, final Item item) {
        for (final CreativeTabs itemTab : item.getCreativeTabs()) {
            if (itemTab == null) {
                subtypeList.add(new ItemStack(item, 1));
            }
            else {
                this.addSubtypesFromCreativeTabToList(subtypeList, item, 1, itemTab);
            }
        }
    }
    
    private void addSubtypesFromCreativeTabToList(final List<ItemStack> subtypeList, final Item item, final int stackSize, final CreativeTabs itemTab) {
        final NonNullList<ItemStack> subItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        try {
            item.func_150895_a(itemTab, (NonNullList)subItems);
        }
        catch (final RuntimeException | LinkageError e) {
            Log.get().warn("Caught a crash while getting sub-items of {}", (Object)item, (Object)e);
        }
        for (final ItemStack subItem : subItems) {
            if (subItem.func_190926_b()) {
                Log.get().warn("Found an empty subItem of {}", (Object)item);
            }
            else if (subItem.func_77960_j() == 32767) {
                final String itemStackInfo = ErrorUtil.getItemStackInfo(subItem);
                Log.get().error("Found an subItem of {} with wildcard metadata: {}", (Object)item, (Object)itemStackInfo);
            }
            else if (subItem.func_190916_E() != stackSize) {
                final ItemStack subItemCopy = subItem.func_77946_l();
                subItemCopy.func_190920_e(stackSize);
                subtypeList.add(subItemCopy);
            }
            else {
                subtypeList.add(subItem);
            }
        }
    }
    
    @Override
    public List<ItemStack> getAllSubtypes(@Nullable final Iterable stacks) {
        if (stacks == null) {
            return Collections.emptyList();
        }
        final List<ItemStack> allSubtypes = new ArrayList<ItemStack>();
        this.addSubtypesToList(allSubtypes, stacks);
        if (isAllNulls(allSubtypes)) {
            return Collections.emptyList();
        }
        return allSubtypes;
    }
    
    private static boolean isAllNulls(final Iterable<?> iterable) {
        for (final Object element : iterable) {
            if (element != null) {
                return false;
            }
        }
        return true;
    }
    
    private void addSubtypesToList(final List<ItemStack> subtypesList, final Iterable stacks) {
        for (final Object obj : stacks) {
            if (obj instanceof ItemStack) {
                final ItemStack itemStack = (ItemStack)obj;
                if (itemStack.func_190926_b()) {
                    continue;
                }
                if (itemStack.func_77952_i() == 32767) {
                    this.addSubtypesToList(subtypesList, itemStack);
                }
                else {
                    subtypesList.add(itemStack);
                }
            }
            else if (obj instanceof Iterable) {
                this.addSubtypesToList(subtypesList, (Iterable)obj);
            }
            else if (obj != null) {
                Log.get().error("Unknown object found: {}", obj);
            }
            else {
                subtypesList.add(null);
            }
        }
    }
    
    @Override
    public List<List<ItemStack>> expandRecipeItemStackInputs(@Nullable final List inputs) {
        if (inputs == null) {
            return Collections.emptyList();
        }
        return this.expandRecipeItemStackInputs(inputs, true);
    }
    
    public List<List<ItemStack>> expandRecipeItemStackInputs(final List inputs, final boolean expandSubtypes) {
        final List<List<ItemStack>> expandedInputs = new ArrayList<List<ItemStack>>();
        for (final Object input : inputs) {
            final List<ItemStack> expandedInput = (List<ItemStack>)this.toItemStackList(input, expandSubtypes);
            expandedInputs.add(expandedInput);
        }
        return expandedInputs;
    }
    
    public NonNullList<ItemStack> toItemStackList(@Nullable final Object stacks) {
        if (stacks == null) {
            return (NonNullList<ItemStack>)NonNullList.func_191196_a();
        }
        return this.toItemStackList(stacks, true);
    }
    
    public NonNullList<ItemStack> toItemStackList(final Object stacks, final boolean expandSubtypes) {
        final UniqueItemStackListBuilder itemStackListBuilder = new UniqueItemStackListBuilder(this);
        this.toItemStackList(itemStackListBuilder, stacks, expandSubtypes);
        return itemStackListBuilder.build();
    }
    
    private void toItemStackList(final UniqueItemStackListBuilder itemStackListBuilder, @Nullable final Object input, final boolean expandSubtypes) {
        if (input instanceof ItemStack) {
            this.toItemStackList(itemStackListBuilder, (ItemStack)input, expandSubtypes);
        }
        else if (input instanceof String) {
            final List<ItemStack> stacks = (List<ItemStack>)OreDictionary.getOres((String)input);
            for (final ItemStack stack : stacks) {
                this.toItemStackList(itemStackListBuilder, stack, expandSubtypes);
            }
        }
        else if (input instanceof Ingredient) {
            final List<ItemStack> stacks = this.getMatchingStacks((Ingredient)input);
            for (final ItemStack stack : stacks) {
                this.toItemStackList(itemStackListBuilder, stack, expandSubtypes);
            }
        }
        else if (input instanceof Iterable) {
            for (final Object obj : (Iterable)input) {
                this.toItemStackList(itemStackListBuilder, obj, expandSubtypes);
            }
        }
        else if (input != null) {
            Log.get().error("Unknown object found: {}", input);
        }
    }
    
    private void toItemStackList(final UniqueItemStackListBuilder itemStackListBuilder, @Nullable final ItemStack itemStack, final boolean expandSubtypes) {
        if (itemStack != null) {
            if (expandSubtypes && itemStack.func_77960_j() == 32767) {
                final List<ItemStack> subtypes = this.getSubtypes(itemStack);
                for (final ItemStack subtype : subtypes) {
                    itemStackListBuilder.add(subtype);
                }
            }
            else {
                itemStackListBuilder.add(itemStack);
            }
        }
    }
    
    public String getUniqueIdentifierForStack(final ItemStack stack) {
        return this.getUniqueIdentifierForStack(stack, UidMode.NORMAL);
    }
    
    public String getUniqueIdentifierForStack(final ItemStack stack, final UidMode mode) {
        ErrorUtil.checkNotEmpty(stack, "stack");
        if (this.uidCacheEnabled) {
            final String result = (String)this.uidCache.get(mode).get(stack);
            if (result != null) {
                return result;
            }
        }
        final Item item = stack.func_77973_b();
        final ResourceLocation itemName = item.getRegistryName();
        if (itemName == null) {
            final String stackInfo = ErrorUtil.getItemStackInfo(stack);
            throw new IllegalStateException("Item has no registry name: " + stackInfo);
        }
        final StringBuilder itemKey = new StringBuilder(itemName.toString());
        final int metadata = stack.func_77960_j();
        if (mode != UidMode.WILDCARD && metadata != 32767) {
            final String subtypeInfo = this.subtypeRegistry.getSubtypeInfo(stack);
            if (subtypeInfo != null) {
                if (!subtypeInfo.isEmpty()) {
                    itemKey.append(':').append(subtypeInfo);
                }
            }
            else if (mode == UidMode.FULL) {
                itemKey.append(':').append(metadata);
                final NBTTagCompound serializedNbt = stack.serializeNBT();
                final NBTTagCompound nbtTagCompound = serializedNbt.func_74775_l("tag").func_74737_b();
                if (serializedNbt.func_74764_b("ForgeCaps")) {
                    final NBTTagCompound forgeCaps = serializedNbt.func_74775_l("ForgeCaps");
                    if (!forgeCaps.func_82582_d()) {
                        nbtTagCompound.func_74782_a("ForgeCaps", (NBTBase)forgeCaps);
                    }
                }
                if (!nbtTagCompound.func_82582_d()) {
                    itemKey.append(':').append(nbtTagCompound);
                }
            }
            else if (stack.func_77981_g()) {
                itemKey.append(':').append(metadata);
            }
        }
        final String result2 = itemKey.toString();
        if (this.uidCacheEnabled) {
            this.uidCache.get(mode).put(stack, result2);
        }
        return result2;
    }
    
    public enum UidMode
    {
        NORMAL, 
        WILDCARD, 
        FULL;
    }
    
    public static class MatchingItemsResult
    {
        public final Map<Integer, Integer> matchingItems;
        public final List<Integer> missingItems;
        
        public MatchingItemsResult() {
            this.matchingItems = new HashMap<Integer, Integer>();
            this.missingItems = new ArrayList<Integer>();
        }
    }
    
    private abstract static class DelegateIterator<T, R> implements Iterator<R>
    {
        protected final Iterator<T> delegate;
        
        public DelegateIterator(final Iterator<T> delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public boolean hasNext() {
            return this.delegate.hasNext();
        }
        
        @Override
        public void remove() {
            this.delegate.remove();
        }
    }
    
    private static class MatchingIterable implements Iterable<ItemStackMatchable<ItemStack>>
    {
        private final Iterable<ItemStack> list;
        
        public MatchingIterable(final Iterable<ItemStack> list) {
            this.list = list;
        }
        
        @Override
        public Iterator<ItemStackMatchable<ItemStack>> iterator() {
            final Iterator<ItemStack> stacks = this.list.iterator();
            return new DelegateIterator<ItemStack, ItemStackMatchable<ItemStack>>(stacks) {
                @Override
                public ItemStackMatchable<ItemStack> next() {
                    final ItemStack stack = (ItemStack)this.delegate.next();
                    return new ItemStackMatchable<ItemStack>() {
                        @Nullable
                        @Override
                        public ItemStack getStack() {
                            return stack;
                        }
                        
                        @Nullable
                        @Override
                        public ItemStack getResult() {
                            return stack;
                        }
                    };
                }
            };
        }
    }
    
    private static class MatchingIndexed implements Iterable<ItemStackMatchable<Integer>>
    {
        private final Map<Integer, ItemStack> map;
        
        public MatchingIndexed(final Map<Integer, ItemStack> map) {
            this.map = map;
        }
        
        @Override
        public Iterator<ItemStackMatchable<Integer>> iterator() {
            return new DelegateIterator<Map.Entry<Integer, ItemStack>, ItemStackMatchable<Integer>>(this.map.entrySet().iterator()) {
                @Override
                public ItemStackMatchable<Integer> next() {
                    final Map.Entry<Integer, ItemStack> entry = (Map.Entry<Integer, ItemStack>)this.delegate.next();
                    return new ItemStackMatchable<Integer>() {
                        @Override
                        public ItemStack getStack() {
                            return entry.getValue();
                        }
                        
                        @Override
                        public Integer getResult() {
                            return entry.getKey();
                        }
                    };
                }
            };
        }
    }
    
    private interface ItemStackMatchable<R>
    {
        @Nullable
        ItemStack getStack();
        
        @Nullable
        R getResult();
    }
}
