// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiEvent;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.Utils;
import codechicken.lib.colour.ColourARGB;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import java.util.function.Consumer;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiSlideControl;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiButton;
import codechicken.lib.colour.Colour;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventListener;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiPopUpDialogBase;

public class GuiPickColourDialog extends GuiPopUpDialogBase<GuiPickColourDialog> implements IGuiEventListener
{
    public Colour colour;
    public GuiButton cancelButton;
    public GuiButton selectButton;
    public GuiTextField hexField;
    public GuiSlideControl redSlider;
    public GuiSlideControl greenSlider;
    public GuiSlideControl blueSlider;
    public GuiSlideControl alphaSlider;
    public IGuiEventListener listener;
    private boolean cancelEnabled;
    private boolean includeAlpha;
    private Consumer<Colour> colourChangeListener;
    private Consumer<Colour> colourSelectListener;
    
    public GuiPickColourDialog(final MGuiElementBase parent) {
        super(parent);
        this.colour = (Colour)new ColourARGB(-1);
        this.cancelEnabled = false;
        this.includeAlpha = true;
        this.colourChangeListener = null;
        this.colourSelectListener = null;
        this.setSize(80, 80);
        this.setDragBar(80);
        if (parent instanceof IGuiEventListener) {
            this.listener = (IGuiEventListener)parent;
        }
    }
    
    public GuiPickColourDialog(final int xPos, final int yPos, final MGuiElementBase parent) {
        super(xPos, yPos, parent);
        this.colour = (Colour)new ColourARGB(-1);
        this.cancelEnabled = false;
        this.includeAlpha = true;
        this.colourChangeListener = null;
        this.colourSelectListener = null;
        this.setSize(80, 80);
        this.setDragBar(80);
        if (parent instanceof IGuiEventListener) {
            this.listener = (IGuiEventListener)parent;
        }
    }
    
