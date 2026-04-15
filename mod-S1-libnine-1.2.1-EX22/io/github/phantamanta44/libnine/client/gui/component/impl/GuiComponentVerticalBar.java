// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui.component.impl;

import java.util.function.Supplier;
import io.github.phantamanta44.libnine.util.function.IFloatSupplier;
import io.github.phantamanta44.libnine.util.render.TextureRegion;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;

public class GuiComponentVerticalBar extends GuiComponent
{
    private final TextureRegion bg;
    private final TextureRegion fg;
    private final int innerX;
    private final int innerY;
    private final int innerWidth;
    private final int innerHeight;
    private final IFloatSupplier dataSrc;
    private final Supplier<String> ttSrc;
    
    public GuiComponentVerticalBar(final int x, final int y, final TextureRegion bg, final TextureRegion fg, final int offsetX, final int offsetY, final IFloatSupplier dataSrc, final Supplier<String> ttSrc) {
        super(x, y, bg.getWidth(), bg.getHeight());
        this.bg = bg;
        this.fg = fg;
        this.innerX = x + offsetX;
        this.innerY = y + offsetY;
        this.innerWidth = this.width - 2 * offsetX;
        this.innerHeight = this.height - 2 * offsetY;
        this.dataSrc = dataSrc;
        this.ttSrc = ttSrc;
    }
    
    @Override
    public void render(final float partialTicks, final int mX, final int mY, final boolean mouseOver) {
        this.bg.draw(this.x, this.y, this.width, this.height);
        this.fg.drawPartial(this.innerX, this.innerY, this.innerWidth, this.innerHeight, 0.0f, 1.0f - this.dataSrc.get(), 1.0f, 1.0f);
    }
    
    @Override
    public void renderTooltip(final float partialTicks, final int mX, final int mY) {
        this.drawTooltip(this.ttSrc.get(), mX, mY);
    }
}
