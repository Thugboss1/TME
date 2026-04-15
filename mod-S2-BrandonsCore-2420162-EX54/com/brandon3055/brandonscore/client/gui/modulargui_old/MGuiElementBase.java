// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import java.awt.Rectangle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import java.util.LinkedList;
import java.util.List;

@Deprecated
public class MGuiElementBase
{
    public int xPos;
    public int yPos;
    public int xSize;
    public int ySize;
    private boolean enabled;
    public IModularGui modularGui;
    public String id;
    private List<String> groups;
    public LinkedList<MGuiElementBase> childElements;
    public FontRenderer fontRenderer;
    public Minecraft mc;
    public Object linkedObject;
    public MGuiElementBase parent;
    protected List<MGuiElementBase> toRemove;
    public int displayLevel;
    protected double zOffset;
    private Rectangle rectangle;
    
    public MGuiElementBase(final IModularGui modularGui) {
        this.enabled = true;
        this.id = "";
        this.groups = new ArrayList<String>();
        this.childElements = new LinkedList<MGuiElementBase>();
        this.linkedObject = null;
        this.parent = null;
        this.toRemove = new ArrayList<MGuiElementBase>();
        this.displayLevel = 0;
        this.zOffset = 0.0;
        this.rectangle = new Rectangle();
        this.modularGui = modularGui;
    }
    
    public MGuiElementBase(final IModularGui modularGui, final int xPos, final int yPos) {
        this(modularGui);
        this.xPos = xPos;
        this.yPos = yPos;
    }
    
    public MGuiElementBase(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        this(modularGui, xPos, yPos);
        this.xSize = xSize;
        this.ySize = ySize;
    }
    
    public void initElement() {
        for (final MGuiElementBase element : this.childElements) {
            element.initElement();
        }
    }
    
    public MGuiElementBase addChild(final MGuiElementBase element) {
        this.childElements.add(element);
        return element.parent = this;
    }
    
    public MGuiElementBase addChildren(final List<MGuiElementBase> elements) {
        this.childElements.addAll(elements);
        for (final MGuiElementBase element : elements) {
            element.parent = this;
        }
        return this;
    }
    
    public MGuiElementBase removeChild(final MGuiElementBase element) {
        if (element != null && this.childElements.contains(element)) {
            this.toRemove.add(element);
        }
        return this;
    }
    
