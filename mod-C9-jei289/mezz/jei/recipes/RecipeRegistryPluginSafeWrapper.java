// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.recipes;

import mezz.jei.util.Log;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IRecipeCategory;
import java.util.Collections;
import java.util.List;
import mezz.jei.api.recipe.IFocus;
import com.google.common.base.Stopwatch;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;

public class RecipeRegistryPluginSafeWrapper implements IRecipeRegistryPlugin
{
    private final IRecipeRegistryPlugin plugin;
    private final Stopwatch stopWatch;
    
    public RecipeRegistryPluginSafeWrapper(final IRecipeRegistryPlugin plugin) {
        this.stopWatch = Stopwatch.createUnstarted();
        this.plugin = plugin;
    }
    
    @Override
    public <V> List<String> getRecipeCategoryUids(final IFocus<V> focus) {
        return this.callPluginMethod(() -> this.plugin.getRecipeCategoryUids((IFocus<Object>)focus), Collections.emptyList());
    }
    
    @Override
    public <T extends IRecipeWrapper, V> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory, final IFocus<V> focus) {
        return this.callPluginMethod(() -> this.plugin.getRecipeWrappers((IRecipeCategory<IRecipeWrapper>)recipeCategory, (IFocus<Object>)focus), Collections.emptyList());
    }
    
    @Override
    public <T extends IRecipeWrapper> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory) {
        return this.callPluginMethod(() -> this.plugin.getRecipeWrappers((IRecipeCategory<IRecipeWrapper>)recipeCategory), Collections.emptyList());
    }
    
    private <T> T callPluginMethod(final Supplier<T> supplier, final T defaultValue) {
        try {
            this.stopWatch.reset();
            this.stopWatch.start();
            final T result = supplier.get();
            this.stopWatch.stop();
            if (this.stopWatch.elapsed(TimeUnit.MILLISECONDS) > 10L) {
                Log.get().warn("Recipe registry plugin is slow, took {}. {}", (Object)this.stopWatch, (Object)this.plugin.getClass());
            }
            return result;
        }
        catch (final RuntimeException | LinkageError e) {
            Log.get().error("Recipe registry plugin crashed: {}", (Object)this.plugin.getClass(), (Object)e);
            return defaultValue;
        }
    }
}
