// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui.component.impl;

import io.github.phantamanta44.libnine.util.helper.InputUtils;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import io.github.phantamanta44.libnine.util.render.GuiUtils;
import javax.annotation.Nullable;
import java.util.function.Consumer;
import java.util.function.Predicate;
import io.github.phantamanta44.libnine.util.render.TextureRegion;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;

public class GuiComponentTextInput extends GuiComponent
{
    private final int boxLength;
    private final int textLength;
    private final TextureRegion btnTex;
    private final TextureRegion btnTexHover;
    private final TextureRegion btnTextDisabled;
    private final int validColour;
    private final int invalidColour;
    private final Predicate<String> validator;
    private final Consumer<String> callback;
    private boolean focused;
    private boolean valid;
    private String value;
    @Nullable
    private final String tooltipKey;
    
    public GuiComponentTextInput(final int x, final int y, final int boxLength, final int textLength, final TextureRegion btnTex, final TextureRegion btnTexHover, final TextureRegion btnTexDisabled, final int validColour, final int invalidColour, final Predicate<String> validator, final Consumer<String> callback, final String initialValue, @Nullable final String tooltipKey) {
        super(x, y, boxLength + 9 + GuiUtils.getFontHeight(), GuiUtils.getFontHeight() + 4);
        this.boxLength = boxLength;
        this.textLength = textLength;
        this.btnTex = btnTex;
        this.btnTexHover = btnTexHover;
        this.btnTextDisabled = btnTexDisabled;
        this.validColour = validColour;
        this.invalidColour = invalidColour;
        this.validator = validator;
        this.callback = callback;
        this.focused = false;
        this.value = initialValue;
        this.tooltipKey = tooltipKey;
        this.updateValidity();
    }
    
    public GuiComponentTextInput(final int x, final int y, final int boxLength, final int textLength, final TextureRegion btnTex, final TextureRegion btnTexHover, final TextureRegion btnTexDisabled, final int validColour, final int invalidColour, final Predicate<String> validator, final Consumer<String> callback, final String initial) {
        this(x, y, boxLength, textLength, btnTex, btnTexHover, btnTexDisabled, validColour, invalidColour, validator, callback, initial, null);
    }
    
    public GuiComponentTextInput(final int x, final int y, final int boxLength, final int textLength, final TextureRegion btnTex, final TextureRegion btnTexHover, final TextureRegion btnTexDisabled, final int validColour, final int invalidColour, final Predicate<String> validator, final Consumer<String> callback) {
        this(x, y, boxLength, textLength, btnTex, btnTexHover, btnTexDisabled, validColour, invalidColour, validator, callback, "");
    }
    
    public void setValue(final String value) {
        this.value = value.substring(0, Math.min(value.length(), this.textLength));
        this.updateValidity();
    }
    
    private void updateValidity() {
        this.valid = this.validator.test(this.value);
    }
    
    private boolean isMouseOverButton(final int mX, final int mY) {
        return GuiUtils.isMouseOver(this.x + this.boxLength + 5, this.y, GuiUtils.getFontHeight() + 4, GuiUtils.getFontHeight() + 4, mX, mY);
    }
    
    private boolean isMouseOverBox(final int mX, final int mY) {
        return GuiUtils.isMouseOver(this.x, this.y, this.boxLength + 4, GuiUtils.getFontHeight() + 4, mX, mY);
    }
    
    public boolean isFocused() {
        return this.focused;
    }
    
    @Override
    public void render(final float partialTicks, final int mX, final int mY, final boolean mouseOver) {
        (this.valid ? (this.isMouseOverButton(mX, mY) ? this.btnTexHover : this.btnTex) : this.btnTextDisabled).draw(this.x + this.boxLength + 5, this.y, 13, 13);
        final int colour = this.valid ? this.validColour : this.invalidColour;
        this.drawString(this.value, this.x + 2, this.y + 3, colour);
        if (this.focused && System.currentTimeMillis() % 1000L < 500L) {
            GuiUtils.drawRect(this.x + GuiUtils.getStringWidth(this.value) + 2, this.y + 2, 1, GuiUtils.getFontHeight(), colour | 0xFF000000);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void renderTooltip(final float partialTicks, final int mX, final int mY) {
        if (this.tooltipKey != null && this.isMouseOverBox(mX, mY)) {
            this.drawTooltip(I18n.func_135052_a(this.tooltipKey, new Object[0]), mX, mY);
        }
    }
    
    @Override
    public boolean onClick(final int mX, final int mY, final int button, final boolean mouseOver) {
        if (mouseOver) {
            if (this.isMouseOverBox(mX, mY)) {
                if (button == 1) {
                    this.value = "";
                }
                this.focused = true;
            }
            else {
                this.focused = false;
                if (this.isMouseOverButton(mX, mY) && this.valid) {
                    playClickSound();
                    this.callback.accept(this.value);
                }
            }
            return true;
        }
        return this.focused = false;
    }
    
    @Override
    public boolean onKeyPress(final int keyCode, final char typed) {
        if (this.focused) {
            final int currentLength = this.value.length();
            if (currentLength < this.textLength && typed >= ' ' && typed < '\u007f') {
                this.value += typed;
                this.updateValidity();
            }
            else if (keyCode == 14 && !this.value.isEmpty()) {
                if (InputUtils.checkModsNonExclusive(InputUtils.ModKey.CTRL)) {
                    int endIndex = 0;
                    if (Character.isLetterOrDigit(this.value.charAt(currentLength - 1))) {
                        for (int i = currentLength - 2; i >= 0; --i) {
                            if (!Character.isLetterOrDigit(this.value.charAt(i))) {
                                endIndex = i;
                                break;
                            }
                        }
                    }
                    else {
                        for (int i = currentLength - 2; i >= 0; --i) {
                            if (Character.isLetterOrDigit(this.value.charAt(i))) {
                                endIndex = i;
                                break;
                            }
                        }
                    }
                    this.value = this.value.substring(0, endIndex + 1);
                }
                else {
                    this.value = this.value.substring(0, currentLength - 1);
                }
                this.updateValidity();
            }
            else if (keyCode == 28 || keyCode == 156) {
                this.updateValidity();
                if (this.valid) {
                    this.callback.accept(this.value);
                }
            }
            else if (keyCode == 1) {
                this.focused = false;
            }
            return true;
        }
        return false;
    }
}
