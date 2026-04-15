// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.util;

import io.github.phantamanta44.libnine.util.render.TextureResource;
import io.github.phantamanta44.libnine.util.render.TextureRegion;

public class ButtonRender
{
    private final TextureRegion normal;
    private final TextureRegion disabled;
    private final TextureRegion hovered;
    
    public ButtonRender(final TextureResource sheet, final int x, final int y, final int width, final int height) {
        this.normal = sheet.getRegion(x, y, width, height);
        this.disabled = sheet.getRegion(x, y + height, width, height);
        this.hovered = sheet.getRegion(x, y + height * 2, width, height);
    }
    
    public TextureRegion getSprite(final State state) {
        switch (state) {
            case NORMAL: {
                return this.normal;
            }
            case DISABLED: {
                return this.disabled;
            }
            case HOVERED: {
                return this.hovered;
            }
            default: {
                throw new IllegalArgumentException("Bad button state: " + state);
            }
        }
    }
    
    public enum State
    {
        NORMAL, 
        DISABLED, 
        HOVERED;
    }
}
