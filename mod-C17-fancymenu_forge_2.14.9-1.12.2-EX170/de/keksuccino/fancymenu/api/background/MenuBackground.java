// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.api.background;

import net.minecraft.client.gui.GuiScreen;
import javax.annotation.Nonnull;

public abstract class MenuBackground
{
    private final String backgroundIdentifier;
    private final MenuBackgroundType type;
    public float opacity;
    
    public MenuBackground(@Nonnull final String uniqueBackgroundIdentifier, @Nonnull final MenuBackgroundType type) {
        this.opacity = 1.0f;
        this.backgroundIdentifier = uniqueBackgroundIdentifier;
        this.type = type;
    }
    
    public abstract void onOpenMenu();
    
    public abstract void render(final GuiScreen p0, final boolean p1);
    
    public void onResetBackground() {
    }
    
    public String getIdentifier() {
        return this.backgroundIdentifier;
    }
    
    public MenuBackgroundType getType() {
        return this.type;
    }
}
