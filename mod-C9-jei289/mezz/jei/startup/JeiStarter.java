// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import com.google.common.base.Stopwatch;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.plugins.vanilla.VanillaPlugin;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import java.util.Iterator;
import mezz.jei.util.Log;
import net.minecraftforge.fml.common.ProgressManager;
import mezz.jei.api.gui.IGhostIngredientHandler;
import mezz.jei.api.gui.IGuiScreenHandler;
import java.util.Map;
import mezz.jei.api.gui.IGlobalGuiHandler;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import mezz.jei.gui.ingredients.IIngredientListElement;
import net.minecraft.util.NonNullList;
import mezz.jei.recipes.RecipeRegistry;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.config.Config;
import mezz.jei.input.InputHandler;
import mezz.jei.gui.GuiEventHandler;
import mezz.jei.gui.overlay.bookmarks.ILeftAreaContent;
import mezz.jei.gui.overlay.bookmarks.LeftAreaDispatcher;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IBookmarkOverlay;
import mezz.jei.runtime.JeiRuntime;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.gui.recipes.RecipesGui;
import mezz.jei.gui.overlay.bookmarks.BookmarkOverlay;
import mezz.jei.gui.overlay.IngredientListOverlay;
import mezz.jei.gui.GuiScreenHelper;
import mezz.jei.bookmarks.BookmarkList;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.ingredients.IngredientListElementFactory;
import mezz.jei.runtime.JeiHelpers;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.gui.GuiHelper;
import mezz.jei.ingredients.IngredientBlacklistInternal;
import mezz.jei.Internal;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.runtime.SubtypeRegistry;
import mezz.jei.gui.textures.Textures;
import mezz.jei.api.IModPlugin;
import java.util.List;

public class JeiStarter
{
    private boolean started;
    
