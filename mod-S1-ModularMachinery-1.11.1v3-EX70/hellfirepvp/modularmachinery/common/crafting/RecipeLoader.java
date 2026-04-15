// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting;

import hellfirepvp.modularmachinery.common.crafting.command.RecipeRunnableCommand;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import com.google.gson.GsonBuilder;
import java.util.function.Consumer;
import hellfirepvp.modularmachinery.ModularMachinery;
import java.util.Iterator;
import java.util.Collection;
import java.io.Reader;
import net.minecraft.util.JsonUtils;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.util.LinkedList;
import com.google.common.collect.Lists;
import java.util.HashMap;
import java.io.File;
import java.util.Map;
import hellfirepvp.modularmachinery.common.crafting.adapter.RecipeAdapterAccessor;
import java.util.List;
import com.google.gson.Gson;

public class RecipeLoader
{
    private static final Gson GSON;
    public static List<RecipeAdapterAccessor> recipeAdapters;
    private static Map<String, Exception> failedAttempts;
    public static String currentlyReadingPath;
    
    public static Map<FileType, List<File>> discoverDirectory(final File directory) {
        final Map<FileType, List<File>> candidates = new HashMap<FileType, List<File>>();
        for (final FileType type : FileType.values()) {
            candidates.put(type, Lists.newLinkedList());
        }
        final LinkedList<File> directories = Lists.newLinkedList();
        directories.add(directory);
        while (!directories.isEmpty()) {
            final File dir = directories.remove(0);
            for (final File f : dir.listFiles()) {
                if (f.isDirectory()) {
                    directories.addLast(f);
                }
                else if (FileType.ADAPTER.accepts(f.getName())) {
                    candidates.get(FileType.ADAPTER).add(f);
                }
                else if (FileType.RECIPE.accepts(f.getName())) {
                    candidates.get(FileType.RECIPE).add(f);
                }
            }
        }
        return candidates;
    }
    
    public static List<MachineRecipe> loadRecipes(final List<File> recipeCandidates, final List<PreparedRecipe> preparedRecipes) {
        RecipeLoader.recipeAdapters.clear();
        final List<MachineRecipe> loadedRecipes = Lists.newArrayList();
        for (final File f : recipeCandidates) {
            RecipeLoader.currentlyReadingPath = f.getPath();
            try (final InputStreamReader isr = new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8)) {
                final MachineRecipe.MachineRecipeContainer container = (MachineRecipe.MachineRecipeContainer)JsonUtils.func_193839_a(RecipeLoader.GSON, (Reader)isr, (Class)MachineRecipe.MachineRecipeContainer.class);
                loadedRecipes.addAll(container.getRecipes());
            }
            catch (final Exception exc) {
                RecipeLoader.failedAttempts.put(f.getPath(), exc);
            }
            finally {
                RecipeLoader.currentlyReadingPath = null;
            }
        }
        for (final PreparedRecipe recipe : preparedRecipes) {
            loadedRecipes.add(convertPreparedRecipe(recipe));
        }
        return loadedRecipes;
    }
    
    public static List<MachineRecipe> loadAdapterRecipes(final List<File> adapterCandidates) {
        final List<MachineRecipe> loadedRecipes = Lists.newArrayList();
        for (final File f : adapterCandidates) {
            try (final InputStreamReader isr = new InputStreamReader(new FileInputStream(f))) {
                final RecipeAdapterAccessor accessor = (RecipeAdapterAccessor)JsonUtils.func_193839_a(RecipeLoader.GSON, (Reader)isr, (Class)RecipeAdapterAccessor.class);
                final Collection<MachineRecipe> recipes = accessor.loadRecipesForAdapter();
                if (recipes.isEmpty()) {
                    ModularMachinery.log.warn("Adapter with name " + accessor.getAdapterKey().toString() + " didn't provide have any recipes!");
                }
                else {
                    loadedRecipes.addAll(recipes);
                }
                RecipeLoader.recipeAdapters.add(accessor);
            }
            catch (final Exception exc) {
                RecipeLoader.failedAttempts.put(f.getPath(), exc);
            }
        }
        return loadedRecipes;
    }
    
    private static MachineRecipe convertPreparedRecipe(final PreparedRecipe recipe) {
        final MachineRecipe mr = new MachineRecipe(recipe.getFilePath(), recipe.getRecipeRegistryName(), recipe.getAssociatedMachineName(), recipe.getTotalProcessingTickTime(), recipe.getPriority(), recipe.voidPerTickFailure());
        recipe.getComponents().forEach(mr::addRequirement);
        return mr;
    }
    
    public static Map<String, Exception> captureFailedAttempts() {
        final Map<String, Exception> failed = RecipeLoader.failedAttempts;
        RecipeLoader.failedAttempts = new HashMap<String, Exception>();
        return failed;
    }
    
    static {
        GSON = new GsonBuilder().registerTypeHierarchyAdapter((Class)MachineRecipe.MachineRecipeContainer.class, (Object)new MachineRecipe.Deserializer()).registerTypeHierarchyAdapter((Class)ComponentRequirement.class, (Object)new MachineRecipe.ComponentDeserializer()).registerTypeHierarchyAdapter((Class)RecipeAdapterAccessor.class, (Object)new RecipeAdapterAccessor.Deserializer()).registerTypeHierarchyAdapter((Class)RecipeModifier.class, (Object)new RecipeModifier.Deserializer()).registerTypeHierarchyAdapter((Class)RecipeRunnableCommand.class, (Object)new RecipeRunnableCommand.Deserializer()).create();
        RecipeLoader.recipeAdapters = new LinkedList<RecipeAdapterAccessor>();
        RecipeLoader.failedAttempts = new HashMap<String, Exception>();
        RecipeLoader.currentlyReadingPath = null;
    }
    
    public enum FileType
    {
        ADAPTER, 
        RECIPE;
        
        public boolean accepts(final String fileName) {
            switch (this) {
                case ADAPTER: {
                    return fileName.endsWith(".adapter.json");
                }
                default: {
                    return fileName.endsWith(".json");
                }
            }
        }
    }
}