    @Override
    public void addChildElements() {
        if (!this.includeAlpha) {
            this.colour.a = -1;
        }
        final int xPos = this.xPos();
        final int yPos = this.yPos();
        final int xSize = this.xSize();
        final int ySize = this.ySize();
        this.addChild(this.hexField = new GuiTextField(xPos + 4, yPos + 4, xSize - 8, 12).setText(Integer.toHexString(this.includeAlpha ? this.colour.argb() : this.colour.rgb())).setListener(this));
        this.hexField.setMaxStringLength(this.includeAlpha ? 8 : 6);
        this.hexField.setValidator(input -> {
            try {
                Utils.parseHex(input);
                return true;
            }
            catch (final Exception e) {
                return false;
            }
        });
        this.addChild(this.redSlider = new GuiSlideControl(xPos + 4, this.hexField.yPos() + 14, xSize - 8, 8));
        this.redSlider.setSliderElement(new GuiBorderedRect().setColours(-65536, -16777216).setBorderWidth(0.5));
        this.redSlider.updatePos((this.colour.r & 0xFF) / 255.0, false);
        this.redSlider.setBarStyleBackground(-16777216).setSliderSize(3);
        this.addChild(this.greenSlider = new GuiSlideControl(xPos + 4, this.redSlider.yPos() + 10, xSize - 8, 8));
        this.greenSlider.setSliderElement(new GuiBorderedRect().setColours(-16711936, -16777216).setBorderWidth(0.5));
        this.greenSlider.updatePos((this.colour.g & 0xFF) / 255.0, false);
        this.greenSlider.setBarStyleBackground(-16777216).setSliderSize(3);
        this.addChild(this.blueSlider = new GuiSlideControl(xPos + 4, this.greenSlider.yPos() + 10, xSize - 8, 8));
        this.blueSlider.setSliderElement(new GuiBorderedRect().setColours(-16776961, -16777216).setBorderWidth(0.5));
        this.blueSlider.updatePos((this.colour.b & 0xFF) / 255.0, false);
        this.blueSlider.setBarStyleBackground(-16777216).setSliderSize(3);
        if (this.includeAlpha) {
            this.addChild(this.alphaSlider = new GuiSlideControl(xPos + 4, this.blueSlider.yPos() + 10, xSize - 8, 8));
            this.alphaSlider.setSliderElement(new GuiBorderedRect().setColours(-1, -16777216).setBorderWidth(0.5));
            this.alphaSlider.updatePos((this.colour.a & 0xFF) / 255.0, false);
            this.alphaSlider.setBarStyleBackground(-16777216).setSliderSize(3);
        }
        this.addChild(this.selectButton = new GuiButton(xPos + 4, yPos + ySize - 14, this.cancelEnabled ? (xSize / 2 - 5) : (xSize - 8), 10, I18n.func_135052_a("generic.ok.txt", new Object[0])));
        this.selectButton.setListener(() -> {
            if (this.listener != null) {
                this.listener.onMGuiEvent(new GuiEvent.ColourEvent(this, this.getColourARGB(), false, false), this);
            }
            if (this.colourSelectListener != null) {
                this.colourSelectListener.accept(this.colour.copy());
            }
            this.close();
            return;
        });
        this.addChild(this.cancelButton = new GuiButton(this.selectButton.xPos() + this.selectButton.xSize() + 2, yPos + ySize - 14, xSize / 2 - 5, 10, I18n.func_135052_a("gui.back", new Object[0])));
        this.cancelButton.setListener(() -> {
            if (this.listener != null) {
                this.listener.onMGuiEvent(new GuiEvent.ColourEvent(this, this.getColourARGB(), true, false), this);
            }
            this.close();
            return;
        });
        this.selectButton.setFillColour(-16777216).setBorderColours(-11184811, -8947849);
        this.cancelButton.setFillColour(-16777216).setBorderColours(-11184811, -8947849);
        this.cancelButton.setEnabled(this.cancelEnabled);
        super.addChildElements();
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.drawBorderedRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), 1.0, -1, -16777216);
        this.drawBorderedRect(this.xPos() + 4, this.yPos() + this.ySize() - 22, this.xSize() - 8, 6.0, 0.5, this.includeAlpha ? this.colour.argb() : MGuiElementBase.mixColours(-16777216, this.colour.argb()), -16777216);
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public void onMGuiEvent(final GuiEvent event, final MGuiElementBase eventElement) {
        boolean colourChanged = false;
        if (eventElement == this.redSlider) {
            this.colour.r = (byte)(this.redSlider.getPosition() * 255.0);
            this.hexField.setText(Integer.toHexString(this.includeAlpha ? this.colour.argb() : this.colour.rgb()));
            colourChanged = true;
        }
        else if (eventElement == this.greenSlider) {
            this.colour.g = (byte)(this.greenSlider.getPosition() * 255.0);
            this.hexField.setText(Integer.toHexString(this.includeAlpha ? this.colour.argb() : this.colour.rgb()));
            colourChanged = true;
        }
        else if (eventElement == this.blueSlider) {
            this.colour.b = (byte)(this.blueSlider.getPosition() * 255.0);
            this.hexField.setText(Integer.toHexString(this.includeAlpha ? this.colour.argb() : this.colour.rgb()));
            colourChanged = true;
        }
        else if (eventElement == this.alphaSlider) {
            this.colour.a = (byte)(this.alphaSlider.getPosition() * 255.0);
            this.hexField.setText(Integer.toHexString(this.includeAlpha ? this.colour.argb() : this.colour.rgb()));
            colourChanged = true;
        }
        else if (eventElement == this.hexField) {
            try {
                final int pos = this.hexField.getCursorPosition();
                this.colour.set(Utils.parseHex(this.hexField.getText()));
                this.redSlider.updateRawPos((this.colour.r & 0xFF) / 255.0);
                this.greenSlider.updateRawPos((this.colour.g & 0xFF) / 255.0);
                this.blueSlider.updateRawPos((this.colour.b & 0xFF) / 255.0);
                if (!this.includeAlpha) {
                    this.colour.a = -1;
                }
                else {
                    this.alphaSlider.updateRawPos((this.colour.a & 0xFF) / 255.0);
                }
                this.hexField.setCursorPosition(pos);
                colourChanged = true;
            }
            catch (final Exception ex) {}
        }
        if (colourChanged && this.colourChangeListener != null) {
            this.colourChangeListener.accept(this.colour.copy());
        }
    }
    
    public GuiPickColourDialog setListener(final IGuiEventListener listener) {
        this.listener = listener;
        return this;
    }
    
    public GuiPickColourDialog setColourChangeListener(final Consumer<Integer> colourChangeListener) {
        this.colourChangeListener = (c -> colourChangeListener.accept(c.argb()));
        this.setCancelEnabled(false);
        return this;
    }
    
    public GuiPickColourDialog setCCColourChangeListener(final Consumer<Colour> colourChangeListener) {
        this.colourChangeListener = colourChangeListener;
        this.setCancelEnabled(false);
        return this;
    }
    
    public GuiPickColourDialog setColourSelectListener(final Consumer<Integer> colourSelectListener) {
        this.colourSelectListener = (c -> colourSelectListener.accept(c.argb()));
        return this;
    }
    
    public GuiPickColourDialog setCCColourSelectListener(final Consumer<Colour> colourSelectListener) {
        this.colourSelectListener = colourSelectListener;
        return this;
    }
    
    public GuiPickColourDialog setCancelEnabled(final boolean cancelEnabled) {
        this.cancelEnabled = cancelEnabled;
        if (this.cancelButton != null) {
            this.cancelButton.setEnabled(cancelEnabled);
        }
        return this;
    }
    
    public GuiPickColourDialog setColour(final int colour) {
        this.colour = (Colour)new ColourARGB(colour);
        return this;
    }
    
    public GuiPickColourDialog setColour(final Colour colour) {
        this.colour = colour;
        if (colour == null) {
            this.colour = (Colour)new ColourARGB(-1);
        }
        return this;
    }
    
    public Colour getColour() {
        return this.colour;
    }
    
    public int getColourARGB() {
        return this.colour.argb();
    }
    
    public GuiPickColourDialog setIncludeAlpha(final boolean includeAlpha) {
        this.includeAlpha = includeAlpha;
        this.setYSize(includeAlpha ? 80 : 70);
        this.setDragBar(this.ySize());
        return this;
    }
}
