// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.util.text.ITextComponent;

public abstract class ObjectBaseContainerScreen<T, X extends ObjectBaseContainer<T>> extends BaseContainerScreen<X>
{
    public ObjectBaseContainerScreen(final X screenContainer, final ITextComponent title) {
        super(screenContainer, title);
    }
    
    @Override
    protected int sizeX() {
        final T object = this.getObjectOrClose();
        return (object == null) ? 0 : this.sizeX(object);
    }
    
    protected abstract int sizeX(@Nonnull final T p0);
    
    @Override
    protected int sizeY() {
        final T object = this.getObjectOrClose();
        return (object == null) ? 0 : this.sizeY(object);
    }
    
    protected abstract int sizeY(@Nonnull final T p0);
    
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
        super.render(mouseX, mouseY);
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
    
    @Nullable
    protected T getObjectOrClose() {
        return ((ObjectBaseContainer)this.container).getObjectOrClose();
    }
}
