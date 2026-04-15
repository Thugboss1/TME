// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;

public class WidgetBackground extends WidgetBase
{
    private ResourceLocation texture;
    
    public WidgetBackground(final IWidget other, final ResourceLocation location, final int expand) {
        this(other.getX() - expand, other.getY() - expand, other.getW() + 2 * expand, other.getH() + 2 * expand, location);
    }
    
    public WidgetBackground(final int x, final int y, final int w, final int h, final ResourceLocation texture) {
        super(x, y, w, h);
        this.texture = texture;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.texture);
        gui.drawBasicBackground(guiLeft + this.getX(), guiTop + this.getY(), this.getW(), this.getH());
    }
}
