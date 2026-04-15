// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import java.util.List;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class WidgetBase implements IWidget
{
    protected int x;
    protected int y;
    protected int w;
    protected int h;
    protected DynamicContainer container;
    @SideOnly(Side.CLIENT)
    protected DynamicGui gui;
    
    public WidgetBase(final int x, final int y, final int w, final int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addToGui(final DynamicGui gui) {
        this.gui = gui;
    }
    
    @Override
    public int getX() {
        return this.x;
    }
    
    @Override
    public int getY() {
        return this.y;
    }
    
    @Override
    public int getW() {
        return this.w;
    }
    
    @Override
    public int getH() {
        return this.h;
    }
    
    @Override
    public void addToContainer(final DynamicContainer container) {
        this.container = container;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<String> getToolTip() {
        return null;
    }
}
