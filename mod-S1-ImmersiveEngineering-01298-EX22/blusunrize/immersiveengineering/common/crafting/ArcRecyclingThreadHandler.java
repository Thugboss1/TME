// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraft.util.NonNullList;
import java.util.Map;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.api.IEApi;
import net.minecraft.item.crafting.Ingredient;
import java.util.IdentityHashMap;
import java.util.HashMap;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.common.util.IELogger;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import java.util.Collection;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import net.minecraft.item.ItemStack;
import com.google.common.collect.ArrayListMultimap;
import java.util.ArrayList;

public class ArcRecyclingThreadHandler extends Thread
{
    static boolean hasProfiled;
    private ArrayList<RecyclingCalculation> validated;
    private ArrayListMultimap<ItemStack, RecyclingCalculation> nonValidated;
    private List<IRecipe> recipeList;
    
    public ArcRecyclingThreadHandler() {
        this.recipeList = new ArrayList<IRecipe>(ForgeRegistries.RECIPES.getValuesCollection());
    }
    
    @Override
    public void run() {
        final Iterator<ArcFurnaceRecipe> prevRecipeIt = ArcFurnaceRecipe.recipeList.iterator();
        int r = 0;
        if (ArcRecyclingThreadHandler.hasProfiled) {
            while (prevRecipeIt.hasNext()) {
                final ArcFurnaceRecipe recipe = prevRecipeIt.next();
                if ("Recycling".equals(recipe.specialRecipeType)) {
                    prevRecipeIt.remove();
                    ++r;
                }
            }
        }
        IELogger.info((Object)("Arc Recycling: Removed " + r + " old recipes"));
        final int threadAmount = Math.max(Runtime.getRuntime().availableProcessors() - 1, 1);
        final RegistryIterationThread[] threads = new RegistryIterationThread[threadAmount];
        final long timestamp = System.currentTimeMillis();
        final boolean divisable = this.recipeList.size() % threadAmount == 0;
        final int limit = divisable ? (this.recipeList.size() / threadAmount) : (this.recipeList.size() / (threadAmount - 1));
        final int leftOver = divisable ? limit : (this.recipeList.size() - (threadAmount - 1) * limit);
        for (int i = 0; i < threadAmount; ++i) {
            threads[i] = new RegistryIterationThread(this.recipeList, limit * i, (i == threadAmount - 1) ? leftOver : limit);
        }
        this.validated = new ArrayList<RecyclingCalculation>();
        this.nonValidated = (ArrayListMultimap<ItemStack, RecyclingCalculation>)ArrayListMultimap.create();
        int invalidCount = 0;
        for (int j = 0; j < threads.length; ++j) {
            final RegistryIterationThread thread = threads[j];
            try {
                thread.join();
                for (final RecyclingCalculation calc : thread.calculatedOutputs) {
                    if (calc.isValid()) {
                        this.validated.add(calc);
                    }
                    else {
                        for (final ItemStack s : calc.queriedSubcomponents.keySet()) {
                            this.nonValidated.put((Object)s, (Object)calc);
                        }
                        ++invalidCount;
                    }
                }
            }
            catch (final InterruptedException e) {
                e.printStackTrace();
            }
        }
        int timeout = 0;
        while (!this.nonValidated.isEmpty() && timeout++ < invalidCount * 10) {
            final ArrayList<RecyclingCalculation> newlyValid = new ArrayList<RecyclingCalculation>();
            for (final RecyclingCalculation valid : this.validated) {
                for (final ItemStack key : this.nonValidated.keySet()) {
                    if (OreDictionary.itemMatches(key, valid.stack, false)) {
                        for (final RecyclingCalculation nonValid : this.nonValidated.get((Object)key)) {
                            if (nonValid.validateSubcomponent(valid)) {
                                newlyValid.add(nonValid);
                            }
                        }
                    }
                }
            }
            if (newlyValid.isEmpty()) {
                break;
            }
            this.nonValidated.values().removeAll(newlyValid);
            this.validated.addAll(newlyValid);
        }
        IELogger.info((Object)("Finished recipe profiler for Arc Recycling, took " + (System.currentTimeMillis() - timestamp) + " milliseconds"));
    }
    
