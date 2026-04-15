// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import com.supermartijn642.core.ClientUtils;
import javax.annotation.Nonnull;
import net.minecraft.util.text.ITextComponent;

public abstract class ObjectBaseScreen<T> extends BaseScreen
{
    protected ObjectBaseScreen(final ITextComponent title) {
        super(title);
    }
    
    @Override
    protected float sizeX() {
        final T object = this.getObjectOrClose();
        return (object == null) ? 0.0f : this.sizeX(object);
    }
    
    protected abstract float sizeX(@Nonnull final T p0);
    
    @Override
    protected float sizeY() {
        final T object = this.getObjectOrClose();
        return (object == null) ? 0.0f : this.sizeY(object);
    }
    
    protected abstract float sizeY(@Nonnull final T p0);
    
    @Override
    protected void addWidgets() {
        final T object = this.getObjectOrClose();
        if (object != null) {
            this.addWidgets(object);
        }
    }
    
    protected abstract void addWidgets(@Nonnull final T p0);
    
    @Override
    public void tick() {
        final T object = this.getObjectOrClose();
        if (object == null) {
            return;
        }
        this.tick(object);
        super.tick();
    }
    
    protected void tick(@Nonnull final T object) {
    }
    
    @Override
    protected void renderBackground(final int mouseX, final int mouseY) {
        final T object = this.getObjectOrClose();
        if (object != null) {
            this.renderBackground(mouseX, mouseY, object);
        }
    }
    
    protected void renderBackground(final int mouseX, final int mouseY, @Nonnull final T object) {
        super.renderBackground(mouseX, mouseY);
    }
    
    @Override
    protected void render(final int mouseX, final int mouseY) {
        final T object = this.getObjectOrClose();
        if (object != null) {
            this.render(mouseX, mouseY, object);
        }
    }
    
    protected void render(final int mouseX, final int mouseY, @Nonnull final T object) {
    }
    
    @Override
    protected void renderForeground(final int mouseX, final int mouseY) {
        final T object = this.getObjectOrClose();
        if (object != null) {
            this.renderForeground(mouseX, mouseY, object);
        }
    }
    
    protected void renderForeground(final int mouseX, final int mouseY, @Nonnull final T object) {
        super.renderForeground(mouseX, mouseY);
    }
    
    @Override
    protected void renderTooltips(final int mouseX, final int mouseY) {
        final T object = this.getObjectOrClose();
        if (object != null) {
            this.renderTooltips(mouseX, mouseY, object);
        }
    }
    
    protected void renderTooltips(final int mouseX, final int mouseY, @Nonnull final T object) {
    }
    
    protected T getObjectOrClose() {
        final T object = this.getObject();
        if (object == null) {
            ClientUtils.closeScreen();
        }
        return object;
    }
    
    protected abstract T getObject();
}
