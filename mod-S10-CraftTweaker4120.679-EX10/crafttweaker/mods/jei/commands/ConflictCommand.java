// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei.commands;

import java.util.Arrays;
import java.util.Objects;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ContiguousSet;
import com.google.common.collect.DiscreteDomain;
import java.io.Serializable;
import java.util.Set;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;
import java.util.AbstractMap;
import net.minecraft.item.Item;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.ingredients.Ingredients;
import mezz.jei.plugins.vanilla.crafting.TippedArrowRecipeWrapper;
import mezz.jei.api.recipe.wrapper.ICraftingRecipeWrapper;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.plugins.vanilla.crafting.CraftingRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import gnu.trove.map.hash.TIntObjectHashMap;
import crafttweaker.mc1120.CraftTweaker;
import java.util.Map;
import java.util.Comparator;
import crafttweaker.CraftTweakerAPI;
import net.minecraftforge.fml.common.Loader;
import crafttweaker.mods.jei.JEIAddonPlugin;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import net.minecraft.util.text.ITextComponent;
import java.util.ArrayList;
import com.google.common.collect.Range;
import gnu.trove.map.TIntObjectMap;
import java.util.List;
import crafttweaker.mc1120.commands.CraftTweakerCommand;

public class ConflictCommand extends CraftTweakerCommand
{
    public static final CraftRecipeEntryComparator CRAFT_RECIPE_ENTRY_COMPARATOR;
    private List<CraftingRecipeEntry> craftingRecipeEntries;
    private TIntObjectMap<Range<Integer>> rangeMap;
    
    public ConflictCommand() {
        super("conflict");
        this.craftingRecipeEntries = new ArrayList<CraftingRecipeEntry>();
    }
    
    @Override
    protected void init() {
        this.setDescription(SpecialMessagesChat.getClickableCommandText("§2/ct conflict", "/ct conflict", true), SpecialMessagesChat.getNormalMessage(" §3Lists all conflicting crafting recipes in the game"), SpecialMessagesChat.getNormalMessage(" §3Might take a bit of time depending on the size of the pack"), SpecialMessagesChat.getNormalMessage(" §3This needs to be run on a client and with JEI installed"));
    }
    
    @Override
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (JEIAddonPlugin.recipeRegistry == null || !Loader.isModLoaded("jei")) {
            sender.func_145747_a(SpecialMessagesChat.getNormalMessage("§4This command can only be executed on the Client and with JEI installed"));
            CraftTweakerAPI.logWarning("JEI plugin not loaded!");
        }
        else {
            sender.func_145747_a(SpecialMessagesChat.getNormalMessage("§6Running Conflict scan. This might take a while"));
            new Thread("ConflictScan_mc_thread") {
                @Override
                public void run() {
                    try {
                        ConflictCommand.this.runConflictScan();
                        sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("Conflicting Recipe list generated", sender));
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
            }.start();
        }
    }
    
    private void runConflictScan() {
        if (JEIAddonPlugin.recipeRegistry == null || !Loader.isModLoaded("jei")) {
            CraftTweakerAPI.logWarning("JEI plugin not loaded yet!");
            CraftTweakerAPI.logWarning("This command can only be used on a client and with JEI installed");
            return;
        }
        this.craftingRecipeEntries.clear();
        if (this.rangeMap != null) {
            this.rangeMap.clear();
        }
        this.gatherRecipes();
        this.craftingRecipeEntries.sort(ConflictCommand.CRAFT_RECIPE_ENTRY_COMPARATOR);
        (this.rangeMap = this.getRangeForSize()).forEachEntry((k, v) -> {
            CraftTweaker.LOG.info(k + ": " + v);
            return true;
        });
        final List<Map.Entry<CraftingRecipeEntry, CraftingRecipeEntry>> conflictingRecipes = new ArrayList<Map.Entry<CraftingRecipeEntry, CraftingRecipeEntry>>();
        final int maxCount = this.craftingRecipeEntries.size();
        float lastProgress = 0.0f;
        for (int i = 0; i < maxCount; ++i) {
            this.craftingRecipeEntries.get(i).checkAllConflicting(conflictingRecipes);
            final float progress = i / (float)maxCount;
            if (progress - lastProgress > 0.05) {
                final int percentage = (int)(progress * 100.0f);
                CraftTweaker.LOG.info("Current Progress on the scan: " + percentage + "%");
                lastProgress = progress;
            }
        }
        CraftTweakerAPI.logInfo("Conflicting: " + conflictingRecipes.size());
        conflictingRecipes.forEach(it -> {
            final String shape1 = it.getKey().shapedRecipe ? "[Shaped] " : "[Shapeless] ";
            final String shape2 = it.getValue().shapedRecipe ? "[Shaped] " : "[Shapeless] ";
            final String name1 = "<" + it.getKey().output.func_77973_b().getRegistryName() + ":" + it.getKey().output.func_77960_j() + "> * " + it.getKey().output.func_190916_E();
            final String name2 = "<" + it.getValue().output.func_77973_b().getRegistryName() + ":" + it.getValue().output.func_77960_j() + "> * " + it.getValue().output.func_190916_E();
            final String name1dp = "[" + it.getKey().recipeName + "](" + it.getKey().output.func_82833_r() + ") ";
            final String name2dp = "[" + it.getValue().recipeName + "](" + it.getValue().output.func_82833_r() + ") ";
            CraftTweakerAPI.logInfo(shape1 + name1dp + name1 + " conflicts with " + shape2 + name2dp + name2);
        });
    }
    
