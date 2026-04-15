// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.custom.components;

import noppes.npcs.api.gui.ICustomGuiComponent;
import noppes.npcs.api.wrapper.gui.CustomGuiLabelWrapper;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import noppes.npcs.client.gui.custom.GuiCustom;
import noppes.npcs.client.gui.custom.interfaces.IGuiComponent;
import net.minecraft.client.gui.GuiLabel;

public class CustomGuiLabel extends GuiLabel implements IGuiComponent
{
    GuiCustom parent;
    String fullLabel;
    int colour;
    String[] hoverText;
    float scale;
    
    public CustomGuiLabel(final String label, final int id, final int x, final int y, final int width, final int height) {
        this(label, id, x, y, width, height, 16777215);
    }
    
    public CustomGuiLabel(final String label, final int id, final int x, final int y, final int width, final int height, final int colour) {
        super(Minecraft.func_71410_x().field_71466_p, id, GuiCustom.guiLeft + x, GuiCustom.guiTop + y, width, height, colour);
        this.scale = 1.0f;
        this.fullLabel = label;
        this.colour = colour;
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        final int sWidth = fontRenderer.func_78256_a(label);
        for (final String s : fontRenderer.func_78271_c(label, width)) {
            this.func_175202_a(s);
        }
    }
    
    public void setParent(final GuiCustom parent) {
        this.parent = parent;
    }
    
    public void onRender(final Minecraft mc, final int mouseX, final int mouseY, final int mouseWheel, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, (float)this.field_175204_i);
        final boolean hovered = mouseX >= this.field_146162_g && mouseY >= this.field_146174_h && mouseX < this.field_146162_g + this.field_146167_a && mouseY < this.field_146174_h + this.field_146161_f;
        this.func_146159_a(mc, mouseX, mouseY);
        if (hovered && this.hoverText != null && this.hoverText.length > 0) {
            this.parent.hoverText = this.hoverText;
        }
        GlStateManager.func_179121_F();
    }
    
    public int getID() {
        return this.field_175204_i;
    }
    
    public void setScale(final float scale) {
        this.scale = scale;
    }
    
    public static CustomGuiLabel fromComponent(final CustomGuiLabelWrapper component) {
        final CustomGuiLabel lbl = new CustomGuiLabel(component.getText(), component.getID(), component.getPosX(), component.getPosY(), component.getWidth(), component.getHeight(), component.getColor());
        lbl.setScale(component.getScale());
        if (component.hasHoverText()) {
            lbl.hoverText = component.getHoverText();
        }
        return lbl;
    }
    
    public ICustomGuiComponent toComponent() {
        final CustomGuiLabelWrapper component = new CustomGuiLabelWrapper(this.field_175204_i, this.fullLabel, this.field_146162_g, this.field_146174_h, this.field_146167_a, this.field_146161_f, this.colour);
        component.setHoverText(this.hoverText);
        return component;
    }
}
