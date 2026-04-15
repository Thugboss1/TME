// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.oredict;

import java.util.HashMap;
import crafttweaker.mc1120.util.CraftTweakerHacks;
import java.util.Objects;
import crafttweaker.api.item.IItemTransformer;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.item.IngredientOr;
import crafttweaker.api.item.IItemCondition;
import crafttweaker.api.oredict.IngredientOreDict;
import crafttweaker.util.ArrayUtil;
import crafttweaker.api.item.IItemTransformerNew;
import crafttweaker.api.item.IngredientStack;
import crafttweaker.api.item.IIngredient;
import java.util.Collections;
import crafttweaker.api.liquid.ILiquidStack;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.mc1120.actions.ActionOreDictMirror;
import java.util.Iterator;
import crafttweaker.mc1120.actions.ActionOreDictRemoveItem;
import java.util.ArrayList;
import crafttweaker.mc1120.actions.ActionOreDictAddAll;
import crafttweaker.IAction;
import crafttweaker.mc1120.actions.ActionOreDictAddItem;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.mc1120.CraftTweaker;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.OreIngredient;
import crafttweaker.api.item.IItemStack;
import java.util.Map;
import java.lang.reflect.Field;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import java.util.List;
import crafttweaker.api.oredict.IOreDictEntry;

public class MCOreDictEntry implements IOreDictEntry
{
    private static final List<NonNullList<ItemStack>> OREDICT_CONTENTS;
    private static final List<NonNullList<ItemStack>> OREDICT_CONTENTS_UN;
    private static final Field ORE_FIELD;
    public static final Map<String, List<IItemStack>> REMOVED_CONTENTS;
    private final String id;
    
    public MCOreDictEntry(final String id) {
        this.id = id;
    }
    
    public static MCOreDictEntry getFromIngredient(final OreIngredient oreIngredient) {
        if (MCOreDictEntry.ORE_FIELD != null) {
            try {
                final NonNullList<ItemStack> ores = (NonNullList<ItemStack>)MCOreDictEntry.ORE_FIELD.get(oreIngredient);
                for (final String oreName : OreDictionary.getOreNames()) {
                    if (ores == OreDictionary.getOres(oreName, false)) {
                        return new MCOreDictEntry(oreName);
                    }
                }
            }
            catch (final IllegalAccessException e) {
                CraftTweaker.LOG.catching((Throwable)e);
            }
        }
        return null;
    }
    
    public static List<NonNullList<ItemStack>> getOredictContents() {
        return MCOreDictEntry.OREDICT_CONTENTS;
    }
    
    public static List<NonNullList<ItemStack>> getOredictContentsUn() {
        return MCOreDictEntry.OREDICT_CONTENTS_UN;
    }
    
    public String getId() {
        return this.id;
    }
    
    @Override
    public String getName() {
        return this.id;
    }
    
    @Override
    public boolean isEmpty() {
        return OreDictionary.getOres(this.getName()).isEmpty();
    }
    
    @Override
    public IItemStack getFirstItem() {
        final List<IItemStack> items = this.getItems();
        if (items.isEmpty()) {
            CraftTweakerAPI.logInfo("No first item found for oredict " + this.getName() + "! Replacing with null reference");
            return null;
        }
        return items.get(0);
    }
    
    @Override
    public void add(final IItemStack... items) {
        final List<IItemStack> removedContents = MCOreDictEntry.REMOVED_CONTENTS.get(this.id);
        for (final IItemStack item : items) {
            if (removedContents != null) {
                removedContents.removeIf(removedItem -> removedItem.matches(item));
            }
            final ItemStack stack = CraftTweakerMC.getItemStack(item);
            if (!stack.func_190926_b()) {
                CraftTweakerAPI.apply(new ActionOreDictAddItem(this.id, stack));
            }
        }
    }
    
    @Override
    public void addItems(final IItemStack[] items) {
        this.add(items);
    }
    
    @Override
    public void addAll(final IOreDictEntry... entries) {
        for (final IOreDictEntry entry : entries) {
            if (entry instanceof MCOreDictEntry) {
                CraftTweakerAPI.apply(new ActionOreDictAddAll(this.id, ((MCOreDictEntry)entry).id));
            }
            else {
                CraftTweakerAPI.logError("not a valid entry! " + entry.toString());
            }
        }
    }
    
    @Override
    public void remove(final IItemStack... items) {
        MCOreDictEntry.REMOVED_CONTENTS.computeIfAbsent(this.id, s -> new ArrayList());
        for (final IItemStack item : items) {
            MCOreDictEntry.REMOVED_CONTENTS.get(this.id).add(item);
            ItemStack result = ItemStack.field_190927_a;
            for (final ItemStack itemStack : OreDictionary.getOres(this.id)) {
                if (item.matches(CraftTweakerMC.getIItemStackForMatching(itemStack, true))) {
                    result = itemStack;
                    break;
                }
            }
            if (!result.func_190926_b()) {
                CraftTweakerAPI.apply(new ActionOreDictRemoveItem(this.id, result));
            }
        }
    }
    
