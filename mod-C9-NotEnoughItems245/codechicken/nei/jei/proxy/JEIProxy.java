// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.jei.proxy;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;
import java.util.List;
import mezz.jei.runtime.JeiRuntime;
import codechicken.nei.util.LogHelper;
import java.util.Collection;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import java.util.HashSet;
import mezz.jei.recipes.RecipeRegistry;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.Internal;
import net.minecraft.item.ItemStack;
import codechicken.nei.api.API;
import java.util.Iterator;
import net.minecraft.client.gui.inventory.GuiContainer;
import codechicken.nei.api.INEIGuiHandler;
import net.minecraftforge.common.MinecraftForge;
import java.awt.Rectangle;
import java.util.Set;
import mezz.jei.api.IJeiHelpers;

public class JEIProxy implements IJEIProxy
{
    private static IJeiHelpers helpers;
    private static Set<Rectangle> extraAreasCache;
    
    public JEIProxy() {
        MinecraftForge.EVENT_BUS.register((Object)new EventHandler());
        API.registerNEIGuiHandler(new INEIGuiHandler() {
            @Override
            public boolean hideItemPanelSlot(final GuiContainer gui, final int x, final int y, final int w, final int h) {
                if (JEIProxy.extraAreasCache == null) {
                    JEIProxy.extraAreasCache = JEIProxy.this.getExtraAreas(gui);
                }
                for (final Rectangle rectangle : JEIProxy.extraAreasCache) {
                    if (rectangle.intersects(x, y, w, h)) {
                        return true;
                    }
                }
                return false;
            }
        });
    }
    
    @Override
    public boolean isJEIEnabled() {
        return true;
    }
    
    @Override
    public void openRecipeGui(final ItemStack stack) {
        final RecipeRegistry registry = Internal.getRuntime().getRecipeRegistry();
        final IFocus<ItemStack> focus = (IFocus<ItemStack>)registry.createFocus(IFocus.Mode.OUTPUT, (Object)stack);
        if (registry.getRecipeCategories((IFocus)focus).isEmpty()) {
            return;
        }
        Internal.getRuntime().getRecipesGui().show((IFocus)focus);
    }
    
    @Override
    public void openUsageGui(final ItemStack stack) {
        final RecipeRegistry registry = Internal.getRuntime().getRecipeRegistry();
        final IFocus<ItemStack> focus = (IFocus<ItemStack>)registry.createFocus(IFocus.Mode.INPUT, (Object)stack);
        if (registry.getRecipeCategories((IFocus)focus).isEmpty()) {
            return;
        }
        Internal.getRuntime().getRecipesGui().show((IFocus)focus);
    }
    
    @Override
    public boolean isBlacklistedJEI(final ItemStack stack) {
        return stack.func_190926_b() || JEIProxy.helpers.getIngredientBlacklist().isIngredientBlacklisted((Object)stack);
    }
    
    @Override
    public Set<Rectangle> getExtraAreas(final GuiContainer container) {
        try {
            final JeiRuntime runtime = Internal.getRuntime();
            if (runtime != null) {
                final Set<Rectangle> rectangles = new HashSet<Rectangle>();
                for (final IAdvancedGuiHandler<GuiContainer> handler : runtime.getActiveAdvancedGuiHandlers(container)) {
                    final List<Rectangle> ret = handler.getGuiExtraAreas(container);
                    if (ret != null) {
                        rectangles.addAll(ret);
                    }
                }
                return rectangles;
            }
        }
        catch (final Throwable e) {
            LogHelper.errorOnce(e, "ExtraAreas", "Error thrown whilst accessing JEI internals!", new Object[0]);
        }
        return new HashSet<Rectangle>();
    }
    
    @JEIPlugin
    public static class Plugin implements IModPlugin
    {
        public void register(final IModRegistry registry) {
            JEIProxy.helpers = registry.getJeiHelpers();
        }
    }
    
    public static class EventHandler
    {
        @SubscribeEvent
        public void tickEvent(final TickEvent.ClientTickEvent event) {
            if (event.phase == TickEvent.Phase.END) {
                JEIProxy.extraAreasCache = null;
            }
        }
    }
}
