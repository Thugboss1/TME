// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.integration.jei;

import net.minecraft.client.gui.inventory.GuiContainer;
import javax.annotation.Nullable;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.GuiCraftGUI;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mezz.jei.api.IModPlugin;

@SideOnly(Side.CLIENT)
@JEIPlugin
public class CoreJeiPlugin implements IModPlugin
{
    public void register(final IModRegistry registry) {
        registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new CoreGuiHandler() });
    }
    
    private static class CoreGuiHandler implements IAdvancedGuiHandler<GuiCraftGUI>
    {
        public Class<GuiCraftGUI> getGuiContainerClass() {
            return GuiCraftGUI.class;
        }
        
        @Nullable
        public Object getIngredientUnderMouse(final GuiCraftGUI guiContainer, final int mouseX, final int mouseY) {
            final IWidget widgetUnderMouse = guiContainer.getWidgetUnderMouse();
            if (widgetUnderMouse != null) {
                return widgetUnderMouse.getIngredient();
            }
            return null;
        }
    }
}
