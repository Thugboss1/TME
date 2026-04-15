// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.button;

import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;

public class ButtonData
{
    private long id;
    protected String compatibilityId;
    private String key;
    private GuiButton button;
    private GuiScreen screen;
    private boolean replaced;
    public String label;
    public int x;
    public int y;
    public int width;
    public int height;
    public boolean hasHoverLabel;
    
    public ButtonData(final GuiButton button, final long id, @Nullable final String key, final GuiScreen fromScreen) {
        this.replaced = false;
        this.hasHoverLabel = false;
        this.id = id;
        this.key = key;
        this.button = button;
        this.screen = fromScreen;
        this.label = button.field_146126_j;
        this.x = button.field_146128_h;
        this.y = button.field_146129_i;
        this.width = button.field_146120_f;
        this.height = button.field_146121_g;
    }
    
    public GuiButton getButton() {
        return this.button;
    }
    
    public void replaceButton(final GuiButton w) {
        this.button = w;
        this.replaced = true;
    }
    
    public boolean isReplaced() {
        return this.replaced;
    }
    
    public GuiScreen getScreen() {
        return this.screen;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public long getId() {
        return this.id;
    }
    
    public String getCompatibilityId() {
        return this.compatibilityId;
    }
    
    public void setCompatibilityId(final String id) {
        this.compatibilityId = id;
    }
}
