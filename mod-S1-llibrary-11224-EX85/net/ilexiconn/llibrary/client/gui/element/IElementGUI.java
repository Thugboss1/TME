// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.gui.FontRenderer;
import java.util.Collection;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IElementGUI
{
    void addElement(final Element p0);
    
    void addElements(final Collection<Element> p0);
    
    void removeElement(final Element p0);
    
    void clearElements();
    
    void sendElementToBack(final Element p0);
    
    void sendElementToFront(final Element p0);
    
    boolean isElementOnTop(final Element p0);
    
    void playClickSound();
    
    FontRenderer getFontRenderer();
    
    TextureManager getTextureManager();
    
    void drawTexturedModalRect(final int p0, final int p1, final int p2, final int p3, final int p4, final int p5);
    
    void drawTexturedModalRect(final float p0, final float p1, final int p2, final int p3, final int p4, final int p5);
    
    void drawTexturedModalRect(final int p0, final int p1, final TextureAtlasSprite p2, final int p3, final int p4);
    
    int getHeight();
    
    int getWidth();
}