    public MGuiElementBase removeChildByID(final String id) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.id != null && element.id.equals(id)) {
                this.toRemove.add(element);
                return this;
            }
        }
        return this;
    }
    
    public MGuiElementBase removeChildByGroup(final String group) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isInGroup(group)) {
                this.toRemove.add(element);
            }
        }
        return this;
    }
    
    public MGuiElementBase setChildIDEnabled(final String id, final boolean enabled) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.id != null && element.id.equals(id)) {
                element.enabled = enabled;
                return this;
            }
        }
        return this;
    }
    
    public MGuiElementBase setChildGroupEnabled(final String group, final boolean enabled) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isInGroup(group)) {
                element.enabled = enabled;
            }
        }
        return this;
    }
    
    public MGuiElementBase addToGroup(final String group) {
        this.groups.add(group);
        return this;
    }
    
    public MGuiElementBase removeFromGroup(final String group) {
        if (this.groups.contains(group)) {
            this.groups.remove(group);
        }
        return this;
    }
    
    public MGuiElementBase removeFromAllGroups() {
        this.groups.clear();
        return this;
    }
    
    public boolean isInGroup(final String group) {
        return this.groups.contains(group);
    }
    
    public List<String> getGroups() {
        return this.groups;
    }
    
    public MGuiElementBase setEnabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return GuiHelper.isInRect(this.xPos, this.yPos, this.xSize, this.ySize, mouseX, mouseY);
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.mouseReleased(mouseX, mouseY, state)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean handleMouseInput() {
        final int mouseX = Mouse.getEventX() * this.modularGui.screenWidth() / this.modularGui.getMinecraft().field_71443_c;
        final int mouseY = this.modularGui.screenHeight() - Mouse.getEventY() * this.modularGui.screenHeight() / this.modularGui.getMinecraft().field_71440_d - 1;
        final int scrollDirection = Mouse.getEventDWheel();
        if (scrollDirection != 0) {
            for (final MGuiElementBase element : this.childElements) {
                if (element.isEnabled() && element.handleMouseScroll(mouseX, mouseY, scrollDirection)) {
                    return true;
                }
            }
        }
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.handleMouseInput()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean handleMouseScroll(final int mouseX, final int mouseY, final int scrollDirection) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.handleMouseScroll(mouseX, mouseY, scrollDirection)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean keyTyped(final char typedChar, final int keyCode) throws IOException {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.keyTyped(typedChar, keyCode)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean onUpdate() {
        if (!this.toRemove.isEmpty()) {
            this.childElements.removeAll(this.toRemove);
            this.toRemove.clear();
        }
        for (final MGuiElementBase element : this.childElements) {
            if (element.onUpdate()) {
                return true;
            }
        }
        return false;
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled()) {
                element.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
            }
        }
    }
    
    public void renderForegroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled()) {
                element.renderForegroundLayer(minecraft, mouseX, mouseY, partialTicks);
            }
        }
    }
    
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isEnabled() && element.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks)) {
                return true;
            }
        }
        return false;
    }
    
    public GuiScreen getScreen() {
        return this.modularGui.getScreen();
    }
    
    @Override
    public int hashCode() {
        return ("[" + this.id + "-" + this.xPos + "-" + this.yPos + "-" + this.xSize + "-" + this.ySize + "" + this.displayLevel + "]").hashCode();
    }
    
    public void bindTexture(final ResourceLocation resourceLocation) {
        this.modularGui.getMinecraft().func_110434_K().func_110577_a(resourceLocation);
    }
    
    public MGuiElementBase setId(final String id) {
        this.id = id;
        return this;
    }
    
    public void setWorldAndResolution(final Minecraft mc, final int width, final int height) {
        this.mc = mc;
        this.fontRenderer = mc.field_71466_p;
        for (final MGuiElementBase element : this.childElements) {
            element.setWorldAndResolution(mc, width, height);
        }
    }
    
    public void moveBy(final int xAmount, final int yAmount) {
        this.xPos += xAmount;
        this.yPos += yAmount;
        for (final MGuiElementBase element : this.childElements) {
            element.moveBy(xAmount, yAmount);
        }
    }
    
    public void setXPos(final int x) {
        this.moveBy(x - this.xPos, 0);
    }
    
    public void setYPos(final int y) {
        this.moveBy(0, y - this.yPos);
    }
    
    public MGuiElementBase setLinkedObject(final Object linkedObject) {
        this.linkedObject = linkedObject;
        return this;
    }
    
    public Rectangle getRectangle() {
        this.rectangle.setBounds(this.xPos, this.yPos, this.xSize, this.ySize);
        return this.rectangle;
    }
    
    public double getRenderZLevel() {
        return this.modularGui.getZLevel() + this.zOffset;
    }
    
    public void drawHorizontalLine(double startX, double endX, final double y, final int color) {
        if (endX < startX) {
            final double i = startX;
            startX = endX;
            endX = i;
        }
        this.drawRect(startX, y, endX + 1.0, y + 1.0, color);
    }
    
    public void drawVerticalLine(final double x, double startY, double endY, final int color) {
        if (endY < startY) {
            final double i = startY;
            startY = endY;
            endY = i;
        }
        this.drawRect(x, startY + 1.0, x + 1.0, endY, color);
    }
    
    public void drawRect(double left, double top, double right, double bottom, final int color) {
        final double zLevel = this.getRenderZLevel();
        if (left < right) {
            final double i = left;
            left = right;
            right = i;
        }
        if (top < bottom) {
            final double j = top;
            top = bottom;
            bottom = j;
        }
        final float f3 = (color >> 24 & 0xFF) / 255.0f;
        final float f4 = (color >> 16 & 0xFF) / 255.0f;
        final float f5 = (color >> 8 & 0xFF) / 255.0f;
        final float f6 = (color & 0xFF) / 255.0f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179131_c(f4, f5, f6, f3);
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        vertexbuffer.func_181662_b(left, bottom, zLevel).func_181675_d();
        vertexbuffer.func_181662_b(right, bottom, zLevel).func_181675_d();
        vertexbuffer.func_181662_b(right, top, zLevel).func_181675_d();
        vertexbuffer.func_181662_b(left, top, zLevel).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    public void drawTexturedModalRect(final int x, final int y, final int textureX, final int textureY, final int width, final int height) {
        final double zLevel = this.getRenderZLevel();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexbuffer.func_181662_b((double)(x + 0), (double)(y + height), zLevel).func_187315_a((double)((textureX + 0) * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        vertexbuffer.func_181662_b((double)(x + width), (double)(y + height), zLevel).func_187315_a((double)((textureX + width) * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        vertexbuffer.func_181662_b((double)(x + width), (double)(y + 0), zLevel).func_187315_a((double)((textureX + width) * 0.00390625f), (double)((textureY + 0) * 0.00390625f)).func_181675_d();
        vertexbuffer.func_181662_b((double)(x + 0), (double)(y + 0), zLevel).func_187315_a((double)((textureX + 0) * 0.00390625f), (double)((textureY + 0) * 0.00390625f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawTexturedModalRect(final double xCoord, final double yCoord, final int minU, final int minV, final int maxU, final int maxV) {
        final double zLevel = this.getRenderZLevel();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexbuffer.func_181662_b(xCoord + 0.0, yCoord + (float)maxV, zLevel).func_187315_a((double)((minU + 0) * 0.00390625f), (double)((minV + maxV) * 0.00390625f)).func_181675_d();
        vertexbuffer.func_181662_b(xCoord + (float)maxU, yCoord + (float)maxV, zLevel).func_187315_a((double)((minU + maxU) * 0.00390625f), (double)((minV + maxV) * 0.00390625f)).func_181675_d();
        vertexbuffer.func_181662_b(xCoord + (float)maxU, yCoord + 0.0, zLevel).func_187315_a((double)((minU + maxU) * 0.00390625f), (double)((minV + 0) * 0.00390625f)).func_181675_d();
        vertexbuffer.func_181662_b(xCoord + 0.0, yCoord + 0.0, zLevel).func_187315_a((double)((minU + 0) * 0.00390625f), (double)((minV + 0) * 0.00390625f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawTexturedModalRect(final int xCoord, final int yCoord, final TextureAtlasSprite textureSprite, final int widthIn, final int heightIn) {
        final double zLevel = this.getRenderZLevel();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexbuffer.func_181662_b((double)(xCoord + 0), (double)(yCoord + heightIn), zLevel).func_187315_a((double)textureSprite.func_94209_e(), (double)textureSprite.func_94210_h()).func_181675_d();
        vertexbuffer.func_181662_b((double)(xCoord + widthIn), (double)(yCoord + heightIn), zLevel).func_187315_a((double)textureSprite.func_94212_f(), (double)textureSprite.func_94210_h()).func_181675_d();
        vertexbuffer.func_181662_b((double)(xCoord + widthIn), (double)(yCoord + 0), zLevel).func_187315_a((double)textureSprite.func_94212_f(), (double)textureSprite.func_94206_g()).func_181675_d();
        vertexbuffer.func_181662_b((double)(xCoord + 0), (double)(yCoord + 0), zLevel).func_187315_a((double)textureSprite.func_94209_e(), (double)textureSprite.func_94206_g()).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawModalRectWithCustomSizedTexture(final double x, final double y, final double u, final double v, final double width, final double height, final double textureWidth, final double textureHeight) {
        final double zLevel = this.getRenderZLevel();
        final double f = 1.0 / textureWidth;
        final double f2 = 1.0 / textureHeight;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexbuffer.func_181662_b(x, y + height, zLevel).func_187315_a(u * f, (v + height) * f2).func_181675_d();
        vertexbuffer.func_181662_b(x + width, y + height, zLevel).func_187315_a((u + width) * f, (v + height) * f2).func_181675_d();
        vertexbuffer.func_181662_b(x + width, y, zLevel).func_187315_a((u + width) * f, v * f2).func_181675_d();
        vertexbuffer.func_181662_b(x, y, zLevel).func_187315_a(u * f, v * f2).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawScaledCustomSizeModalRect(final double xPos, final double yPos, final double u, final double v, final double uWidth, final double vHeight, final double width, final double height, final double textureSheetWidth, final double testureSheetHeight) {
        final double zLevel = this.getRenderZLevel();
        final double f = 1.0 / textureSheetWidth;
        final double f2 = 1.0 / testureSheetHeight;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexbuffer.func_181662_b(xPos, yPos + height, zLevel).func_187315_a(u * f, (v + vHeight) * f2).func_181675_d();
        vertexbuffer.func_181662_b(xPos + width, yPos + height, zLevel).func_187315_a((u + uWidth) * f, (v + vHeight) * f2).func_181675_d();
        vertexbuffer.func_181662_b(xPos + width, yPos, zLevel).func_187315_a((u + uWidth) * f, v * f2).func_181675_d();
        vertexbuffer.func_181662_b(xPos, yPos, zLevel).func_187315_a(u * f, v * f2).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public int drawString(final FontRenderer fontRenderer, final String text, final float x, final float y, final int color) {
        return this.drawString(fontRenderer, text, x, y, color, false);
    }
    
    public int drawString(final FontRenderer fontRenderer, final String text, final float x, final float y, final int color, final boolean dropShadow) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.0, 0.0, this.getRenderZLevel() + 1.0);
        final int i = fontRenderer.func_175065_a(text, x, y, color, dropShadow);
        GlStateManager.func_179121_F();
        return i;
    }
    
    public void drawCenteredString(final FontRenderer fontRenderer, final String text, final float x, final float y, final int color, final boolean dropShadow) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.0, 0.0, this.getRenderZLevel() + 1.0);
        fontRenderer.func_175065_a(text, x - fontRenderer.func_78256_a(text) / 2, y, color, dropShadow);
        GlStateManager.func_179121_F();
    }
    
    public void drawSplitString(final FontRenderer fontRenderer, final String text, final float x, float y, final int wrapWidth, final int color, final boolean dropShadow) {
        for (final String s : fontRenderer.func_78271_c(text, wrapWidth)) {
            this.drawString(fontRenderer, s, x, y, color, dropShadow);
            y += fontRenderer.field_78288_b;
        }
    }
    
    public void drawCenteredSplitString(final FontRenderer fontRenderer, final String str, final float x, float y, final int wrapWidth, final int color, final boolean dropShadow) {
        for (final String s : fontRenderer.func_78271_c(str, wrapWidth)) {
            this.drawCenteredString(fontRenderer, s, x, y, color, dropShadow);
            y += fontRenderer.field_78288_b;
        }
    }
    
    public void drawHoveringText(final List<String> textLines, final int mouseX, final int mouseY, final FontRenderer font, final int screenWidth, final int screenHeight) {
        final double oldOffset = this.zOffset;
        this.zOffset = 190.0;
        this.drawHoveringText(textLines, mouseX, mouseY, font, screenWidth, screenHeight, -1);
        this.zOffset = oldOffset;
    }
    
    public void drawHoveringText(List<String> textLines, final int mouseX, final int mouseY, final FontRenderer font, final int screenWidth, final int screenHeight, final int maxTextWidth) {
        if (!textLines.isEmpty()) {
            GlStateManager.func_179101_C();
            RenderHelper.func_74518_a();
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            int tooltipTextWidth = 0;
            for (final String textLine : textLines) {
                final int textLineWidth = font.func_78256_a(textLine);
                if (textLineWidth > tooltipTextWidth) {
                    tooltipTextWidth = textLineWidth;
                }
            }
            boolean needsWrap = false;
            int titleLinesCount = 1;
            int tooltipX = mouseX + 12;
            if (tooltipX + tooltipTextWidth + 4 > screenWidth) {
                tooltipX = mouseX - 16 - tooltipTextWidth;
                if (tooltipX < 4) {
                    if (mouseX > screenWidth / 2) {
                        tooltipTextWidth = mouseX - 12 - 8;
                    }
                    else {
                        tooltipTextWidth = screenWidth - 16 - mouseX;
                    }
                    needsWrap = true;
                }
            }
            if (maxTextWidth > 0 && tooltipTextWidth > maxTextWidth) {
                tooltipTextWidth = maxTextWidth;
                needsWrap = true;
            }
            if (needsWrap) {
                int wrappedTooltipWidth = 0;
                final List<String> wrappedTextLines = new ArrayList<String>();
                for (int i = 0; i < textLines.size(); ++i) {
                    final String textLine2 = textLines.get(i);
                    final List<String> wrappedLine = font.func_78271_c(textLine2, tooltipTextWidth);
                    if (i == 0) {
                        titleLinesCount = wrappedLine.size();
                    }
                    for (final String line : wrappedLine) {
                        final int lineWidth = font.func_78256_a(line);
                        if (lineWidth > wrappedTooltipWidth) {
                            wrappedTooltipWidth = lineWidth;
                        }
                        wrappedTextLines.add(line);
                    }
                }
                tooltipTextWidth = wrappedTooltipWidth;
                textLines = wrappedTextLines;
                if (mouseX > screenWidth / 2) {
                    tooltipX = mouseX - 16 - tooltipTextWidth;
                }
                else {
                    tooltipX = mouseX + 12;
                }
            }
            int tooltipY = mouseY - 12;
            int tooltipHeight = 8;
            if (textLines.size() > 1) {
                tooltipHeight += (textLines.size() - 1) * 10;
                if (textLines.size() > titleLinesCount) {
                    tooltipHeight += 2;
                }
            }
            if (tooltipY + tooltipHeight + 6 > screenHeight) {
                tooltipY = screenHeight - tooltipHeight - 6;
            }
            if (tooltipY < 4) {
                tooltipY = 4;
            }
            ++this.zOffset;
            final int backgroundColor = -267386864;
            this.drawGradientRect(tooltipX - 3, tooltipY - 4, tooltipX + tooltipTextWidth + 3, tooltipY - 3, -267386864, -267386864);
            this.drawGradientRect(tooltipX - 3, tooltipY + tooltipHeight + 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 4, -267386864, -267386864);
            this.drawGradientRect(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, -267386864, -267386864);
            this.drawGradientRect(tooltipX - 4, tooltipY - 3, tooltipX - 3, tooltipY + tooltipHeight + 3, -267386864, -267386864);
            this.drawGradientRect(tooltipX + tooltipTextWidth + 3, tooltipY - 3, tooltipX + tooltipTextWidth + 4, tooltipY + tooltipHeight + 3, -267386864, -267386864);
            final int borderColorStart = 1347420415;
            final int borderColorEnd = 1344798847;
            this.drawGradientRect(tooltipX - 3, tooltipY - 3 + 1, tooltipX - 3 + 1, tooltipY + tooltipHeight + 3 - 1, 1347420415, 1344798847);
            this.drawGradientRect(tooltipX + tooltipTextWidth + 2, tooltipY - 3 + 1, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3 - 1, 1347420415, 1344798847);
            this.drawGradientRect(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY - 3 + 1, 1347420415, 1347420415);
            this.drawGradientRect(tooltipX - 3, tooltipY + tooltipHeight + 2, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, 1344798847, 1344798847);
            for (int lineNumber = 0; lineNumber < textLines.size(); ++lineNumber) {
                final String line = textLines.get(lineNumber);
                this.drawString(font, line, (float)tooltipX, (float)tooltipY, -1, true);
                if (lineNumber + 1 == titleLinesCount) {
                    tooltipY += 2;
                }
                tooltipY += 10;
            }
            --this.zOffset;
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            RenderHelper.func_74519_b();
            GlStateManager.func_179091_B();
        }
    }
    
    public void drawGradientRect(final double left, final double top, final double right, final double bottom, final int colour1, final int colour2) {
        final double zLevel = this.getRenderZLevel();
        final float alpha1 = (colour1 >> 24 & 0xFF) / 255.0f;
        final float red1 = (colour1 >> 16 & 0xFF) / 255.0f;
        final float green1 = (colour1 >> 8 & 0xFF) / 255.0f;
        final float blue1 = (colour1 & 0xFF) / 255.0f;
        final float alpha2 = (colour2 >> 24 & 0xFF) / 255.0f;
        final float red2 = (colour2 >> 16 & 0xFF) / 255.0f;
        final float green2 = (colour2 >> 8 & 0xFF) / 255.0f;
        final float blue2 = (colour2 & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vertexbuffer.func_181662_b(right, top, zLevel).func_181666_a(red1, green1, blue1, alpha1).func_181675_d();
        vertexbuffer.func_181662_b(left, top, zLevel).func_181666_a(red1, green1, blue1, alpha1).func_181675_d();
        vertexbuffer.func_181662_b(left, bottom, zLevel).func_181666_a(red2, green2, blue2, alpha2).func_181675_d();
        vertexbuffer.func_181662_b(right, bottom, zLevel).func_181666_a(red2, green2, blue2, alpha2).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public void drawColouredRect(final double posX, final double posY, final double xSize, final double ySize, final int colour) {
        this.drawGradientRect(posX, posY, posX + xSize, posY + ySize, colour, colour);
    }
    
    public void drawBorderedRect(final double posX, final double posY, final double xSize, final double ySize, final double borderWidth, final int fillColour, final int borderColour) {
        this.drawColouredRect(posX, posY, xSize, borderWidth, borderColour);
        this.drawColouredRect(posX, posY + ySize - borderWidth, xSize, borderWidth, borderColour);
        this.drawColouredRect(posX, posY + borderWidth, borderWidth, ySize - 2.0 * borderWidth, borderColour);
        this.drawColouredRect(posX + xSize - borderWidth, posY + borderWidth, borderWidth, ySize - 2.0 * borderWidth, borderColour);
        this.drawColouredRect(posX + borderWidth, posY + borderWidth, xSize - 2.0 * borderWidth, ySize - 2.0 * borderWidth, fillColour);
    }
    
    public static int mixColours(final int colour1, final int colour2) {
        return mixColours(colour1, colour2, false);
    }
    
    public static int mixColours(final int colour1, final int colour2, final boolean subtract) {
        final int alpha1 = colour1 >> 24 & 0xFF;
        final int alpha2 = colour2 >> 24 & 0xFF;
        final int red1 = colour1 >> 16 & 0xFF;
        final int red2 = colour2 >> 16 & 0xFF;
        final int green1 = colour1 >> 8 & 0xFF;
        final int green2 = colour2 >> 8 & 0xFF;
        final int blue1 = colour1 & 0xFF;
        final int blue2 = colour2 & 0xFF;
        final int alpha3 = MathHelper.func_76125_a(alpha1 + (subtract ? (-alpha2) : alpha2), 0, 255);
        final int red3 = MathHelper.func_76125_a(red1 + (subtract ? (-red2) : red2), 0, 255);
        final int green3 = MathHelper.func_76125_a(green1 + (subtract ? (-green2) : green2), 0, 255);
        final int blue3 = MathHelper.func_76125_a(blue1 + (subtract ? (-blue2) : blue2), 0, 255);
        return (alpha3 & 0xFF) << 24 | (red3 & 0xFF) << 16 | (green3 & 0xFF) << 8 | (blue3 & 0xFF);
    }
}