    private TIntObjectMap<Range<Integer>> getRangeForSize() {
        final TIntObjectMap<Range<Integer>> rangeMap = (TIntObjectMap<Range<Integer>>)new TIntObjectHashMap();
        int recipeSize = 0;
        int recipeCount = 0;
        for (int i = 0; i < this.craftingRecipeEntries.size(); ++i) {
            final CraftingRecipeEntry current = this.craftingRecipeEntries.get(i);
            if (recipeSize == current.recipeSize) {
                ++recipeCount;
            }
            if (current.recipeSize > recipeSize) {
                rangeMap.put(recipeSize, (Object)Range.closedOpen((Comparable)(i - recipeCount), (Comparable)i));
                recipeSize = current.recipeSize;
                recipeCount = 1;
            }
        }
        rangeMap.put(recipeSize, (Object)Range.closedOpen((Comparable)(this.craftingRecipeEntries.size() - recipeCount), (Comparable)this.craftingRecipeEntries.size()));
        return rangeMap;
    }
    
    private void gatherRecipes() {
        final IRecipeRegistry reg = JEIAddonPlugin.recipeRegistry;
        for (final IRecipeCategory<?> category : reg.getRecipeCategories()) {
            if (category instanceof CraftingRecipeCategory) {
                final List<? extends IRecipeWrapper> wrappers = reg.getRecipeWrappers((IRecipeCategory)category);
                for (final IRecipeWrapper wrapper : wrappers) {
                    if (wrapper instanceof ICraftingRecipeWrapper && !(wrapper instanceof TippedArrowRecipeWrapper)) {
                        final ICraftingRecipeWrapper wrap = (ICraftingRecipeWrapper)wrapper;
                        final IIngredients ing = (IIngredients)new Ingredients();
                        wrap.getIngredients(ing);
                        final List<List<ItemStack>> inputs = ing.getInputs(VanillaTypes.ITEM);
                        final List<List<ItemStack>> outputs = ing.getOutputs(VanillaTypes.ITEM);
                        final ItemStack output = (outputs.size() > 0) ? ((outputs.get(0) != null) ? ((outputs.get(0).size() > 0) ? outputs.get(0).get(0) : null) : null) : null;
                        if (output == null) {
                            continue;
                        }
                        for (final List<ItemStack> input : inputs) {
                            if (input.size() > 50) {
                                CraftTweakerAPI.logInfo("trimming list of size = " + input.size() + " for recipe with output " + output.func_77973_b().getRegistryName() + ":" + output.func_77960_j());
                                final Set<Map.Entry<Item, Integer>> hasAlready = new HashSet<Map.Entry<Item, Integer>>();
                                final Iterator<ItemStack> iter = input.iterator();
                                while (iter.hasNext()) {
                                    final ItemStack stack = iter.next();
                                    final AbstractMap.SimpleEntry<Item, Integer> entry = new AbstractMap.SimpleEntry<Item, Integer>(stack.func_77973_b(), stack.func_77960_j());
                                    if (hasAlready.contains(entry)) {
                                        iter.remove();
                                    }
                                    else {
                                        hasAlready.add(entry);
                                    }
                                }
                            }
                        }
                        if (wrapper instanceof IShapedCraftingRecipeWrapper) {
                            this.craftingRecipeEntries.add(new CraftingRecipeEntry(inputs, output, ((IShapedCraftingRecipeWrapper)wrapper).getWidth(), ((IShapedCraftingRecipeWrapper)wrapper).getHeight(), (wrap.getRegistryName() == null) ? "noname" : wrap.getRegistryName().toString()));
                        }
                        else {
                            this.craftingRecipeEntries.add(new CraftingRecipeEntry(inputs, output, (wrap.getRegistryName() == null) ? "noname" : wrap.getRegistryName().toString()));
                        }
                    }
                }
            }
        }
    }
    
