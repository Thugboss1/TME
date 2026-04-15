// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.integration;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.List;
import java.util.Arrays;
import com.feed_the_beast.ftblib.events.client.CustomClickEvent;
import mezz.jei.Internal;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import mezz.jei.input.InputHandler;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.config.KeyBindings;
import net.minecraftforge.common.MinecraftForge;
import mezz.jei.api.gui.IGhostIngredientHandler;
import com.feed_the_beast.ftblib.lib.gui.GuiContainerWrapper;
import mezz.jei.api.gui.IGlobalGuiHandler;
import mezz.jei.api.IModRegistry;
import mezz.jei.bookmarks.BookmarkList;
import java.util.Optional;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class FTBLibJEIIntegration implements IModPlugin
{
    public static IJeiRuntime RUNTIME;
    private static Optional<BookmarkList> bookmarkList;
    
    public void onRuntimeAvailable(final IJeiRuntime r) {
        FTBLibJEIIntegration.RUNTIME = r;
    }
    
    public void register(final IModRegistry registry) {
        try {
            registry.addGlobalGuiHandlers(new IGlobalGuiHandler[] { (IGlobalGuiHandler)new JEIGlobalGuiHandler() });
        }
        catch (final RuntimeException | LinkageError runtimeException | LinkageError) {}
        try {
            registry.addGhostIngredientHandler((Class)GuiContainerWrapper.class, (IGhostIngredientHandler)new JEIGhostItemHandler());
        }
        catch (final RuntimeException | LinkageError runtimeException | LinkageError2) {}
        MinecraftForge.EVENT_BUS.register((Object)FTBLibJEIIntegration.class);
    }
    
    public static void handleIngredientKey(final int key, final Object object) {
        if (FTBLibJEIIntegration.RUNTIME != null) {
            if (KeyBindings.showRecipe.isActiveAndMatches(key)) {
                showRecipe(object);
            }
            else if (KeyBindings.showUses.isActiveAndMatches(key)) {
                showUses(object);
            }
            else if (KeyBindings.bookmark.isActiveAndMatches(key)) {
                addBookmark(object);
            }
        }
    }
    
    public static void showRecipe(final Object object) {
        FTBLibJEIIntegration.RUNTIME.getRecipesGui().show(FTBLibJEIIntegration.RUNTIME.getRecipeRegistry().createFocus(IFocus.Mode.OUTPUT, object));
    }
    
    public static void showUses(final Object object) {
        FTBLibJEIIntegration.RUNTIME.getRecipesGui().show(FTBLibJEIIntegration.RUNTIME.getRecipeRegistry().createFocus(IFocus.Mode.INPUT, object));
    }
    
    public static void addBookmark(final Object object) {
        if (FTBLibJEIIntegration.bookmarkList == null) {
            try {
                FTBLibJEIIntegration.bookmarkList = Optional.of(ReflectionHelper.findField((Class)InputHandler.class, new String[] { "bookmarkList" }).get(ReflectionHelper.findField((Class)Internal.class, new String[] { "inputHandler" }).get(null)));
            }
            catch (final Exception ex) {
                FTBLibJEIIntegration.bookmarkList = Optional.empty();
            }
        }
        if (FTBLibJEIIntegration.bookmarkList.isPresent()) {
            FTBLibJEIIntegration.bookmarkList.get().add(object);
        }
    }
    
    @SubscribeEvent
    public static void onCustomClick(final CustomClickEvent event) {
        if (event.getID().func_110624_b().equals("jeicategory") && FTBLibJEIIntegration.RUNTIME != null) {
            FTBLibJEIIntegration.RUNTIME.getRecipesGui().showCategories((List)Arrays.asList(event.getID().func_110623_a().split(";")));
        }
    }
}