    public void finishUp() {
        final HashSet<String> finishedRecycles = new HashSet<String>();
        for (final RecyclingCalculation valid : this.validated) {
            if (finishedRecycles.add(valid.stack.toString()) && !valid.outputs.isEmpty()) {
                ArcFurnaceRecipe.recipeList.add(new ArcRecyclingRecipe(valid.outputs, valid.stack, 100, 512));
            }
        }
        for (final RecyclingCalculation invalid : Sets.newHashSet((Iterable)this.nonValidated.values())) {
            if (finishedRecycles.add(invalid.stack.toString()) && !invalid.outputs.isEmpty()) {
                IELogger.info((Object)("Couldn't fully analyze " + invalid.stack + ", missing knowledge for " + invalid.queriedSubcomponents));
                ArcFurnaceRecipe.recipeList.add(new ArcRecyclingRecipe(invalid.outputs, invalid.stack, 100, 512));
            }
        }
        ArcRecyclingThreadHandler.hasProfiled = true;
    }
    
    public static boolean isValidForRecycling(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        final Item item = stack.func_77973_b();
        if (item instanceof ItemTool || item instanceof ItemSword || item instanceof ItemHoe || item instanceof ItemArmor) {
            return true;
        }
        for (final Object recycle : ArcFurnaceRecipe.recyclingAllowed) {
            if (ApiUtils.stackMatchesObject(stack, recycle)) {
                return true;
            }
        }
        return false;
    }
    
    public static RecyclingCalculation getRecycleCalculation(final ItemStack stack, final IRecipe recipe) {
        final NonNullList<Ingredient> inputs = (NonNullList<Ingredient>)recipe.func_192400_c();
        if (!inputs.isEmpty()) {
            final int inputSize = stack.func_190916_E();
            final Map<ItemStack, Integer> missingSub = new HashMap<ItemStack, Integer>();
            final Map<ItemStack, Double> outputs = new IdentityHashMap<ItemStack, Double>();
            for (final Ingredient in : inputs) {
                if (in != null && in != Ingredient.field_193370_a) {
                    final ItemStack inputStack = IEApi.getPreferredStackbyMod(in.func_193365_a());
                    if (inputStack.func_190926_b()) {
                        IELogger.warn((Object)("Recipe has invalid inputs and will be ignored: " + recipe + " (" + recipe.getRegistryName() + ")"));
                        return null;
                    }
                    final Object[] brokenDown = ApiUtils.breakStackIntoPreciseIngots(inputStack);
                    if (brokenDown == null) {
                        if (!isValidForRecycling(inputStack)) {
                            continue;
                        }
                        boolean b = false;
                        for (final ItemStack storedMiss : missingSub.keySet()) {
                            if (OreDictionary.itemMatches(inputStack, storedMiss, false)) {
                                missingSub.put(storedMiss, missingSub.get(storedMiss) + inputStack.func_190916_E());
                                b = true;
                            }
                        }
                        if (b) {
                            continue;
                        }
                        missingSub.put(Utils.copyStackWithAmount(inputStack, 1), inputStack.func_190916_E());
                    }
                    else {
                        if (!(brokenDown[0] instanceof ItemStack) || ((ItemStack)brokenDown[0]).func_190926_b() || brokenDown[1] == null || (double)brokenDown[1] <= 0.0) {
                            continue;
                        }
                        boolean invalidOutput = false;
                        for (final Object invalid : ArcFurnaceRecipe.invalidRecyclingOutput) {
                            if (ApiUtils.stackMatchesObject((ItemStack)brokenDown[0], invalid)) {
                                invalidOutput = true;
                            }
                        }
                        if (invalidOutput) {
                            continue;
                        }
                        boolean b2 = false;
                        for (final ItemStack storedOut : outputs.keySet()) {
                            if (OreDictionary.itemMatches((ItemStack)brokenDown[0], storedOut, false)) {
                                outputs.put(storedOut, outputs.get(storedOut) + (double)brokenDown[1]);
                                b2 = true;
                            }
                        }
                        if (b2) {
                            continue;
                        }
                        outputs.put(Utils.copyStackWithAmount((ItemStack)brokenDown[0], 1), (Double)brokenDown[1]);
                    }
                }
            }
            final Map<ItemStack, Double> outputScaled = new IdentityHashMap<ItemStack, Double>(outputs.size());
            for (final Map.Entry<ItemStack, Double> e : outputs.entrySet()) {
                outputScaled.put(e.getKey(), e.getValue() / inputSize);
            }
            if (!outputs.isEmpty() || !missingSub.isEmpty()) {
                final ItemStack in2 = Utils.copyStackWithAmount(stack, 1);
                if (in2.func_77973_b().func_77645_m()) {
                    in2.func_77964_b(32767);
                }
                final RecyclingCalculation calc = new RecyclingCalculation(recipe, in2, outputScaled);
                if (!missingSub.isEmpty()) {
                    for (final ItemStack s : missingSub.keySet()) {
                        calc.queriedSubcomponents.put(s, missingSub.get(s) / (double)inputSize);
                    }
                }
                return calc;
            }
        }
        return null;
    }
    