    public void dumpRecipes() {
        for (final CraftingRecipeEntry entry : this.craftingRecipeEntries) {
            final String s = entry.toString();
            CraftTweakerAPI.logInfo(s);
        }
    }
    
    static {
        CRAFT_RECIPE_ENTRY_COMPARATOR = new CraftRecipeEntryComparator();
    }
    
    private static class CraftRecipeEntryComparator implements Comparator<CraftingRecipeEntry>, Serializable
    {
        private static final long serialVersionUID = 9061636968374415469L;
        
        @Override
        public int compare(final CraftingRecipeEntry o1, final CraftingRecipeEntry o2) {
            return Integer.compare(o1.recipeSize, o2.recipeSize);
        }
    }
    
    public class CraftingRecipeEntry
    {
        List<List<ItemStack>> inputs;
        ItemStack output;
        int width;
        int height;
        boolean shapedRecipe;
        String recipeName;
        int recipeSize;
        
        CraftingRecipeEntry(final List<List<ItemStack>> inputs, final ItemStack output, final int width, final int height, final String recipeName) {
            this.inputs = inputs;
            this.output = output;
            this.width = width;
            this.height = height;
            this.recipeName = recipeName;
            this.recipeSize = inputs.size();
            this.shapedRecipe = true;
        }
        
        CraftingRecipeEntry(final List<List<ItemStack>> inputs, final ItemStack output, final String recipeName) {
            this.inputs = inputs;
            this.output = output;
            this.recipeName = recipeName;
            this.recipeSize = inputs.size();
            this.shapedRecipe = false;
        }
        
        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder();
            sb.append(this.shapedRecipe ? "(shaped)" : "(shapeless)");
            sb.append(this.output.toString());
            sb.append(" > ");
            int i = 0;
            for (final List<ItemStack> list : this.inputs) {
                sb.append("\nList ").append(i++).append(" ").append("[").append(list.size()).append("]: ");
                for (final ItemStack stack : list) {
                    sb.append(stack.toString()).append(" | ");
                }
            }
            return sb.toString();
        }
        
        void checkAllConflicting(final List<Map.Entry<CraftingRecipeEntry, CraftingRecipeEntry>> entryList) {
            final Range<Integer> range = (Range<Integer>)ConflictCommand.this.rangeMap.get(this.recipeSize);
            for (final int index : ContiguousSet.create((Range)range, DiscreteDomain.integers())) {
                final CraftingRecipeEntry otherEntry = ConflictCommand.this.craftingRecipeEntries.get(index);
                if (otherEntry == this) {
                    continue;
                }
                if (!this.checkConflict(otherEntry) || entryList.contains(new AbstractMap.SimpleEntry(this, otherEntry)) || entryList.contains(new AbstractMap.SimpleEntry(otherEntry, this))) {
                    continue;
                }
                entryList.add(new AbstractMap.SimpleEntry<CraftingRecipeEntry, CraftingRecipeEntry>(this, otherEntry));
            }
        }
        
        boolean checkConflict(final CraftingRecipeEntry other) {
            if (this.shapedRecipe && other.shapedRecipe) {
                return this.checkShapedShaped(other);
            }
            if (!this.shapedRecipe && !other.shapedRecipe) {
                return this.checkShapelessShapeless(other);
            }
            return this.shapedRecipe && this.checkShapedShapeless(other);
        }
        
        boolean checkForEmptySlots(final List<ItemStack> inputThis, final List<ItemStack> inputOther) {
            return (inputThis.isEmpty() && inputOther.isEmpty()) || (inputThis.size() == 1 && inputOther.size() == 1 && inputThis.get(0).func_190926_b() && inputOther.get(0).func_190926_b()) || (inputThis.isEmpty() && inputOther.size() == 1 && inputOther.get(0).func_190926_b()) || (inputOther.isEmpty() && inputThis.size() == 1 && inputThis.get(0).func_190926_b());
        }
        
