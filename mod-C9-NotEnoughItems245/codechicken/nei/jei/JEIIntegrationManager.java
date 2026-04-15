// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.jei;

import codechicken.nei.jei.proxy.DummyProxy;
import codechicken.nei.jei.proxy.JEIProxy;
import net.minecraftforge.fml.common.Loader;
import mezz.jei.config.KeyBindings;
import net.minecraft.client.settings.KeyBinding;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.ingredients.IngredientFilter;
import java.lang.reflect.Field;
import net.minecraft.item.ItemStack;
import codechicken.lib.config.ConfigTagParent;
import mezz.jei.input.GuiTextFieldFilter;
import mezz.jei.gui.overlay.IngredientListOverlay;
import mezz.jei.runtime.JeiRuntime;
import mezz.jei.config.Config;
import mezz.jei.Internal;
import codechicken.nei.VisibilityData;
import codechicken.lib.annotation.FunctionProxy;
import codechicken.nei.jei.proxy.IJEIProxy;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class JEIIntegrationManager
{
    @FunctionProxy
    public static IJEIProxy proxy;
    public static boolean jeiLoaded;
    public static EnumItemBrowser searchBoxOwner;
    public static EnumItemBrowser itemPanelOwner;
    
    public static void pushChanges(final VisibilityData data) {
        final JeiRuntime runtime = Internal.getRuntime();
        if (runtime != null) {
            final IngredientListOverlay overlay = runtime.getIngredientListOverlay();
            final GuiTextFieldFilter fieldFilter = getTextFieldFilter(overlay);
            if (JEIIntegrationManager.searchBoxOwner == EnumItemBrowser.JEI) {
                data.showSearchSection = false;
                if (fieldFilter != null) {
                    fieldFilter.func_146189_e(true);
                }
            }
            else {
                data.showSearchSection = true;
                if (fieldFilter != null) {
                    fieldFilter.func_146189_e(false);
                }
            }
            if (JEIIntegrationManager.itemPanelOwner == EnumItemBrowser.JEI) {
                data.showItemPanel = false;
                if (!Config.isOverlayEnabled()) {
                    Config.toggleOverlayEnabled();
                }
            }
            else {
                final boolean b = true;
                data.showSearchSection = b;
                data.showItemPanel = b;
                if (Config.isOverlayEnabled()) {
                    Config.toggleOverlayEnabled();
                }
            }
        }
    }
    
    public static void initConfig(final ConfigTagParent tag) {
        setItemPanelOwner(tag.getTag("jei.itemPanel").getIntValue(1));
        setSearchBoxOwner(tag.getTag("jei.searchBox").getIntValue(1));
    }
    
    public static void openRecipeGui(final ItemStack stack) {
        JEIIntegrationManager.proxy.openRecipeGui(stack);
    }
    
    public static void openUsageGui(final ItemStack stack) {
        JEIIntegrationManager.proxy.openUsageGui(stack);
    }
    
    public static boolean isBlacklisted(final ItemStack stack) {
        return JEIIntegrationManager.proxy.isBlacklistedJEI(stack);
    }
    
    public static boolean setSearchBoxOwner(final int ordinal) {
        try {
            JEIIntegrationManager.searchBoxOwner = EnumItemBrowser.values()[ordinal];
            return true;
        }
        catch (final IndexOutOfBoundsException e) {
            JEIIntegrationManager.searchBoxOwner = EnumItemBrowser.NEI;
            return false;
        }
    }
    
    public static boolean setSearchBoxOwner(final EnumItemBrowser browser) {
        JEIIntegrationManager.searchBoxOwner = browser;
        return true;
    }
    
    public static boolean setItemPanelOwner(final EnumItemBrowser browser) {
        JEIIntegrationManager.itemPanelOwner = browser;
        return true;
    }
    
    public static boolean setItemPanelOwner(final int ordinal) {
        try {
            JEIIntegrationManager.itemPanelOwner = EnumItemBrowser.values()[ordinal];
            return true;
        }
        catch (final IndexOutOfBoundsException e) {
            JEIIntegrationManager.itemPanelOwner = EnumItemBrowser.NEI;
            return false;
        }
    }
    
    public static GuiTextFieldFilter getTextFieldFilter() {
        if (Internal.getRuntime() == null) {
            return null;
        }
        return getTextFieldFilter(Internal.getRuntime().getIngredientListOverlay());
    }
    
    private static GuiTextFieldFilter getTextFieldFilter(final IngredientListOverlay overlay) {
        if (overlay == null) {
            return null;
        }
        try {
            final Field field = overlay.getClass().getDeclaredField("searchField");
            field.setAccessible(true);
            return (GuiTextFieldFilter)field.get(overlay);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static IngredientFilter getItemFilter(final GuiTextFieldFilter fieldFilter) {
        if (fieldFilter == null) {
            return null;
        }
        try {
            final Field field = fieldFilter.getClass().getDeclaredField("ingredientFilter");
            field.setAccessible(true);
            return (IngredientFilter)field.get(fieldFilter);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static void setFilterText(final String text) {
        if (Internal.getRuntime() != null && Internal.getRuntime().getItemListOverlay() != null) {
            final IngredientListOverlay overlay = Internal.getRuntime().getIngredientListOverlay();
            overlay.onSetFilterText(text);
        }
    }
    
    public static List<Object> getFilteredItems() {
        if (Internal.getRuntime() != null && Internal.getRuntime().getItemListOverlay() != null) {
            final IngredientListOverlay overlay = Internal.getRuntime().getIngredientListOverlay();
            final IngredientFilter filter = getItemFilter(getTextFieldFilter(overlay));
            if (filter != null) {
                return (List<Object>)filter.getFilteredIngredients();
            }
        }
        return new ArrayList<Object>();
    }
    
    public static KeyBinding getShowUses() {
        return KeyBindings.showUses;
    }
    
    public static KeyBinding getShowRecipes() {
        return KeyBindings.showRecipe;
    }
    
    public static KeyBinding getFocusSearch() {
        return KeyBindings.focusSearch;
    }
    
    public static KeyBinding getRecipeBack() {
        return KeyBindings.recipeBack;
    }
    
    public static KeyBinding getToggleOverlay() {
        return KeyBindings.toggleOverlay;
    }
    
    public static void handleJEIError(final Throwable throwable) {
    }
    
    public static String proxyCallback() {
        if (Loader.isModLoaded("jei")) {
            JEIIntegrationManager.jeiLoaded = true;
            return JEIProxy.class.getName();
        }
        JEIIntegrationManager.jeiLoaded = false;
        return DummyProxy.class.getName();
    }
    
    static {
        JEIIntegrationManager.searchBoxOwner = EnumItemBrowser.JEI;
        JEIIntegrationManager.itemPanelOwner = EnumItemBrowser.JEI;
    }
}
