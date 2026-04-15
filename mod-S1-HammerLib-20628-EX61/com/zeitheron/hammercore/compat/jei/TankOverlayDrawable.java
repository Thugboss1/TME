// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.compat.jei;

import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.client.gui.GuiTankTexture;
import mezz.jei.api.gui.IDrawable;

public class TankOverlayDrawable implements IDrawable
{
    public final GuiTankTexture texture;
    
    public TankOverlayDrawable(final GuiTankTexture texture) {
        this.texture = texture;
    }
    
    public int getWidth() {
        return this.texture.getWidth();
    }
    
    public int getHeight() {
        return this.texture.getHeight();
    }
    
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
        this.texture.draw(xOffset, yOffset);
    }
}
