// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting;

import hellfirepvp.modularmachinery.common.crafting.adapter.RecipeAdapterAccessor;
import net.minecraft.util.Tuple;
import java.util.Iterator;
import hellfirepvp.modularmachinery.ModularMachinery;
import java.io.File;
import hellfirepvp.modularmachinery.common.CommonProxy;
import hellfirepvp.modularmachinery.common.data.DataLoadProfiler;
import net.minecraftforge.fml.common.ProgressManager;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeSet;
import java.util.TreeMap;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class RecipeRegistry
{
    private static RecipeRegistry INSTANCE;
    private static Map<ResourceLocation, TreeMap<Integer, TreeSet<MachineRecipe>>> REGISTRY_RECIPE_BY_MACHINE;
    private static Map<ResourceLocation, MachineRecipe> RECIPE_REGISTRY;
    private List<PreparedRecipe> earlyRecipes;
    
    private RecipeRegistry() {
        this.earlyRecipes = new LinkedList<PreparedRecipe>();
    }
    
    public static RecipeRegistry getRegistry() {
        return RecipeRegistry.INSTANCE;
    }
    
    @Nonnull
    public Iterable<MachineRecipe> getRecipesFor(final DynamicMachine machine) {
        final TreeMap<Integer, TreeSet<MachineRecipe>> recipes = RecipeRegistry.REGISTRY_RECIPE_BY_MACHINE.get(machine.getRegistryName());
        if (recipes == null) {
            return Lists.newArrayList();
        }
        return Iterables.concat((Iterable)recipes.values());
    }
    
    @Nullable
    public MachineRecipe getRecipe(final ResourceLocation key) {
        return RecipeRegistry.RECIPE_REGISTRY.get(key);
    }
    
    public void loadRecipeRegistry(@Nullable final EntityPlayer player, final boolean doRegister) {
        final Map<ResourceLocation, MachineRecipe> sharedLoadRegistry = new HashMap<ResourceLocation, MachineRecipe>();
        Map<DynamicMachine, List<MachineRecipe>> recipes = this.loadRecipes(player, sharedLoadRegistry);
        if (doRegister) {
            this.registerRecipes(recipes);
        }
        recipes = this.loadAdapters(player, sharedLoadRegistry);
        if (doRegister) {
            this.registerRecipes(recipes);
        }
    }
    
    private Map<DynamicMachine, List<MachineRecipe>> loadRecipes(@Nullable final EntityPlayer player, final Map<ResourceLocation, MachineRecipe> sharedLoadRegistry) {
        final ProgressManager.ProgressBar barRecipes = ProgressManager.push("RecipeRegistry - Recipes", 3);
        barRecipes.step("Discovering Files");
        final DataLoadProfiler profiler = new DataLoadProfiler();
        final Map<RecipeLoader.FileType, List<File>> potentialRecipes = RecipeLoader.discoverDirectory(CommonProxy.dataHolder.getRecipeDirectory());
        barRecipes.step("Loading Recipes");
        final List<MachineRecipe> recipes = RecipeLoader.loadRecipes(potentialRecipes.getOrDefault(RecipeLoader.FileType.RECIPE, Lists.newArrayList()), this.earlyRecipes);
        final DataLoadProfiler.StatusLine sl = profiler.createLine("Load-Phase: ");
        final DataLoadProfiler.Status success = sl.appendStatus("%s recipes loaded");
        final DataLoadProfiler.Status failed = sl.appendStatus("%s recipes failed");
        success.setCounter(recipes.size());
        final Map<String, Exception> failures = RecipeLoader.captureFailedAttempts();
        failed.setCounter(failures.size());
        if (failures.size() > 0) {
            ModularMachinery.log.warn("Encountered " + failures.size() + " problems while loading recipes!");
            for (final String fileName : failures.keySet()) {
                ModularMachinery.log.warn("Couldn't load recipe from file " + fileName);
                failures.get(fileName).printStackTrace();
            }
        }
        barRecipes.step("Validation");
        final Map<DynamicMachine, List<MachineRecipe>> validRecipes = this.loadAndValidateRecipes(recipes, profiler, sharedLoadRegistry);
        profiler.printLines(player);
        ProgressManager.pop(barRecipes);
        return validRecipes;
    }
    
    private Map<DynamicMachine, List<MachineRecipe>> loadAdapters(@Nullable final EntityPlayer player, final Map<ResourceLocation, MachineRecipe> sharedLoadRegistry) {
        final ProgressManager.ProgressBar barRecipes = ProgressManager.push("RecipeRegistry - Adapters", 3);
        barRecipes.step("Discovering Adapter-Files");
        final DataLoadProfiler profiler = new DataLoadProfiler();
        final Map<RecipeLoader.FileType, List<File>> potentialRecipes = RecipeLoader.discoverDirectory(CommonProxy.dataHolder.getRecipeDirectory());
        barRecipes.step("Loading Adapters");
        final List<MachineRecipe> recipes = RecipeLoader.loadAdapterRecipes(potentialRecipes.getOrDefault(RecipeLoader.FileType.ADAPTER, Lists.newArrayList()));
        final DataLoadProfiler.StatusLine sl = profiler.createLine("Load-Phase: ");
        final DataLoadProfiler.Status success = sl.appendStatus("%s adapter-recipes loaded");
        final DataLoadProfiler.Status failed = sl.appendStatus("%s adapter-recipes failed");
        success.setCounter(recipes.size());
        final Map<String, Exception> failures = RecipeLoader.captureFailedAttempts();
        failed.setCounter(failures.size());
        if (failures.size() > 0) {
            ModularMachinery.log.warn("Encountered " + failures.size() + " problems while loading adapters!");
            for (final String fileName : failures.keySet()) {
                ModularMachinery.log.warn("Couldn't load recipe from file " + fileName);
                failures.get(fileName).printStackTrace();
            }
        }
        barRecipes.step("Validation");
        final Map<DynamicMachine, List<MachineRecipe>> validRecipes = this.loadAndValidateRecipes(recipes, profiler, sharedLoadRegistry);
        profiler.printLines(player);
        ProgressManager.pop(barRecipes);
        return validRecipes;
    }
    
    private Map<DynamicMachine, List<MachineRecipe>> loadAndValidateRecipes(final List<MachineRecipe> recipes, final DataLoadProfiler profiler, final Map<ResourceLocation, MachineRecipe> sharedLoadRegistry) {
        final DataLoadProfiler.StatusLine unknown = profiler.createLine("");
        final DataLoadProfiler.Status unknownCounter = unknown.appendStatus("Unknown Machinery: %s");
        final Map<DynamicMachine, Tuple<DataLoadProfiler.Status, DataLoadProfiler.Status>> statusMap = new HashMap<DynamicMachine, Tuple<DataLoadProfiler.Status, DataLoadProfiler.Status>>();
        final Map<DynamicMachine, List<MachineRecipe>> out = new HashMap<DynamicMachine, List<MachineRecipe>>();
        for (final MachineRecipe mr : recipes) {
            final DynamicMachine m = mr.getOwningMachine();
            if (m == null) {
                unknownCounter.incrementCounter();
                ModularMachinery.log.warn("MachineRecipe loaded for unknown machine: " + mr.getOwningMachineIdentifier() + " - responsible file: " + mr.getRecipeFilePath());
            }
            else {
                Tuple<DataLoadProfiler.Status, DataLoadProfiler.Status> status = statusMap.get(m);
                if (status == null) {
                    final DataLoadProfiler.StatusLine line = profiler.createLine(m.getRegistryName() + " (Recipes): ");
                    status = (Tuple<DataLoadProfiler.Status, DataLoadProfiler.Status>)new Tuple((Object)line.appendStatus("%s loaded"), (Object)line.appendStatus("%s failed"));
                    statusMap.put(m, status);
                }
                final DataLoadProfiler.Status loaded = (DataLoadProfiler.Status)status.func_76341_a();
                final DataLoadProfiler.Status fail = (DataLoadProfiler.Status)status.func_76340_b();
                if (sharedLoadRegistry.containsKey(mr.getRegistryName())) {
                    final MachineRecipe other = sharedLoadRegistry.get(mr.getRegistryName());
                    if (other != null) {
                        ModularMachinery.log.warn("MachineRecipe with registryName " + mr.getRegistryName() + " already exists!");
                        ModularMachinery.log.warn("Offending files: '" + mr.getRecipeFilePath() + "' and '" + other.getRecipeFilePath() + "' !");
                        fail.incrementCounter();
                        continue;
                    }
                }
                loaded.incrementCounter();
                sharedLoadRegistry.put(mr.getRegistryName(), mr);
                final List<MachineRecipe> recipeList = out.computeIfAbsent(mr.getOwningMachine(), r -> Lists.newArrayList());
                recipeList.add(mr);
            }
        }
        return out;
    }
    
    public void registerRecipes(final Map<DynamicMachine, List<MachineRecipe>> map) {
        for (final DynamicMachine machine : map.keySet()) {
            final List<MachineRecipe> recipes = map.get(machine);
            for (final MachineRecipe recipe : recipes) {
                RecipeRegistry.RECIPE_REGISTRY.put(recipe.getRegistryName(), recipe);
                final Map<Integer, TreeSet<MachineRecipe>> recipeList = RecipeRegistry.REGISTRY_RECIPE_BY_MACHINE.computeIfAbsent(machine.getRegistryName(), k -> new TreeMap());
                final TreeSet<MachineRecipe> recipeSet = recipeList.computeIfAbsent(Integer.valueOf(recipe.getConfiguredPriority()), inte -> new TreeSet());
                recipeSet.add(recipe);
            }
        }
    }
    
    public void registerRecipeEarly(final PreparedRecipe recipe) {
        this.earlyRecipes.add(recipe);
    }
    
    public void reloadAdapters() {
        for (final RecipeAdapterAccessor accessor : RecipeLoader.recipeAdapters) {
            final Map<Integer, TreeSet<MachineRecipe>> machineRecipeList = RecipeRegistry.REGISTRY_RECIPE_BY_MACHINE.get(accessor.getOwningMachine());
            for (final MachineRecipe cached : accessor.getCachedRecipes()) {
                RecipeRegistry.RECIPE_REGISTRY.remove(cached.getRegistryName());
                if (machineRecipeList != null) {
                    final TreeSet<MachineRecipe> recipeTreeSet = machineRecipeList.get(cached.getConfiguredPriority());
                    if (recipeTreeSet == null) {
                        continue;
                    }
                    recipeTreeSet.remove(cached);
                }
            }
        }
        for (final RecipeAdapterAccessor accessor : RecipeLoader.recipeAdapters) {
            for (final MachineRecipe recipe : accessor.loadRecipesForAdapter()) {
                RecipeRegistry.RECIPE_REGISTRY.put(recipe.getRegistryName(), recipe);
                final Map<Integer, TreeSet<MachineRecipe>> recipeList = RecipeRegistry.REGISTRY_RECIPE_BY_MACHINE.computeIfAbsent(accessor.getOwningMachine(), k -> new TreeMap());
                final TreeSet<MachineRecipe> recipeSet = recipeList.computeIfAbsent(Integer.valueOf(recipe.getConfiguredPriority()), inte -> new TreeSet());
                recipeSet.add(recipe);
            }
        }
    }
    
    public void clearLingeringRecipes() {
        this.earlyRecipes.clear();
    }
    
    static {
        RecipeRegistry.INSTANCE = new RecipeRegistry();
        RecipeRegistry.REGISTRY_RECIPE_BY_MACHINE = new HashMap<ResourceLocation, TreeMap<Integer, TreeSet<MachineRecipe>>>();
        RecipeRegistry.RECIPE_REGISTRY = new HashMap<ResourceLocation, MachineRecipe>();
    }
}
