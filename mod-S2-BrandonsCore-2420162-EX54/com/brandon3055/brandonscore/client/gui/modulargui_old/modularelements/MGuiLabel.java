// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiLabel extends MGuiElementBase
{
    public String displayString;
    public EnumAlignment alignment;
    public boolean dropShadow;
    public int textColour;
    private int rotation;
    public boolean wrap;
    public boolean trim;
    
    public MGuiLabel(final IModularGui modularGui) {
        super(modularGui);
        this.displayString = "";
        this.alignment = EnumAlignment.CENTER;
        this.dropShadow = true;
        this.textColour = 16777215;
        this.rotation = 0;
        this.wrap = false;
        this.trim = false;
    }
    
    public MGuiLabel(final IModularGui gui, final int xPos, final int yPos, final int xSize, final int ySize, final String displayString) {
        super(gui, xPos, yPos, xSize, ySize);
        this.displayString = "";
        this.alignment = EnumAlignment.CENTER;
        this.dropShadow = true;
        this.textColour = 16777215;
        this.rotation = 0;
        this.wrap = false;
        this.trim = false;
        this.displayString = displayString;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderBackgroundLayer(mc, mouseX, mouseY, partialTicks);
        final FontRenderer fontrenderer = mc.field_71466_p;
        final int colour = this.getTextColour();
        final int fh = mc.field_71466_p.field_78288_b;
        String text = this.getDisplayString();
        if (this.rotation == 0) {
            final int buffer = 5;
            if (this.trim && fontrenderer.func_78256_a(text) > this.xSize - 4) {
                text = fontrenderer.func_78269_a(text, this.xSize - 8) + "...";
            }
            if (this.alignment == EnumAlignment.CENTER) {
                if (this.wrap) {
                    final float wrapCount = (float)fontrenderer.func_78271_c(text, this.xSize - buffer * 2).size();
                    this.drawCenteredSplitString(fontrenderer, text, (float)(this.xPos + this.xSize / 2), this.yPos - fh / 2 + this.ySize / 2.0f - fh * (wrapCount - 1.0f) / 2.0f, this.xSize - buffer * 2, colour, this.getDropShadow());
                }
                else {
                    this.drawCenteredString(fontrenderer, text, (float)(this.xPos + this.xSize / 2), (float)(this.yPos + (this.ySize - 8) / 2), colour, this.getDropShadow());
                }
            }
            else if (this.alignment == EnumAlignment.LEFT) {
                if (this.wrap) {
                    final float wrapCount = (float)fontrenderer.func_78271_c(text, this.xSize - buffer * 2).size();
                    this.drawSplitString(fontrenderer, text, (float)(this.xPos + buffer), this.yPos - fh / 2 + this.ySize / 2.0f - fh * (wrapCount - 1.0f) / 2.0f, this.xSize - buffer * 2, colour, this.getDropShadow());
                }
                else {
                    this.drawString(fontrenderer, text, (float)(this.xPos + buffer), (float)(this.yPos + (this.ySize - 8) / 2), colour, this.getDropShadow());
                }
            }
            else {
                this.drawString(fontrenderer, text, (float)(this.xPos + this.xSize - buffer - fontrenderer.func_78256_a(text)), (float)(this.yPos + (this.ySize - 8) / 2), colour, this.getDropShadow());
            }
        }
        else {
            if (this.trim && fontrenderer.func_78256_a(text) > this.ySize - 4) {
                text = fontrenderer.func_78269_a(text, this.ySize - 8) + "...";
            }
            final boolean rotateBottomToTop = this.rotation == -1;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(this.xPos + this.xSize / 2), (float)(this.yPos + this.ySize / 2 - fh / 2), 0.0f);
            GlStateManager.func_179114_b(rotateBottomToTop ? -90.0f : 90.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179109_b((float)(-(this.xPos + this.xSize / 2)), (float)(-(this.yPos + this.ySize / 2 - fh / 2)), 0.0f);
            final int translation = fh / 2;
            GlStateManager.func_179109_b(rotateBottomToTop ? ((float)(-translation)) : ((float)translation), (float)(-translation), 0.0f);
            if (this.alignment == EnumAlignment.CENTER) {
                this.drawCenteredString(mc.field_71466_p, text, (float)(this.xPos + this.xSize / 2), (float)(this.yPos + this.ySize / 2 - fh / 2), colour, this.getDropShadow());
            }
            else {
                final int buffer2 = 1 + (this.xSize - fh) / 2;
                if (this.alignment == EnumAlignment.LEFT) {
                    this.drawString(mc.field_71466_p, text, (float)(this.xPos + this.xSize / 2 - this.ySize / 2 + buffer2), (float)(this.yPos + this.ySize / 2 - fh / 2), colour, this.getDropShadow());
                }
                else {
                    this.drawString(mc.field_71466_p, text, (float)(this.xPos + this.xSize / 2 + this.ySize / 2 - fontrenderer.func_78256_a(text) - buffer2), (float)(this.yPos + this.ySize / 2 - fh / 2), colour, this.getDropShadow());
                }
            }
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public MGuiLabel setDisplayString(final String displayString) {
        this.displayString = displayString;
        return this;
    }
    
    public String getDisplayString() {
        return this.displayString;
    }
    
    public MGuiLabel setAlignment(final EnumAlignment alignment) {
        this.alignment = alignment;
        return this;
    }
    
    public MGuiLabel setTextColour(final int textColour) {
        this.textColour = textColour;
        return this;
    }
    
    public int getTextColour() {
        return this.textColour;
    }
    
    public MGuiLabel setShadow(final boolean dropShadow) {
        this.dropShadow = dropShadow;
        return this;
    }
    
    public boolean getDropShadow() {
        return this.dropShadow;
    }
    
    public MGuiLabel setRotation(int rotation) {
        if (rotation > 1) {
            rotation = 1;
        }
        else if (rotation < -1) {
            rotation = -1;
        }
        this.rotation = rotation;
        return this;
    }
    
    public MGuiLabel setWrap(final boolean wrap) {
        this.wrap = wrap;
        return this;
    }
    
    public MGuiLabel setTrim(final boolean trim) {
        this.trim = trim;
        return this;
    }
}
