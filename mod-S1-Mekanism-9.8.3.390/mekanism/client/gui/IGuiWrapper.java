// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import javax.annotation.Nullable;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IGuiWrapper
{
    void drawTexturedRect(final int p0, final int p1, final int p2, final int p3, final int p4, final int p5);
    
    void drawTexturedRectFromIcon(final int p0, final int p1, final TextureAtlasSprite p2, final int p3, final int p4);
    
    void displayTooltip(final String p0, final int p1, final int p2);
    
    void displayTooltips(final List<String> p0, final int p1, final int p2);
    
    @Nullable
    FontRenderer getFont();
}