        boolean checkShapedShaped(final CraftingRecipeEntry other) {
            int overlapping = 0;
            if (this.width == other.width && this.height == other.height) {
                for (int i = 0; i < this.recipeSize && overlapping == i; ++i) {
                    final List<ItemStack> inputThis = this.inputs.get(i);
                    final List<ItemStack> inputOther = other.inputs.get(i);
                    if (this.checkForEmptySlots(inputThis, inputOther)) {
                        ++overlapping;
                    }
                    else if (this.checkConflictingItemStacks(inputThis, inputOther)) {
                        ++overlapping;
                    }
                }
                return overlapping == this.recipeSize && !this.compareItemStack(this.output, other.output);
            }
            return false;
        }
        
        boolean checkConflictingItemStacks(final List<ItemStack> stackListThis, final List<ItemStack> stackListOther) {
            boolean hasOneConflict = false;
            for (final ItemStack stackListThi : stackListThis) {
                for (final ItemStack aStackListOther : stackListOther) {
                    if (this.compareItemStack(stackListThi, aStackListOther)) {
                        hasOneConflict = true;
                    }
                }
            }
            return hasOneConflict;
        }
        
        boolean checkShapelessShapeless(final CraftingRecipeEntry other) {
            int overlapping = 0;
            if (this.recipeSize == other.recipeSize) {
                for (int i = 0; i < this.recipeSize && overlapping == i; ++i) {
                    final List<ItemStack> inputThis = this.inputs.get(i);
                    final List<ItemStack> inputOther = other.inputs.get(i);
                    boolean hasOneConflict = false;
                    for (final ItemStack stack : inputThis) {
                        for (final ItemStack otherStack : inputOther) {
                            if (this.compareItemStack(stack, otherStack)) {
                                hasOneConflict = true;
                            }
                        }
                    }
                    if (hasOneConflict) {
                        ++overlapping;
                    }
                }
                return overlapping == this.recipeSize && !this.compareItemStack(this.output, other.output);
            }
            return false;
        }
        
        boolean checkShapedShapeless(final CraftingRecipeEntry other) {
            int overlapping = 0;
            if (this.recipeSize == 9 && other.recipeSize == 9) {
                for (int i = 0; i < this.recipeSize; ++i) {
                    if (overlapping != i) {
                        break;
                    }
                    final List<ItemStack> inputThis = this.inputs.get(i);
                    final List<ItemStack> inputOther = other.inputs.get(i);
                    if (!inputThis.isEmpty()) {
                        boolean hasOneConflict = false;
                        for (final ItemStack stack : inputThis) {
                            for (final ItemStack otherStack : inputOther) {
                                if (this.compareItemStack(stack, otherStack)) {
                                    hasOneConflict = true;
                                }
                            }
                        }
                        if (hasOneConflict) {
                            ++overlapping;
                        }
                    }
                }
            }
            return overlapping == this.recipeSize && !this.compareItemStack(this.output, other.output);
        }
        
        boolean compareItemStack(final ItemStack stack1, final ItemStack stack2) {
            if (stack1 == null || stack2 == null || stack1.func_190926_b() || stack2.func_190926_b()) {
                return false;
            }
            final boolean itemsAreSame = stack1.func_77973_b() == stack2.func_77973_b() && stack1.func_77960_j() == stack2.func_77960_j();
            return itemsAreSame && Objects.equals(stack1.func_77978_p(), stack2.func_77978_p());
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof CraftingRecipeEntry && this.inputs.equals(((CraftingRecipeEntry)obj).inputs) && this.output.equals(((CraftingRecipeEntry)obj).output) && this.width == ((CraftingRecipeEntry)obj).width && this.height == ((CraftingRecipeEntry)obj).height && this.shapedRecipe == ((CraftingRecipeEntry)obj).shapedRecipe && this.recipeName.equals(((CraftingRecipeEntry)obj).recipeName) && this.recipeSize == ((CraftingRecipeEntry)obj).recipeSize;
        }
        
        @Override
        public int hashCode() {
            return Arrays.deepHashCode(new Object[] { this.inputs, this.output, this.recipeName, this.recipeSize, this.shapedRecipe });
        }
    }
}
