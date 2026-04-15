// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements;

import java.io.IOException;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.LayoutHelper;
import java.util.function.Supplier;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.MDElementContainer;

public class LinkElement extends MDElementBase<LinkElement>
{
    private MDElementContainer container;
    private String linkTarget;
    public String altText;
    public Style linkStyle;
    public boolean shadow;
    private String displayText;
    public Supplier<Integer> defaultColour;
    
    public LinkElement(final MDElementContainer container, final String linkTarget) {
        this.altText = "";
        this.linkStyle = Style.TEXT;
        this.shadow = false;
        this.displayText = "";
        this.defaultColour = null;
        this.container = container;
        this.linkTarget = linkTarget;
    }
    
    @Override
    public void layoutElement(final LayoutHelper layout, final List<MDElementBase> lineElement) {
        this.displayText = (this.altText.isEmpty() ? this.linkTarget : this.altText);
        if (layout.getWidth() < 10) {
            return;
        }
        final int avalibleTextWidth = layout.getWidth() - this.leftPad - this.rightPad;
        final List<String> wrappedText = this.fontRenderer.func_78271_c(this.displayText, avalibleTextWidth);
        int textWidth = 0;
        for (final String text : wrappedText) {
            textWidth = Math.max(textWidth, this.fontRenderer.func_78256_a(text));
        }
        final int textHeight = this.fontRenderer.func_78267_b(this.displayText, avalibleTextWidth);
        this.setSize(textWidth + this.leftPad + this.rightPad, textHeight + this.topPad + this.bottomPad);
        super.layoutElement(layout, (List<MDElementBase<LinkElement>>)lineElement);
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        final boolean isMouseOver = this.isMouseOver(mouseX, mouseY);
        final int colour = (this.hasColour || (this.hasColourHover && isMouseOver)) ? this.getColour(isMouseOver) : this.defaultColour.get();
        final int colourBorder = (this.hasColourBorder || (this.hasColourBorderHover && isMouseOver)) ? this.getColourBorder(isMouseOver) : colour;
        final int drawX = this.xPos() + this.leftPad;
        final int drawWidth = this.xSize() - this.leftPad - this.rightPad;
        if (this.linkStyle == Style.TEXT) {
            String text = TextFormatting.UNDERLINE + this.displayText;
            if (isMouseOver) {
                text = TextFormatting.ITALIC + text;
            }
            this.drawCenteredSplitString(this.fontRenderer, text, (float)(drawX + drawWidth / 2), (float)(this.yPos() + this.topPad), this.xSize() - this.leftPad - this.rightPad, colour, this.shadow);
        }
        else {
            int textColour;
            if (this.linkStyle == Style.VANILLA) {
                this.renderVanillaButtonTexture(this.xPos(), this.yPos(), this.xSize(), this.ySize(), isMouseOver, false);
                textColour = colour;
            }
            else {
                this.drawBorderedRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), 1.0, 0xFF000000 | colour, 0xFF000000 | colourBorder);
                textColour = this.defaultColour.get();
            }
            this.drawCenteredSplitString(this.fontRenderer, this.displayText, (float)(drawX + drawWidth / 2), (float)(this.yPos() + this.topPad), this.xSize() - this.leftPad - this.rightPad, textColour, this.shadow);
        }
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.isMouseOver(mouseX, mouseY)) {
            if (this.container.linkDisplayTarget != null) {
                final MGuiElementBase e = this.container.linkDisplayTarget;
                final int width = this.fontRenderer.func_78256_a(this.linkTarget);
                final int height = this.fontRenderer.func_78267_b(this.linkTarget, e.xSize()) + 4;
                this.zOffset += this.container.linkDisplayZOffset;
                this.drawColouredRect(e.xPos(), e.maxYPos() - height, Math.min(Math.max(width + 4, e.xSize() / 2), e.xSize()), height, -1879048192);
                this.drawSplitString(this.fontRenderer, this.linkTarget, (float)(e.xPos() + 2), (float)(e.maxYPos() - height + 2), e.xSize(), 12632256, false);
                this.zOffset -= this.container.linkDisplayZOffset;
            }
            if (this.enableTooltip && !this.tooltip.isEmpty()) {
                this.drawHoveringText(this.tooltip, mouseX, mouseY, this.fontRenderer, this.screenWidth, this.screenHeight);
            }
            return true;
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY)) {
            this.container.handleLinkClick(this.linkTarget, mouseButton);
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    public enum Style
    {
        TEXT, 
        SOLID, 
        VANILLA;
    }
}
