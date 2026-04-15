// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.elements;

import mezz.jei.api.gui.ITickTimer;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.util.ErrorUtil;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.gui.IDrawableBuilder;

public class DrawableBuilder implements IDrawableBuilder
{
    private final ResourceLocation resourceLocation;
    private int u;
    private int v;
    private int width;
    private int height;
    private int textureWidth;
    private int textureHeight;
    private int paddingTop;
    private int paddingBottom;
    private int paddingLeft;
    private int paddingRight;
    
    public DrawableBuilder(final ResourceLocation resourceLocation, final int u, final int v, final int width, final int height) {
        this.textureWidth = 256;
        this.textureHeight = 256;
        this.paddingTop = 0;
        this.paddingBottom = 0;
        this.paddingLeft = 0;
        this.paddingRight = 0;
        ErrorUtil.checkNotNull(resourceLocation, "resourceLocation");
        this.u = u;
        this.v = v;
        this.width = width;
        this.height = height;
        this.resourceLocation = resourceLocation;
    }
    
    @Override
    public IDrawableBuilder setTextureSize(final int width, final int height) {
        this.textureWidth = width;
        this.textureHeight = height;
        return this;
    }
    
    @Override
    public IDrawableBuilder addPadding(final int paddingTop, final int paddingBottom, final int paddingLeft, final int paddingRight) {
        this.paddingTop = paddingTop;
        this.paddingBottom = paddingBottom;
        this.paddingLeft = paddingLeft;
        this.paddingRight = paddingRight;
        return this;
    }
    
    @Override
    public IDrawableBuilder trim(final int trimTop, final int trimBottom, final int trimLeft, final int trimRight) {
        this.u += trimLeft;
        this.v += trimTop;
        this.width -= trimLeft + trimRight;
        this.height -= trimTop + trimBottom;
        return this;
    }
    
    @Override
    public IDrawableStatic build() {
        return new DrawableResource(this.resourceLocation, this.u, this.v, this.width, this.height, this.paddingTop, this.paddingBottom, this.paddingLeft, this.paddingRight, this.textureWidth, this.textureHeight);
    }
    
    @Override
    public IDrawableAnimated buildAnimated(final int ticksPerCycle, final IDrawableAnimated.StartDirection startDirection, final boolean inverted) {
        ErrorUtil.checkNotNull(startDirection, "startDirection");
        final IDrawableStatic drawable = this.build();
        return new DrawableAnimated(drawable, ticksPerCycle, startDirection, inverted);
    }
    
    @Override
    public IDrawableAnimated buildAnimated(final ITickTimer tickTimer, final IDrawableAnimated.StartDirection startDirection) {
        final IDrawableStatic drawable = this.build();
        return new DrawableAnimated(drawable, tickTimer, startDirection);
    }
}