    static {
        ArcRecyclingThreadHandler.hasProfiled = false;
    }
    
    public static class RegistryIterationThread extends Thread
    {
        final List<IRecipe> recipeList;
        final int baseOffset;
        final int passes;
        ArrayList<RecyclingCalculation> calculatedOutputs;
        
        public RegistryIterationThread(final List<IRecipe> recipeList, final int baseOffset, final int passes) {
            this.calculatedOutputs = new ArrayList<RecyclingCalculation>();
            this.setName("Immersive Engineering Registry Iteration Thread");
            this.setDaemon(true);
            this.start();
            this.recipeList = recipeList;
            this.baseOffset = baseOffset;
            this.passes = passes;
        }
        
        @Override
        public void run() {
            for (int pass = 0; pass < this.passes; ++pass) {
                final IRecipe recipe = this.recipeList.get(this.baseOffset + pass);
                if (!recipe.func_77571_b().func_190926_b() && ArcRecyclingThreadHandler.isValidForRecycling(recipe.func_77571_b())) {
                    final RecyclingCalculation calc = ArcRecyclingThreadHandler.getRecycleCalculation(recipe.func_77571_b(), recipe);
                    if (calc != null) {
                        this.calculatedOutputs.add(calc);
                    }
                }
            }
        }
    }
    
    public static class RecyclingCalculation
    {
        IRecipe recipe;
        ItemStack stack;
        Map<ItemStack, Double> outputs;
        Map<ItemStack, Double> queriedSubcomponents;
        
        public RecyclingCalculation(final IRecipe recipe, final ItemStack stack, final Map<ItemStack, Double> outputs) {
            this.queriedSubcomponents = new HashMap<ItemStack, Double>();
            this.recipe = recipe;
            this.stack = stack;
            this.outputs = outputs;
        }
        
        public boolean isValid() {
            return !this.outputs.isEmpty() && this.queriedSubcomponents.isEmpty();
        }
        
        public boolean validateSubcomponent(final RecyclingCalculation calc) {
            if (this.isValid()) {
                return true;
            }
            if (!calc.isValid()) {
                return false;
            }
            final Iterator<ItemStack> it = this.queriedSubcomponents.keySet().iterator();
            while (it.hasNext()) {
                final ItemStack next = it.next();
                if (OreDictionary.itemMatches(next, calc.stack, false)) {
                    final double queriedAmount = this.queriedSubcomponents.get(next);
                    for (final Map.Entry<ItemStack, Double> e : calc.outputs.entrySet()) {
                        final double scaledVal = e.getValue() * queriedAmount;
                        boolean b = true;
                        for (final ItemStack key : this.outputs.keySet()) {
                            if (OreDictionary.itemMatches(key, (ItemStack)e.getKey(), false)) {
                                this.outputs.put(key, this.outputs.get(key) + scaledVal);
                                b = false;
                                break;
                            }
                        }
                        if (b) {
                            this.outputs.put(e.getKey(), scaledVal);
                        }
                    }
                    it.remove();
                }
            }
            return this.isValid();
        }
    }
}
