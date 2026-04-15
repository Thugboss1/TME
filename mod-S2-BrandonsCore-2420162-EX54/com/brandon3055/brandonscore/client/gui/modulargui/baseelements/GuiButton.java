// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.baseelements;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import java.io.IOException;
import scala.Unit;
import scala.Function0;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiColourProvider;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IButtonListener;
import java.util.function.Supplier;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiButton extends MGuiElementBase<GuiButton>
{
    protected static ResourceLocation BUTTON_TEXTURES;
    protected ResourceLocation textureOverride;
    protected Supplier<ResourceLocation> textureSupplier;
    protected IButtonListener buttonListener;
    protected boolean trim;
    protected boolean wrap;
    protected boolean disabled;
    protected boolean dropShadow;
    protected GuiAlign alignment;
    protected GuiAlign.TextRotation rotation;
    private double backgroundBorderWidth;
    private String displayString;
    private boolean toggleMode;
    private boolean toggleActiveState;
    private boolean vanillaButtonRender;
    private boolean drawBorderedRectBackground;
    private Supplier<Boolean> toggleStateSupplier;
    private Supplier<String> displayStringSupplier;
    private Supplier<Boolean> disabledStateSupplier;
    private GuiColourProvider.HoverDisableColour<Integer> texColGetter;
    private GuiColourProvider.HoverDisableColour<Integer> rectFillColour;
    private GuiColourProvider.HoverDisableColour<Integer> rectBorderColour;
    public int buttonId;
    public String buttonName;
    public boolean playClick;
    public int textXOffset;
    public int textYOffset;
    
    public GuiButton() {
        this.buttonListener = null;
        this.trim = true;
        this.wrap = false;
        this.disabled = false;
        this.dropShadow = true;
        this.alignment = GuiAlign.CENTER;
        this.rotation = GuiAlign.TextRotation.NORMAL;
        this.backgroundBorderWidth = 1.0;
        this.displayString = "";
        this.toggleMode = false;
        this.toggleActiveState = false;
        this.vanillaButtonRender = false;
        this.drawBorderedRectBackground = false;
        this.buttonId = -1;
        this.buttonName = "";
        this.playClick = true;
        this.textXOffset = 0;
        this.textYOffset = 0;
        this.setInsets(5, 5, 5, 5);
    }
    
    public GuiButton(final int xPos, final int yPos) {
        super(xPos, yPos);
        this.buttonListener = null;
        this.trim = true;
        this.wrap = false;
        this.disabled = false;
        this.dropShadow = true;
        this.alignment = GuiAlign.CENTER;
        this.rotation = GuiAlign.TextRotation.NORMAL;
        this.backgroundBorderWidth = 1.0;
        this.displayString = "";
        this.toggleMode = false;
        this.toggleActiveState = false;
        this.vanillaButtonRender = false;
        this.drawBorderedRectBackground = false;
        this.buttonId = -1;
        this.buttonName = "";
        this.playClick = true;
        this.textXOffset = 0;
        this.textYOffset = 0;
        this.setInsets(5, 5, 5, 5);
    }
    
    public GuiButton(final int xPos, final int yPos, final int xSize, final int ySize) {
        super(xPos, yPos, xSize, ySize);
        this.buttonListener = null;
        this.trim = true;
        this.wrap = false;
        this.disabled = false;
        this.dropShadow = true;
        this.alignment = GuiAlign.CENTER;
        this.rotation = GuiAlign.TextRotation.NORMAL;
        this.backgroundBorderWidth = 1.0;
        this.displayString = "";
        this.toggleMode = false;
        this.toggleActiveState = false;
        this.vanillaButtonRender = false;
        this.drawBorderedRectBackground = false;
        this.buttonId = -1;
        this.buttonName = "";
        this.playClick = true;
        this.textXOffset = 0;
        this.textYOffset = 0;
        this.setInsets(5, 5, 5, 5);
    }
    
    public GuiButton(final String buttonText) {
        this.buttonListener = null;
        this.trim = true;
        this.wrap = false;
        this.disabled = false;
        this.dropShadow = true;
        this.alignment = GuiAlign.CENTER;
        this.rotation = GuiAlign.TextRotation.NORMAL;
        this.backgroundBorderWidth = 1.0;
        this.displayString = "";
        this.toggleMode = false;
        this.toggleActiveState = false;
        this.vanillaButtonRender = false;
        this.drawBorderedRectBackground = false;
        this.buttonId = -1;
        this.buttonName = "";
        this.playClick = true;
        this.textXOffset = 0;
        this.textYOffset = 0;
        this.setInsets(5, 5, 5, 5);
        this.displayString = buttonText;
    }
    
    public GuiButton(final int xPos, final int yPos, final String buttonText) {
        this(xPos, yPos);
        this.displayString = buttonText;
    }
    
    public GuiButton(final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        this(xPos, yPos, xSize, ySize);
        this.displayString = buttonText;
    }
    
    public GuiButton(final int buttonId, final String buttonText) {
        this(buttonText);
        this.buttonId = buttonId;
    }
    
    public GuiButton(final int buttonId, final int xPos, final int yPos, final String buttonText) {
        this(xPos, yPos, buttonText);
        this.buttonId = buttonId;
    }
    
    public GuiButton(final int buttonId, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText) {
        this(xPos, yPos, xSize, ySize, buttonText);
        this.buttonId = buttonId;
    }
    
    public GuiButton(final int buttonId) {
        this.buttonListener = null;
        this.trim = true;
        this.wrap = false;
        this.disabled = false;
        this.dropShadow = true;
        this.alignment = GuiAlign.CENTER;
        this.rotation = GuiAlign.TextRotation.NORMAL;
        this.backgroundBorderWidth = 1.0;
        this.displayString = "";
        this.toggleMode = false;
        this.toggleActiveState = false;
        this.vanillaButtonRender = false;
        this.drawBorderedRectBackground = false;
        this.buttonId = -1;
        this.buttonName = "";
        this.playClick = true;
        this.textXOffset = 0;
        this.textYOffset = 0;
        this.setInsets(5, 5, 5, 5);
        this.buttonId = buttonId;
    }
    
    public GuiButton(final int buttonId, final int xPos, final int yPos) {
        this(xPos, yPos);
        this.buttonId = buttonId;
    }
    
    public GuiButton(final int buttonId, final int xPos, final int yPos, final int xSize, final int ySize) {
        this(xPos, yPos, xSize, ySize);
        this.buttonId = buttonId;
    }
    
    public GuiButton setListener(final IButtonListener buttonListener) {
        this.buttonListener = buttonListener;
        return this;
    }
    
    public GuiButton setListener(final Runnable action) {
        return this.setListener((b, m) -> action.run());
    }
    
    public GuiButton setListener(final Function0<Unit> action) {
        return this.setListener((b, m) -> {
            final Object unused = action.apply();
        });
    }
    
    public boolean isDisabled() {
        return (this.disabledStateSupplier != null) ? this.disabledStateSupplier.get() : this.disabled;
    }
    
    public GuiButton setDisabled(final boolean disabled) {
        this.disabled = disabled;
        return this;
    }
    
    public GuiButton setDisabledStateSupplier(final Supplier<Boolean> disabledStateSupplier) {
        this.disabledStateSupplier = disabledStateSupplier;
        return this;
    }
    
    public GuiButton setButtonId(final int buttonId) {
        this.buttonId = buttonId;
        return this;
    }
    
    public GuiButton setButtonName(final String buttonName) {
        this.buttonName = buttonName;
        return this;
    }
    
    public GuiButton setText(final String displayString) {
        this.displayString = displayString;
        return this;
    }
    
    public GuiButton setDisplaySupplier(final Supplier<String> displayStringSupplier) {
        this.displayStringSupplier = displayStringSupplier;
        return this;
    }
    
    public String getDisplayString() {
        return (this.displayStringSupplier != null) ? this.displayStringSupplier.get() : this.displayString;
    }
    
    public GuiButton setAlignment(final GuiAlign alignment) {
        this.alignment = alignment;
        return this;
    }
    
    public GuiAlign getAlignment() {
        return this.alignment;
    }
    
    public GuiButton setTrim(final boolean trim) {
        this.trim = trim;
        if (trim) {
            this.wrap = false;
        }
        return this;
    }
    
    public GuiButton setWrap(final boolean wrap) {
        this.wrap = wrap;
        if (wrap) {
            this.trim = false;
        }
        return this;
    }
    
    public GuiButton setRotation(final GuiAlign.TextRotation rotation) {
        this.rotation = rotation;
        return this;
    }
    
    public GuiAlign.TextRotation getRotation() {
        return this.rotation;
    }
    
    public GuiButton setShadow(final boolean dropShadow) {
        this.dropShadow = dropShadow;
        return this;
    }
    
    public int getTextColour(final boolean hovered, final boolean disabled) {
        if (this.texColGetter != null) {
            return this.texColGetter.getColour(hovered, disabled);
        }
        if (disabled) {
            return 10526880;
        }
        return hovered ? 16777120 : 14737632;
    }
    
    public GuiButton setTextColGetter(final GuiColourProvider.HoverDisableColour<Integer> texColGetter) {
        this.texColGetter = texColGetter;
        return this;
    }
    
    public GuiButton setTextColour(final int colour, final int colourHover, final int colourDisabled) {
        this.setTextColGetter((hovering, disabled1) -> disabled1 ? colourDisabled : (hovering ? colourHover : colour));
        return this;
    }
    
    public GuiButton setTextColour(final int colour, final int colourHover) {
        if (this.texColGetter != null) {
            final int dis = this.texColGetter.getColour(false, true);
            this.setTextColGetter((hovering, disabled1) -> disabled1 ? dis : (hovering ? colourHover : colour));
        }
        this.setTextColGetter((hovering, disabled1) -> hovering ? colourHover : colour);
        return this;
    }
    
    public GuiButton setTextColour(final int colour) {
        if (this.texColGetter != null) {
            final int dis = this.texColGetter.getColour(false, true);
            final int hover = this.texColGetter.getColour(true, false);
            this.setTextColGetter((hovering, disabled1) -> disabled1 ? dis : (hovering ? hover : colour));
        }
        this.setTextColGetter((hovering, disabled1) -> colour);
        return this;
    }
    
    public GuiButton setVanillaButtonRender(final boolean vanillaButtonRender) {
        this.vanillaButtonRender = vanillaButtonRender;
        return this;
    }
    
    public GuiButton enableVanillaRender() {
        return this.setVanillaButtonRender(true);
    }
    
    public GuiButton disableVanillaRender() {
        return this.setVanillaButtonRender(false);
    }
    
    public GuiButton setDrawBorderedRectBackground(final boolean drawBorderedRectBackground) {
        this.drawBorderedRectBackground = drawBorderedRectBackground;
        return this;
    }
    
    public GuiButton setRectFillColourGetter(final GuiColourProvider.HoverDisableColour<Integer> rectBackColour) {
        this.rectFillColour = rectBackColour;
        this.setDrawBorderedRectBackground(true);
        return this;
    }
    
    public GuiButton setRectBorderColourGetter(final GuiColourProvider.HoverDisableColour<Integer> rectBorderColour) {
        this.rectBorderColour = rectBorderColour;
        this.setDrawBorderedRectBackground(true);
        return this;
    }
    
    public GuiButton setRectColours(final int fill, final int fillHover, final int fillDisabled, final int border, final int borderHover, final int borderDisabled) {
        this.setRectFillColourGetter((hovering, disabled1) -> disabled1 ? fillDisabled : (hovering ? fillHover : fill));
        this.setRectBorderColourGetter((hovering, disabled1) -> disabled1 ? borderDisabled : (hovering ? borderHover : border));
        this.setDrawBorderedRectBackground(true);
        return this;
    }
    
    public GuiButton setRectColours(final int fill, final int fillHover, final int border, final int borderHover) {
        this.setRectFillColourGetter((hovering, disabled1) -> hovering ? fillHover : fill);
        this.setRectBorderColourGetter((hovering, disabled1) -> hovering ? borderHover : border);
        this.setDrawBorderedRectBackground(true);
        return this;
    }
    
    public GuiButton setFillColours(final int fill, final int fillHover, final int fillDisabled) {
        this.setRectFillColourGetter((hovering, disabled1) -> disabled1 ? fillDisabled : (hovering ? fillHover : fill));
        this.setDrawBorderedRectBackground(true);
        return this;
    }
    
    public GuiButton setFillColours(final int fill, final int fillHover) {
        if (this.rectFillColour != null) {
            final int dis = this.rectFillColour.getColour(false, true);
            this.setRectFillColourGetter((hovering, disabled1) -> disabled1 ? dis : (hovering ? fillHover : fill));
        }
        this.setRectFillColourGetter((hovering, disabled1) -> hovering ? fillHover : fill);
        this.setDrawBorderedRectBackground(true);
        return this;
    }
    
    public GuiButton setFillColour(final int fill) {
        if (this.rectFillColour != null) {
            final int dis = this.rectFillColour.getColour(false, true);
            final int hover = this.rectFillColour.getColour(true, false);
            this.setRectFillColourGetter((hovering, disabled1) -> disabled1 ? dis : (hovering ? hover : fill));
        }
        this.setRectFillColourGetter((hovering, disabled1) -> fill);
        this.setDrawBorderedRectBackground(true);
        return this;
    }
    
    public GuiButton setBorderColours(final int border, final int borderHover, final int borderDisabled) {
        this.setRectBorderColourGetter((hovering, disabled1) -> disabled1 ? borderDisabled : (hovering ? borderHover : border));
        this.setDrawBorderedRectBackground(true);
        return this;
    }
    
    public GuiButton setBorderColours(final int border, final int borderHover) {
        if (this.rectBorderColour != null) {
            final int dis = this.rectBorderColour.getColour(false, true);
            this.setRectBorderColourGetter((hovering, disabled1) -> disabled1 ? dis : (hovering ? borderHover : border));
        }
        this.setRectBorderColourGetter((hovering, disabled1) -> hovering ? borderHover : border);
        this.setDrawBorderedRectBackground(true);
        return this;
    }
    
    public GuiButton setBorderColour(final int border) {
        if (this.rectBorderColour != null) {
            final int dis = this.rectBorderColour.getColour(false, true);
            final int hover = this.rectBorderColour.getColour(true, false);
            this.setRectBorderColourGetter((hovering, disabled1) -> disabled1 ? dis : (hovering ? hover : border));
        }
        this.setRectBorderColourGetter((hovering, disabled1) -> border);
        this.setDrawBorderedRectBackground(true);
        return this;
    }
    
    public GuiButton setBorderWidth(final double backgroundBorderWidth) {
        this.backgroundBorderWidth = backgroundBorderWidth;
        return this;
    }
    
    public int getFillColour(final boolean hover, final boolean disabled) {
        if (this.rectFillColour != null) {
            return this.rectFillColour.getColour(hover, disabled);
        }
        if (this.rectBorderColour != null) {
            return this.rectBorderColour.getColour(hover, disabled);
        }
        return 0;
    }
    
    public int getBorderColour(final boolean hover, final boolean disabled) {
        if (this.rectBorderColour != null) {
            return this.rectBorderColour.getColour(hover, disabled);
        }
        if (this.rectFillColour != null) {
            return this.rectFillColour.getColour(hover, disabled);
        }
        return 0;
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (super.mouseClicked(mouseX, mouseY, mouseButton)) {
            return true;
        }
        if (this.isMouseOver(mouseX, mouseY) && !this.isDisabled()) {
            this.onPressed(mouseX, mouseY, mouseButton);
            return true;
        }
        return false;
    }
    
    public void onPressed(final int mouseX, final int mouseY, final int mouseButton) {
        if (this.toggleMode) {
            this.toggleActiveState = !this.getToggleState();
        }
        if (this.playClick) {
            this.playClickSound();
        }
        if (this.buttonListener != null) {
            this.buttonListener.onClick(this, mouseButton);
        }
    }
    
    public void playClickSound() {
        this.mc.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, (!this.toggleMode || this.toggleActiveState) ? 1.0f : 0.9f));
    }
    
    public static void playGenericClick(final Minecraft mc) {
        mc.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
    }
    
    public GuiButton setClickEnabled(final boolean playClick) {
        this.playClick = playClick;
        return this;
    }
    
    public GuiButton setToggleMode(final boolean toggleMode) {
        this.toggleMode = toggleMode;
        return this;
    }
    
    public GuiButton setToggleState(final boolean toggleState) {
        this.toggleActiveState = toggleState;
        return this;
    }
    
    public boolean getToggleMode() {
        return this.toggleMode;
    }
    
    public GuiButton setToggleStateSupplier(final Supplier<Boolean> toggleStateSupplier) {
        this.toggleStateSupplier = toggleStateSupplier;
        return this;
    }
    
    public boolean getToggleState() {
        return (this.toggleStateSupplier != null) ? this.toggleStateSupplier.get() : this.toggleActiveState;
    }
    
    protected int getRenderState(final boolean hovered) {
        int i = 1;
        if (this.isDisabled()) {
            i = 0;
        }
        else if (hovered) {
            i = 2;
        }
        return i;
    }
    
    @Override
    public void renderElement(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        final boolean mouseOver = this.isMouseOver(mouseX, mouseY);
        if (this.drawBorderedRectBackground) {
            this.drawBorderedRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), this.backgroundBorderWidth, this.getFillColour(mouseOver || (this.toggleMode && this.getToggleState()), this.isDisabled()), this.getBorderColour(mouseOver || (this.toggleMode && this.getToggleState()), this.disabled));
        }
        if (this.vanillaButtonRender) {
            this.renderVanillaButton(mc, mouseX, mouseY);
        }
        super.renderElement(mc, mouseX, mouseY, partialTicks);
        final String displayString = this.getDisplayString();
        if (!displayString.isEmpty()) {
            final int colour = this.getTextColour(mouseOver, this.isDisabled());
            final int widthLimit = (this.rotation == GuiAlign.TextRotation.NORMAL || this.rotation == GuiAlign.TextRotation.ROT_180) ? this.getInsetRect().width : this.getInsetRect().height;
            int ySize = this.fontRenderer.field_78288_b;
            if (this.wrap && !this.trim) {
                ySize = this.fontRenderer.func_78267_b(displayString, widthLimit);
            }
            final boolean wrap = this.wrap && this.fontRenderer.func_78256_a(displayString) > widthLimit;
            int xPos = this.textXOffset + this.getInsetRect().x;
            int yPos = this.textYOffset + (this.getInsetRect().y + this.getInsetRect().height / 2 - ySize / 2);
            switch (this.rotation) {
                case NORMAL: {
                    this.drawCustomString(this.fontRenderer, displayString, (float)xPos, (float)yPos, widthLimit, colour, this.getAlignment(), this.getRotation(), wrap, this.trim, this.dropShadow);
                    break;
                }
                case ROT_CC: {
                    xPos = this.textXOffset + (this.getInsetRect().x + this.getInsetRect().width / 2 - ySize / 2);
                    yPos = this.textYOffset + this.getInsetRect().y;
                    this.drawCustomString(this.fontRenderer, displayString, (float)xPos, (float)yPos, widthLimit, colour, this.getAlignment(), this.getRotation(), wrap, this.trim, this.dropShadow);
                    break;
                }
                case ROT_C: {
                    xPos = this.textXOffset + (this.getInsetRect().x + this.getInsetRect().width / 2 - ySize / 2);
                    yPos = this.textYOffset + this.getInsetRect().y;
                    this.drawCustomString(this.fontRenderer, displayString, (float)(xPos + ySize), (float)yPos, widthLimit, colour, this.getAlignment(), this.getRotation(), wrap, this.trim, this.dropShadow);
                    break;
                }
                case ROT_180: {
                    this.drawCustomString(this.fontRenderer, displayString, (float)xPos, (float)yPos, widthLimit, colour, this.getAlignment(), this.getRotation(), wrap, this.trim, this.dropShadow);
                    break;
                }
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    protected void renderVanillaButton(final Minecraft mc, final int mouseX, final int mouseY) {
        this.bindTexture((this.textureSupplier != null) ? this.textureSupplier.get() : ((this.textureOverride != null) ? this.textureOverride : GuiButton.BUTTON_TEXTURES));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final boolean hovered = this.isMouseOver(mouseX, mouseY) || (this.toggleMode && this.getToggleState());
        final int texVIndex = this.getRenderState(hovered);
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        final int texHeight = Math.min(20, this.ySize());
        final int texPos = 46 + texVIndex * 20;
        this.drawTexturedModalRect(this.xPos(), this.yPos(), 0, texPos, this.xSize() % 2 + this.xSize() / 2, texHeight);
        this.drawTexturedModalRect(this.xSize() % 2 + this.xPos() + this.xSize() / 2, this.yPos(), 200 - this.xSize() / 2, texPos, this.xSize() / 2, texHeight);
        if (this.ySize() < 20) {
            this.drawTexturedModalRect(this.xPos(), this.yPos() + 3, 0, texPos + 20 - this.ySize() + 3, this.xSize() % 2 + this.xSize() / 2, this.ySize() - 3);
            this.drawTexturedModalRect(this.xSize() % 2 + this.xPos() + this.xSize() / 2, this.yPos() + 3, 200 - this.xSize() / 2, texPos + 20 - this.ySize() + 3, this.xSize() / 2, this.ySize() - 3);
        }
        else if (this.ySize() > 20) {
            for (int y = this.yPos() + 17; y + 15 < this.yPos() + this.ySize(); y += 15) {
                this.drawTexturedModalRect(this.xPos(), y, 0, texPos + 2, this.xSize() % 2 + this.xSize() / 2, 15);
                this.drawTexturedModalRect(this.xSize() % 2 + this.xPos() + this.xSize() / 2, y, 200 - this.xSize() / 2, texPos + 2, this.xSize() / 2, 15);
            }
            this.drawTexturedModalRect(this.xPos(), this.yPos() + this.ySize() - 15, 0, texPos + 5, this.xSize() % 2 + this.xSize() / 2, 15);
            this.drawTexturedModalRect(this.xSize() % 2 + this.xPos() + this.xSize() / 2, this.yPos() + this.ySize() - 15, 200 - this.xSize() / 2, texPos + 5, this.xSize() / 2, 15);
        }
    }
    
    public void setTextureOverride(final ResourceLocation textureOverride) {
        this.textureOverride = textureOverride;
    }
    
    public void setTextureSupplier(final Supplier<ResourceLocation> textureSupplier) {
        this.textureSupplier = textureSupplier;
    }
    
    static {
        GuiButton.BUTTON_TEXTURES = new ResourceLocation("textures/gui/widgets.png");
    }
}
