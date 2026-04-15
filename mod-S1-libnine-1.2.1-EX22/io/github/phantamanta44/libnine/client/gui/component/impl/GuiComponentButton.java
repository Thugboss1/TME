// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui.component.impl;

import net.minecraft.client.resources.I18n;
import io.github.phantamanta44.libnine.util.render.TextureRegion;
import javax.annotation.Nullable;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;

public class GuiComponentButton extends GuiComponent
{
    @Nullable
    private final String tooltipKey;
    private final TextureRegion texNormal;
    private final TextureRegion texHovered;
    private final TextureRegion texDisabled;
    private final Runnable callback;
    private boolean disabled;
    
    public GuiComponentButton(final int x, final int y, final int width, final int height, @Nullable final String tooltipKey, final TextureRegion texNormal, final TextureRegion texHovered, final TextureRegion texDisabled, final Runnable callback) {
        super(x, y, width, height);
        this.disabled = false;
        this.tooltipKey = tooltipKey;
        this.texNormal = texNormal;
        this.texHovered = texHovered;
        this.texDisabled = texDisabled;
        this.callback = callback;
    }
    
    public void setDisabled(final boolean disabled) {
        this.disabled = disabled;
    }
    
    @Override
    public void render(final float partialTicks, final int mX, final int mY, final boolean mouseOver) {
        (this.disabled ? this.texDisabled : (mouseOver ? this.texHovered : this.texNormal)).draw(this.x, this.y, this.width, this.height);
    }
    
    @Override
    public boolean onClick(final int mX, final int mY, final int button, final boolean mouseOver) {
        if (mouseOver && !this.disabled && button == 0) {
            this.callback.run();
            playClickSound();
            return true;
        }
        return false;
    }
    
    @Override
    public void renderTooltip(final float partialTicks, final int mX, final int mY) {
        if (this.tooltipKey != null) {
            this.drawTooltip(I18n.func_135052_a(this.tooltipKey, new Object[0]), mX, mY);
        }
    }
}
