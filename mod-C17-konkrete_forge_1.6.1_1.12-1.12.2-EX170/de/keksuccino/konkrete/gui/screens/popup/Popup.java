// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.screens.popup;

import java.util.Iterator;
import net.minecraft.client.Minecraft;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import java.util.ArrayList;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.util.List;
import net.minecraft.client.gui.Gui;

public abstract class Popup extends Gui
{
    private boolean displayed;
    private int alpha;
    private List<AdvancedButton> buttons;
    
    public Popup(final int backgroundAlpha) {
        this.displayed = false;
        this.buttons = new ArrayList<AdvancedButton>();
        this.alpha = backgroundAlpha;
    }
    
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        if (!this.isDisplayed()) {
            return;
        }
        GlStateManager.func_179147_l();
        Gui.func_73734_a(0, 0, renderIn.field_146294_l, renderIn.field_146295_m, new Color(0, 0, 0, this.alpha).getRGB());
        GlStateManager.func_179084_k();
    }
    
    public boolean isDisplayed() {
        return this.displayed;
    }
    
    public void setDisplayed(final boolean b) {
        this.displayed = b;
    }
    
    public List<AdvancedButton> getButtons() {
        return this.buttons;
    }
    
    protected void addButton(final AdvancedButton b) {
        if (!this.buttons.contains(b)) {
            this.buttons.add(b);
            b.ignoreBlockedInput = true;
            this.colorizePopupButton(b);
        }
    }
    
    protected void removeButton(final AdvancedButton b) {
        if (this.buttons.contains(b)) {
            this.buttons.remove(b);
        }
    }
    
    protected void renderButtons(final int mouseX, final int mouseY) {
        for (final AdvancedButton b : this.buttons) {
            b.func_191745_a(Minecraft.func_71410_x(), mouseX, mouseY, Minecraft.func_71410_x().func_184121_ak());
        }
    }
    
    protected void colorizePopupButton(final AdvancedButton b) {
        b.setBackgroundColor(new Color(102, 102, 153), new Color(133, 133, 173), new Color(163, 163, 194), new Color(163, 163, 194), 1);
    }
}