    public void start(final List<IModPlugin> plugins, final Textures textures) {
        final LoggedTimer totalTime = new LoggedTimer();
        totalTime.start("Starting JEI");
        final SubtypeRegistry subtypeRegistry = new SubtypeRegistry();
        registerItemSubtypes(plugins, subtypeRegistry);
        final StackHelper stackHelper = new StackHelper(subtypeRegistry);
        stackHelper.enableUidCache();
        Internal.setStackHelper(stackHelper);
        final IngredientBlacklistInternal blacklist = new IngredientBlacklistInternal();
        final ModIngredientRegistration modIngredientRegistry = registerIngredients(plugins);
        final IngredientRegistry ingredientRegistry = modIngredientRegistry.createIngredientRegistry(ForgeModIdHelper.getInstance(), blacklist);
        Internal.setIngredientRegistry(ingredientRegistry);
        final GuiHelper guiHelper = new GuiHelper(ingredientRegistry, textures);
        final JeiHelpers jeiHelpers = new JeiHelpers(guiHelper, ingredientRegistry, blacklist, stackHelper);
        Internal.setHelpers(jeiHelpers);
        final ModRegistry modRegistry = new ModRegistry(jeiHelpers, ingredientRegistry);
        final LoggedTimer timer = new LoggedTimer();
        timer.start("Registering recipe categories");
        registerCategories(plugins, modRegistry);
        timer.stop();
        timer.start("Registering mod plugins");
        registerPlugins(plugins, modRegistry);
        timer.stop();
        timer.start("Building recipe registry");
        final RecipeRegistry recipeRegistry = modRegistry.createRecipeRegistry(ingredientRegistry);
        timer.stop();
        timer.start("Building ingredient list");
        final NonNullList<IIngredientListElement> ingredientList = IngredientListElementFactory.createBaseList(ingredientRegistry, ForgeModIdHelper.getInstance());
        timer.stop();
        timer.start("Building ingredient filter");
        final IngredientFilter ingredientFilter = new IngredientFilter(blacklist);
        ingredientFilter.addIngredients(ingredientList);
        Internal.setIngredientFilter(ingredientFilter);
        timer.stop();
        timer.start("Building bookmarks");
        final BookmarkList bookmarkList = new BookmarkList(ingredientRegistry);
        bookmarkList.loadBookmarks();
        timer.stop();
        timer.start("Building runtime");
        final List<IAdvancedGuiHandler<?>> advancedGuiHandlers = modRegistry.getAdvancedGuiHandlers();
        final List<IGlobalGuiHandler> globalGuiHandlers = modRegistry.getGlobalGuiHandlers();
        final Map<Class, IGuiScreenHandler> guiScreenHandlers = modRegistry.getGuiScreenHandlers();
        final Map<Class, IGhostIngredientHandler> ghostIngredientHandlers = modRegistry.getGhostIngredientHandlers();
        final GuiScreenHelper guiScreenHelper = new GuiScreenHelper(ingredientRegistry, globalGuiHandlers, advancedGuiHandlers, ghostIngredientHandlers, guiScreenHandlers);
        final IngredientListOverlay ingredientListOverlay = new IngredientListOverlay(ingredientFilter, ingredientRegistry, guiScreenHelper);
        final BookmarkOverlay bookmarkOverlay = new BookmarkOverlay(bookmarkList, jeiHelpers.getGuiHelper(), guiScreenHelper);
        final RecipesGui recipesGui = new RecipesGui(recipeRegistry, ingredientRegistry);
        final JeiRuntime jeiRuntime = new JeiRuntime(recipeRegistry, ingredientListOverlay, bookmarkOverlay, recipesGui, ingredientFilter);
        Internal.setRuntime(jeiRuntime);
        timer.stop();
        stackHelper.disableUidCache();
        sendRuntime(plugins, jeiRuntime);
        final LeftAreaDispatcher leftAreaDispatcher = new LeftAreaDispatcher(guiScreenHelper);
        leftAreaDispatcher.addContent(bookmarkOverlay);
        final GuiEventHandler guiEventHandler = new GuiEventHandler(guiScreenHelper, leftAreaDispatcher, ingredientListOverlay, recipeRegistry);
        Internal.setGuiEventHandler(guiEventHandler);
        final InputHandler inputHandler = new InputHandler(jeiRuntime, ingredientRegistry, ingredientListOverlay, guiScreenHelper, leftAreaDispatcher, bookmarkList);
        Internal.setInputHandler(inputHandler);
        Config.checkForModNameFormatOverride();
        this.started = true;
        totalTime.stop();
    }
    
    public boolean hasStarted() {
        return this.started;
    }
    
    private static void registerItemSubtypes(final List<IModPlugin> plugins, final SubtypeRegistry subtypeRegistry) {
        final ProgressManager.ProgressBar progressBar = ProgressManager.push("Registering item subtypes", plugins.size());
        final Iterator<IModPlugin> iterator = plugins.iterator();
        while (iterator.hasNext()) {
            final IModPlugin plugin = iterator.next();
            try {
                progressBar.step(plugin.getClass().getName());
                plugin.registerItemSubtypes(subtypeRegistry);
            }
            catch (final RuntimeException | LinkageError e) {
                Log.get().error("Failed to register item subtypes for mod plugin: {}", (Object)plugin.getClass(), (Object)e);
                iterator.remove();
            }
        }
        ProgressManager.pop(progressBar);
    }
    
    private static ModIngredientRegistration registerIngredients(final List<IModPlugin> plugins) {
        final ProgressManager.ProgressBar progressBar = ProgressManager.push("Registering ingredients", plugins.size());
        final ModIngredientRegistration modIngredientRegistry = new ModIngredientRegistration();
        final Iterator<IModPlugin> iterator = plugins.iterator();
        while (iterator.hasNext()) {
            final IModPlugin plugin = iterator.next();
            try {
                progressBar.step(plugin.getClass().getName());
                plugin.registerIngredients(modIngredientRegistry);
            }
            catch (final RuntimeException | LinkageError e) {
                if (plugin instanceof VanillaPlugin) {
                    throw e;
                }
                Log.get().error("Failed to register Ingredients for mod plugin: {}", (Object)plugin.getClass(), (Object)e);
                iterator.remove();
            }
        }
        ProgressManager.pop(progressBar);
        return modIngredientRegistry;
    }
    
