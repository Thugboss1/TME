// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.content;

import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.MouseInput;
import java.util.Collection;
import java.util.Arrays;
import net.minecraft.util.ResourceLocation;
import java.util.ArrayList;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.gui.Gui;

public class HorizontalSwitcher extends Gui
{
    private int width;
    private AdvancedImageButton prev;
    private AdvancedImageButton next;
    private int selected;
    private List<String> values;
    private Color valuecolor;
    private Color valuebackcolor;
    
    public HorizontalSwitcher(final int displayWidth, final boolean ignoreBlockedInput, final String... values) {
        this.selected = 0;
        this.values = new ArrayList<String>();
        this.valuecolor = Color.WHITE;
        this.valuebackcolor = Color.LIGHT_GRAY;
        this.prev = new AdvancedImageButton(0, 0, 20, 20, new ResourceLocation("keksuccino", "arrow_left.png"), true, press -> {
            final int i = this.selected - 1;
            if (i >= 0) {
                this.selected = i;
            }
            return;
        });
        this.prev.ignoreBlockedInput = ignoreBlockedInput;
        this.next = new AdvancedImageButton(0, 0, 20, 20, new ResourceLocation("keksuccino", "arrow_right.png"), true, press -> {
            final int j = this.selected + 1;
            if (j <= this.values.size() - 1) {
                this.selected = j;
            }
            return;
        });
        this.next.ignoreBlockedInput = ignoreBlockedInput;
        if (values != null) {
            this.values.addAll(Arrays.asList(values));
        }
        this.width = displayWidth;
    }
    
    public void render(final int x, final int y) {
        final int mouseX = MouseInput.getMouseX();
        final int mouseY = MouseInput.getMouseY();
        final float partial = Minecraft.func_71410_x().func_184121_ak();
        String sel = "-------";
        if (!this.values.isEmpty()) {
            sel = this.values.get(this.selected);
        }
        this.prev.field_146128_h = x;
        this.prev.field_146129_i = y;
        this.prev.func_191745_a(Minecraft.func_71410_x(), mouseX, mouseY, partial);
        func_73734_a(x + 25, y, x + 25 + this.width, y + 20, this.valuebackcolor.getRGB());
        this.func_73732_a(Minecraft.func_71410_x().field_71466_p, sel, x + 25 + this.width / 2, y + 5, this.valuecolor.getRGB());
        this.next.field_146128_h = x + 25 + this.width + 5;
        this.next.field_146129_i = y;
        this.next.func_191745_a(Minecraft.func_71410_x(), mouseX, mouseY, partial);
    }
    
    public void addValue(final String value) {
        if (!this.values.contains(value)) {
            this.values.add(value);
            this.selected = 0;
        }
    }
    
    public void removeValue(final String value) {
        if (this.values.contains(value)) {
            this.values.remove(value);
            this.selected = 0;
        }
    }
    
    public int getTotalWidth() {
        return this.width + 50;
    }
    
    public int getHeight() {
        return 20;
    }
    
    public void setButtonColor(final Color idle, final Color hovered, final Color idleBorder, final Color hoveredBorder, final int borderWidth) {
        this.next.setBackgroundColor(idle, hovered, idleBorder, hoveredBorder, borderWidth);
        this.prev.setBackgroundColor(idle, hovered, idleBorder, hoveredBorder, borderWidth);
    }
    
    public void setValueColor(final Color color) {
        this.valuecolor = color;
    }
    
    public void setValueBackgroundColor(final Color color) {
        this.valuebackcolor = color;
    }
    
    public String getSelectedValue() {
        if (this.values.isEmpty()) {
            return null;
        }
        return this.values.get(this.selected);
    }
    
    public void setSelectedValue(final String value) {
        if (this.values.contains(value)) {
            int i = 0;
            for (final String s : this.values) {
                if (s.equals(value)) {
                    this.selected = i;
                    return;
                }
                ++i;
            }
        }
    }
}
