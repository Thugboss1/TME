// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiColourProvider;
import java.util.function.Supplier;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiLabel extends MGuiElementBase<GuiLabel>
{
    protected boolean trim;
    protected boolean wrap;
    protected boolean dropShadow;
    protected GuiAlign alignment;
    protected GuiAlign.TextRotation rotation;
    private int textColour;
    private String labelText;
    private Supplier<String> displayStringSupplier;
    private GuiColourProvider.HoverColour<Integer> texColGetter;
    
    public GuiLabel() {
        this.trim = true;
        this.wrap = false;
        this.dropShadow = true;
        this.alignment = GuiAlign.CENTER;
        this.rotation = GuiAlign.TextRotation.NORMAL;
        this.textColour = -1;
        this.labelText = "";
    }
    
    public GuiLabel(final int xPos, final int yPos) {
        super(xPos, yPos);
        this.trim = true;
        this.wrap = false;
        this.dropShadow = true;
        this.alignment = GuiAlign.CENTER;
        this.rotation = GuiAlign.TextRotation.NORMAL;
        this.textColour = -1;
        this.labelText = "";
    }
    
    public GuiLabel(final int xPos, final int yPos, final int xSize, final int ySize) {
        super(xPos, yPos, xSize, ySize);
        this.trim = true;
        this.wrap = false;
        this.dropShadow = true;
        this.alignment = GuiAlign.CENTER;
        this.rotation = GuiAlign.TextRotation.NORMAL;
        this.textColour = -1;
        this.labelText = "";
    }
    
    public GuiLabel(final String labelText) {
        this.trim = true;
        this.wrap = false;
        this.dropShadow = true;
        this.alignment = GuiAlign.CENTER;
        this.rotation = GuiAlign.TextRotation.NORMAL;
        this.textColour = -1;
        this.labelText = "";
        this.labelText = labelText;
    }
    
    public GuiLabel(final int xPos, final int yPos, final String labelText) {
        this(xPos, yPos);
        this.labelText = labelText;
    }
    
    public GuiLabel(final int xPos, final int yPos, final int xSize, final int ySize, final String labelText) {
        this(xPos, yPos, xSize, ySize);
        this.labelText = labelText;
    }
    
    public GuiLabel setLabelText(final String displayString) {
        this.labelText = displayString;
        return this;
    }
    
    public GuiLabel setDisplaySupplier(final Supplier<String> displayStringSupplier) {
        this.displayStringSupplier = displayStringSupplier;
        return this;
    }
    
    public String getLabelText() {
        return (this.displayStringSupplier != null) ? this.displayStringSupplier.get() : this.labelText;
    }
    
    public GuiLabel setAlignment(final GuiAlign alignment) {
        this.alignment = alignment;
        return this;
    }
    
    public GuiAlign getAlignment() {
        return this.alignment;
    }
    
    public GuiLabel setTrim(final boolean trim) {
        this.trim = trim;
        if (trim) {
            this.wrap = false;
        }
        return this;
    }
    
    public GuiLabel setWrap(final boolean wrap) {
        this.wrap = wrap;
        if (wrap) {
            this.trim = false;
        }
        return this;
    }
    
    public GuiLabel setRotation(final GuiAlign.TextRotation rotation) {
        this.rotation = rotation;
        return this;
    }
    
    public GuiAlign.TextRotation getRotation() {
        return this.rotation;
    }
    
    public GuiLabel setShadow(final boolean dropShadow) {
        this.dropShadow = dropShadow;
        return this;
    }
    
    public boolean hasShadow() {
        return this.dropShadow;
    }
    
    public int getTextColour(final boolean hovered) {
        if (this.texColGetter != null) {
            return this.texColGetter.getColour(hovered);
        }
        return this.textColour;
    }
    
    public GuiLabel setTextColGetter(final GuiColourProvider.HoverColour<Integer> texColGetter) {
        this.texColGetter = texColGetter;
        return this;
    }
    
    public GuiLabel setTextColour(final int colour, final int colourHover) {
        this.setTextColGetter(hovering -> hovering ? colourHover : colour);
        return this;
    }
    
    public GuiLabel setTextColour(final int colour) {
        if (this.texColGetter != null) {
            final int hover = this.texColGetter.getColour(true);
            this.setTextColGetter(hovering -> hovering ? hover : colour);
        }
        this.setTextColGetter(hovering -> colour);
        return this;
    }
    
    @Override
    public void renderElement(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        final boolean mouseOver = this.isMouseOver(mouseX, mouseY);
        super.renderElement(mc, mouseX, mouseY, partialTicks);
        final String displayString = this.getLabelText();
        if (!displayString.isEmpty()) {
            final int colour = this.getTextColour(mouseOver);
            final int widthLimit = (this.rotation == GuiAlign.TextRotation.NORMAL || this.rotation == GuiAlign.TextRotation.ROT_180) ? this.getInsetRect().width : this.getInsetRect().height;
            int ySize = this.fontRenderer.field_78288_b;
            if (this.wrap && !this.trim) {
                ySize = this.fontRenderer.func_78267_b(displayString, widthLimit);
            }
            final boolean wrap = this.wrap && this.fontRenderer.func_78256_a(displayString) > widthLimit;
            int yPos = this.getInsetRect().y + this.getInsetRect().height / 2 - ySize / 2;
            int xPos = this.getInsetRect().x;
            switch (this.rotation) {
                case NORMAL: {
                    this.drawCustomString(this.fontRenderer, displayString, (float)xPos, (float)yPos, widthLimit, colour, this.getAlignment(), this.getRotation(), wrap, this.trim, this.hasShadow());
                    break;
                }
                case ROT_CC: {
                    xPos = this.getInsetRect().x + this.getInsetRect().width / 2 - ySize / 2;
                    yPos = this.getInsetRect().y;
                    this.drawCustomString(this.fontRenderer, displayString, (float)xPos, (float)yPos, widthLimit, colour, this.getAlignment(), this.getRotation(), wrap, this.trim, this.hasShadow());
                    break;
                }
                case ROT_C: {
                    xPos = this.getInsetRect().x + this.getInsetRect().width / 2 - ySize / 2;
                    yPos = this.getInsetRect().y;
                    this.drawCustomString(this.fontRenderer, displayString, (float)(xPos + ySize), (float)yPos, widthLimit, colour, this.getAlignment(), this.getRotation(), wrap, this.trim, this.hasShadow());
                    break;
                }
                case ROT_180: {
                    this.drawCustomString(this.fontRenderer, displayString, (float)xPos, (float)yPos, widthLimit, colour, this.getAlignment(), this.getRotation(), wrap, this.trim, this.hasShadow());
                    break;
                }
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    public GuiLabel setWidthFromText() {
        final int textWidth = this.fontRenderer.func_78256_a(this.getLabelText());
        this.setXSize(textWidth + this.getInsets().left + this.getInsets().right);
        return this;
    }
    
    public GuiLabel setWidthFromText(final int ySize) {
        this.setYSize(ySize);
        return this.setWidthFromText();
    }
    
    public GuiLabel setHeightForText() {
        final int textHeight = this.fontRenderer.func_78267_b(this.getLabelText(), this.getInsetRect().width);
        this.setYSize(textHeight + this.getInsets().top + this.getInsets().bottom);
        return this;
    }
    
    public GuiLabel setHeightForText(final int xSize) {
        this.setXSize(xSize);
        return this.setHeightForText();
    }
}
