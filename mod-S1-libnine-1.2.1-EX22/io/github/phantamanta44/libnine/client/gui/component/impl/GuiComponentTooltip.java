// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui.component.impl;

import java.util.function.Supplier;
import io.github.phantamanta44.libnine.util.render.TextureRegion;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;

public class GuiComponentTooltip extends GuiComponent
{
    private final TextureRegion texture;
    private final Supplier<String> src;
    
    public GuiComponentTooltip(final int x, final int y, final TextureRegion texture, final Supplier<String> src) {
        super(x, y, texture.getWidth(), texture.getHeight());
        this.texture = texture;
        this.src = src;
    }
    
    @Override
    public void render(final float partialTicks, final int mX, final int mY, final boolean mouseOver) {
        this.texture.draw(this.x, this.y, this.width, this.height);
    }
    
    @Override
    public void renderTooltip(final float partialTicks, final int mX, final int mY) {
        this.drawTooltip(this.src.get(), mX, mY);
    }
}
