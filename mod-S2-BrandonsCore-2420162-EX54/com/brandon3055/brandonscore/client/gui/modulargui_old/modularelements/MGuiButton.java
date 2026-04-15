// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import java.util.Arrays;
import java.io.IOException;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiButton extends MGuiElementBase
{
    protected static final ResourceLocation BUTTON_TEXTURES;
    public String displayString;
    public List<String> toolTip;
    public int buttonId;
    public String buttonName;
    public boolean disabled;
    protected IMGuiListener listener;
    public EnumAlignment alignment;
    public boolean dropShadow;
    public int toolTipDelay;
    public int hoverTime;
    public boolean mouseOver;
    public boolean trim;
    
    public MGuiButton(final IModularGui modularGui) {
        super(modularGui);
        this.displayString = "";
        this.toolTip = null;
        this.buttonId = -1;
        this.buttonName = "";
        this.disabled = false;
        this.listener = null;
        this.alignment = EnumAlignment.CENTER;
        this.dropShadow = true;
        this.toolTipDelay = 10;
        this.mouseOver = false;
        this.trim = false;
        if (modularGui instanceof IMGuiListener) {
            this.listener = (IMGuiListener)modularGui;
        }
    }
    
    public MGuiButton(final IModularGui gui, final int buttonId, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, xPos, yPos, xSize, ySize);
        this.displayString = "";
        this.toolTip = null;
        this.buttonId = -1;
        this.buttonName = "";
        this.disabled = false;
        this.listener = null;
        this.alignment = EnumAlignment.CENTER;
        this.dropShadow = true;
        this.toolTipDelay = 10;
        this.mouseOver = false;
        this.trim = false;
        this.displayString = buttonText;
        this.buttonId = buttonId;
        if (this.modularGui instanceof IMGuiListener) {
            this.listener = (IMGuiListener)this.modularGui;
        }
    }
    
    public MGuiButton(final IModularGui gui, final String buttonName, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, xPos, yPos, xSize, ySize);
        this.displayString = "";
        this.toolTip = null;
        this.buttonId = -1;
        this.buttonName = "";
        this.disabled = false;
        this.listener = null;
        this.alignment = EnumAlignment.CENTER;
        this.dropShadow = true;
        this.toolTipDelay = 10;
        this.mouseOver = false;
        this.trim = false;
        this.displayString = buttonText;
        this.buttonName = buttonName;
        if (this.modularGui instanceof IMGuiListener) {
            this.listener = (IMGuiListener)this.modularGui;
        }
    }
    
    public MGuiButton(final IModularGui gui, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        super(gui, xPos, yPos, xSize, ySize);
        this.displayString = "";
        this.toolTip = null;
        this.buttonId = -1;
        this.buttonName = "";
        this.disabled = false;
        this.listener = null;
        this.alignment = EnumAlignment.CENTER;
        this.dropShadow = true;
        this.toolTipDelay = 10;
        this.mouseOver = false;
        this.trim = false;
        this.displayString = buttonText;
        if (this.modularGui instanceof IMGuiListener) {
            this.listener = (IMGuiListener)this.modularGui;
        }
    }
    
    public MGuiButton setListener(final IMGuiListener listener) {
        this.listener = listener;
        return this;
    }
    
    protected int getRenderState(final boolean hovered) {
        int i = 1;
        if (this.disabled) {
            i = 0;
        }
        else if (hovered) {
            i = 2;
        }
        return i;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        String displayString = this.getDisplayString();
        final FontRenderer fontrenderer = mc.field_71466_p;
        mc.func_110434_K().func_110577_a(MGuiButton.BUTTON_TEXTURES);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final boolean hovered = this.isMouseOver(mouseX, mouseY);
        final int k = this.getRenderState(hovered);
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        this.drawTexturedModalRect(this.xPos, this.yPos, 0, 46 + k * 20, this.xSize % 2 + this.xSize / 2, this.ySize);
        this.drawTexturedModalRect(this.xSize % 2 + this.xPos + this.xSize / 2, this.yPos, 200 - this.xSize / 2, 46 + k * 20, this.xSize / 2, this.ySize);
        if (this.ySize < 20) {
            this.drawTexturedModalRect(this.xPos, this.yPos + 3, 0, 46 + k * 20 + 20 - this.ySize + 3, this.xSize % 2 + this.xSize / 2, this.ySize - 3);
            this.drawTexturedModalRect(this.xSize % 2 + this.xPos + this.xSize / 2, this.yPos + 3, 200 - this.xSize / 2, 46 + k * 20 + 20 - this.ySize + 3, this.xSize / 2, this.ySize - 3);
        }
        if (this.trim && fontrenderer.func_78256_a(displayString) > this.xSize - 4) {
            displayString = fontrenderer.func_78269_a(displayString, this.xSize - 8) + "..";
        }
        final int l = this.getTextColour(hovered, this.disabled);
        if (this.alignment == EnumAlignment.CENTER) {
            this.drawCenteredString(fontrenderer, displayString, (float)(this.xPos + this.xSize / 2), (float)(this.yPos + (this.ySize - 8) / 2), l, this.dropShadow);
        }
        else {
            final int buffer = 1 + (this.ySize - fontrenderer.field_78288_b) / 2;
            if (this.alignment == EnumAlignment.LEFT) {
                this.drawString(fontrenderer, displayString, (float)(this.xPos + buffer), (float)(this.yPos + (this.ySize - 8) / 2), l, this.dropShadow);
            }
            else {
                this.drawString(fontrenderer, displayString, (float)(this.xPos + this.xSize - buffer - fontrenderer.func_78256_a(displayString)), (float)(this.yPos + (this.ySize - 8) / 2), l, this.dropShadow);
            }
        }
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.mouseOver = this.isMouseOver(mouseX, mouseY);
        final List<String> toolTip = this.getToolTip();
        if (this.mouseOver && this.hoverTime >= this.toolTipDelay && toolTip != null && !toolTip.isEmpty()) {
            this.drawHoveringText(toolTip, mouseX, mouseY, minecraft.field_71466_p, this.modularGui.screenWidth(), this.modularGui.screenHeight());
            return true;
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY) && !this.disabled) {
            this.modularGui.getMinecraft().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            if (this.listener != null) {
                this.listener.onMGuiEvent("BUTTON_PRESS", this);
            }
            this.onPressed(mouseX, mouseY, mouseButton);
            return true;
        }
        return false;
    }
    
    public void onPressed(final int mouseX, final int mouseY, final int mouseButton) {
    }
    
    public MGuiButton setButtonId(final int buttonId) {
        this.buttonId = buttonId;
        return this;
    }
    
    public MGuiButton setButtonName(final String buttonName) {
        this.buttonName = buttonName;
        return this;
    }
    
    public MGuiButton setDisplayString(final String displayString) {
        this.displayString = displayString;
        return this;
    }
    
    public String getDisplayString() {
        return this.displayString;
    }
    
    public MGuiButton setAlignment(final EnumAlignment alignment) {
        this.alignment = alignment;
        return this;
    }
    
    public MGuiButton setShadow(final boolean dropShadow) {
        this.dropShadow = dropShadow;
        return this;
    }
    
    public MGuiButton setToolTip(final String[] toolTip) {
        this.toolTip = Arrays.asList(toolTip);
        return this;
    }
    
    public MGuiButton setToolTip(final List<String> toolTip) {
        this.toolTip = toolTip;
        return this;
    }
    
    public List<String> getToolTip() {
        return this.toolTip;
    }
    
    public int getTextColour(final boolean hovered, final boolean disabled) {
        if (disabled) {
            return 10526880;
        }
        return hovered ? 16777120 : 14737632;
    }
    
    public MGuiButton setToolTipDelay(final int toolTipDelay) {
        this.toolTipDelay = toolTipDelay;
        return this;
    }
    
    @Override
    public boolean onUpdate() {
        if (this.mouseOver) {
            ++this.hoverTime;
        }
        else {
            this.hoverTime = 0;
        }
        return super.onUpdate();
    }
    
    public MGuiButton setTrim(final boolean trim) {
        this.trim = trim;
        return this;
    }
    
    static {
        BUTTON_TEXTURES = new ResourceLocation("textures/gui/widgets.png");
    }
}