    @Override
    public void removeItems(final IItemStack[] items) {
        this.remove(items);
    }
    
    @Override
    public boolean contains(final IItemStack item) {
        for (final ItemStack itemStack : OreDictionary.getOres(this.getName())) {
            if (CraftTweakerMC.matches(item, itemStack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void mirror(final IOreDictEntry other) {
        if (other instanceof MCOreDictEntry) {
            CraftTweakerAPI.apply(new ActionOreDictMirror(this.id, ((MCOreDictEntry)other).id));
        }
        else {
            CraftTweakerAPI.logError("not a valid oredict entry");
        }
    }
    
    @Override
    public String getMark() {
        return null;
    }
    
    @Override
    public int getAmount() {
        return 1;
    }
    
    @Override
    public List<IItemStack> getItems() {
        return OreDictionary.getOres(this.getName()).stream().map(CraftTweakerMC::getIItemStackWildcardSize).collect((Collector<? super Object, ?, List<IItemStack>>)Collectors.toList());
    }
    
    @Override
    public IItemStack[] getItemArray() {
        final List<IItemStack> items = this.getItems();
        return items.toArray(new IItemStack[0]);
    }
    
    @Override
    public List<ILiquidStack> getLiquids() {
        return Collections.emptyList();
    }
    
    @Override
    public IIngredient amount(final int amount) {
        return new IngredientStack(this, amount);
    }
    
    @Override
    public IIngredient transformNew(final IItemTransformerNew transformer) {
        return new IngredientOreDict(this, null, ArrayUtil.EMPTY_CONDITIONS, new IItemTransformerNew[] { transformer }, ArrayUtil.EMPTY_TRANSFORMERS_NEW);
    }
    
    @Override
    public IIngredient only(final IItemCondition condition) {
        return new IngredientOreDict(this, null, new IItemCondition[] { condition }, ArrayUtil.EMPTY_TRANSFORMERS, ArrayUtil.EMPTY_TRANSFORMERS_NEW);
    }
    
    @Override
    public IIngredient marked(final String mark) {
        return new IngredientOreDict(this, mark, ArrayUtil.EMPTY_CONDITIONS, ArrayUtil.EMPTY_TRANSFORMERS, ArrayUtil.EMPTY_TRANSFORMERS_NEW);
    }
    
    @Override
    public IIngredient or(final IIngredient ingredient) {
        return new IngredientOr(this, ingredient);
    }
    
    @Override
    public boolean matches(final IItemStack item) {
        return this.contains(item);
    }
    
    @Override
    public boolean matchesExact(final IItemStack item) {
        return this.contains(item);
    }
    
    @Override
    public boolean matches(final ILiquidStack liquid) {
        return false;
    }
    
    @Override
    public boolean contains(final IIngredient ingredient) {
        if (ingredient == null) {
            return false;
        }
        final List<IItemStack> items = ingredient.getItems();
        for (final IItemStack item : items) {
            if (!this.matches(item)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public IItemStack applyTransform(final IItemStack item, final IPlayer byPlayer) {
        return item;
    }
    
    @Override
    public IItemStack applyNewTransform(final IItemStack item) {
        return item;
    }
    
    @Override
    public boolean hasNewTransformers() {
        return false;
    }
    
    @Override
    public boolean hasTransformers() {
        return false;
    }
    
    @Override
    public IIngredient transform(final IItemTransformer transformer) {
        return new IngredientOreDict(this, null, ArrayUtil.EMPTY_CONDITIONS, ArrayUtil.EMPTY_TRANSFORMERS, new IItemTransformer[] { transformer });
    }
    
    @Override
    public Object getInternal() {
        return this.id;
    }
    
    @Override
    public String toCommandString() {
        return this.toString();
    }
    
    @Override
    public String toString() {
        return "<ore:" + this.id + ">";
    }
    
    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof MCOreDictEntry && Objects.equals(((MCOreDictEntry)other).id, this.id);
    }
    
    static {
        OREDICT_CONTENTS = CraftTweakerHacks.getOreIdStacks();
        OREDICT_CONTENTS_UN = CraftTweakerHacks.getOreIdStacksUn();
        REMOVED_CONTENTS = new HashMap<String, List<IItemStack>>();
        Field toSet = null;
        try {
            toSet = OreIngredient.class.getDeclaredField("ores");
            toSet.setAccessible(true);
        }
        catch (final NoSuchFieldException e) {
            CraftTweaker.LOG.catching((Throwable)e);
        }
        ORE_FIELD = toSet;
    }
}