    private static void registerCategories(final List<IModPlugin> plugins, final ModRegistry modRegistry) {
        final ProgressManager.ProgressBar progressBar = ProgressManager.push("Registering categories", plugins.size());
        final Iterator<IModPlugin> iterator = plugins.iterator();
        while (iterator.hasNext()) {
            final IModPlugin plugin = iterator.next();
            try {
                progressBar.step(plugin.getClass().getName());
                final long start_time = System.currentTimeMillis();
                Log.get().debug("Registering categories: {} ...", (Object)plugin.getClass().getName());
                plugin.registerCategories(modRegistry);
                final long timeElapsedMs = System.currentTimeMillis() - start_time;
                Log.get().debug("Registered  categories: {} in {} ms", (Object)plugin.getClass().getName(), (Object)timeElapsedMs);
            }
            catch (final AbstractMethodError abstractMethodError) {}
            catch (final RuntimeException | LinkageError e) {
                Log.get().error("Failed to register mod categories: {}", (Object)plugin.getClass(), (Object)e);
                iterator.remove();
            }
        }
        ProgressManager.pop(progressBar);
    }
    
    private static void registerPlugins(final List<IModPlugin> plugins, final ModRegistry modRegistry) {
        final ProgressManager.ProgressBar progressBar = ProgressManager.push("Registering plugins", plugins.size());
        final Iterator<IModPlugin> iterator = plugins.iterator();
        while (iterator.hasNext()) {
            final IModPlugin plugin = iterator.next();
            try {
                progressBar.step(plugin.getClass().getName());
                final long start_time = System.currentTimeMillis();
                Log.get().debug("Registering plugin: {} ...", (Object)plugin.getClass().getName());
                plugin.register(modRegistry);
                final long timeElapsedMs = System.currentTimeMillis() - start_time;
                Log.get().debug("Registered  plugin: {} in {} ms", (Object)plugin.getClass().getName(), (Object)timeElapsedMs);
            }
            catch (final RuntimeException | LinkageError e) {
                Log.get().error("Failed to register mod plugin: {}", (Object)plugin.getClass(), (Object)e);
                iterator.remove();
            }
        }
        ProgressManager.pop(progressBar);
    }
    
    private static void sendRuntime(final List<IModPlugin> plugins, final IJeiRuntime jeiRuntime) {
        final ProgressManager.ProgressBar progressBar = ProgressManager.push("Sending Runtime", plugins.size());
        final Iterator<IModPlugin> iterator = plugins.iterator();
        while (iterator.hasNext()) {
            final IModPlugin plugin = iterator.next();
            try {
                progressBar.step(plugin.getClass().getName());
                final long start_time = System.currentTimeMillis();
                Log.get().debug("Sending runtime to plugin: {} ...", (Object)plugin.getClass().getName());
                plugin.onRuntimeAvailable(jeiRuntime);
                final long timeElapsedMs = System.currentTimeMillis() - start_time;
                if (timeElapsedMs <= 100L) {
                    continue;
                }
                Log.get().warn("Sending runtime to plugin: {} took {} ms", (Object)plugin.getClass().getName(), (Object)timeElapsedMs);
            }
            catch (final RuntimeException | LinkageError e) {
                Log.get().error("Sending runtime to plugin failed: {}", (Object)plugin.getClass(), (Object)e);
                iterator.remove();
            }
        }
        ProgressManager.pop(progressBar);
    }
    
    private static class LoggedTimer
    {
        private final Stopwatch stopWatch;
        private String message;
        
        private LoggedTimer() {
            this.stopWatch = Stopwatch.createUnstarted();
            this.message = "";
        }
        
        public void start(final String message) {
            this.message = message;
            Log.get().info("{}...", (Object)message);
            this.stopWatch.reset();
            this.stopWatch.start();
        }
        
        public void stop() {
            this.stopWatch.stop();
            Log.get().info("{} took {}", (Object)this.message, (Object)this.stopWatch);
        }
    }
}
