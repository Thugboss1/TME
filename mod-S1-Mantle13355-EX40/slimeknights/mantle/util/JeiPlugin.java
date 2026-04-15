// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.util;

import mezz.jei.api.ingredients.IModIngredientRegistration;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.IJeiRuntime;
import net.minecraft.client.gui.inventory.GuiContainer;
import javax.annotation.Nullable;
import java.awt.Rectangle;
import java.util.List;
import slimeknights.mantle.client.gui.GuiMultiModule;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import javax.annotation.Nonnull;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JeiPlugin implements IModPlugin
{
    public void register(@Nonnull final IModRegistry registry) {
        registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new IAdvancedGuiHandler<GuiMultiModule>() {
                @Nonnull
                public Class<GuiMultiModule> getGuiContainerClass() {
                    return GuiMultiModule.class;
                }
                
                @Nullable
                public List<Rectangle> getGuiExtraAreas(@Nonnull final GuiMultiModule guiContainer) {
                    return guiContainer.getModuleAreas();
                }
                
                public Object getIngredientUnderMouse(final GuiMultiModule guiContainer, final int mouseX, final int mouseY) {
                    return null;
                }
            } });
    }
    
    public void onRuntimeAvailable(@Nonnull final IJeiRuntime jeiRuntime) {
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
    }
    
    public void registerIngredients(final IModIngredientRegistration registry) {
    }
}
