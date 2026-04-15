// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.gui.GuiScreen;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IWindowElement extends IElementGroup
{
    int getMouseX();
    
    int getMouseY();
    
    int getRelativeMouseX(@Nullable final IGuiElement p0);
    
    int getRelativeMouseY(@Nullable final IGuiElement p0);
    
    int getScreenWidth();
    
    int getScreenHeight();
    
    int getGuiHeight();
    
    int getGuiWidth();
    
    int getGuiLeft();
    
    int getGuiTop();
    
    GuiScreen getGui();
    
    TextureManager getTextureManager();
    
    FontRenderer getFontRenderer();
    
    @Nullable
    IGuiElement getMousedOverElement();
    
    @Nullable
    IGuiElement getDraggedElement();
    
    @Nullable
    IGuiElement getFocusedElement();
    
    boolean isMouseOver(final IGuiElement p0);
    
    boolean isDragged(final IGuiElement p0);
    
    boolean isFocused(final IGuiElement p0);
}
