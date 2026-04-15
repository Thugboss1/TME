// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.itemsearch;

import java.lang.reflect.Field;
import at.feldim2425.moreoverlays.MoreOverlays;
import javax.annotation.Nonnull;
import mezz.jei.api.IJeiRuntime;
import net.minecraft.client.gui.GuiTextField;
import mezz.jei.gui.overlay.IngredientListOverlay;
import mezz.jei.api.IIngredientFilter;
import mezz.jei.api.IIngredientListOverlay;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.BlankModPlugin;

@JEIPlugin
public class JeiModule extends BlankModPlugin
{
    public static IIngredientListOverlay overlay;
    public static IIngredientFilter filter;
    private static IngredientListOverlay overlayInternal;
    private static GuiTextField textField;
    
    public void onRuntimeAvailable(@Nonnull final IJeiRuntime jeiRuntime) {
        JeiModule.overlay = jeiRuntime.getIngredientListOverlay();
        JeiModule.filter = jeiRuntime.getIngredientFilter();
        updateModule();
    }
    
    public static void updateModule() {
        if (JeiModule.overlay instanceof IngredientListOverlay) {
            JeiModule.overlayInternal = (IngredientListOverlay)JeiModule.overlay;
            try {
                final Field searchField = IngredientListOverlay.class.getDeclaredField("searchField");
                searchField.setAccessible(true);
                JeiModule.textField = (GuiTextField)searchField.get(JeiModule.overlayInternal);
            }
            catch (final NoSuchFieldException | IllegalAccessException e) {
                MoreOverlays.logger.error("Something went wrong. Tried to load JEI Search Text Field object");
                e.printStackTrace();
            }
        }
        else {
            JeiModule.overlayInternal = null;
            JeiModule.textField = null;
        }
    }
    
    public static boolean hasJEIFocus() {
        return JeiModule.overlayInternal != null && JeiModule.overlayInternal.hasKeyboardFocus();
    }
    
    public static GuiTextField getJEITextField() {
        return JeiModule.textField;
    }
}
