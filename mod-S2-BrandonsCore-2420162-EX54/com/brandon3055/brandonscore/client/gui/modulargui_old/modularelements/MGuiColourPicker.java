// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.Utils;
import javax.annotation.Nullable;
import com.google.common.base.Predicate;
import codechicken.lib.colour.ColourARGB;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import codechicken.lib.colour.Colour;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;

public class MGuiColourPicker extends MGuiPopUpDialog implements IMGuiListener
{
    public MGuiButton cancelButton;
    public MGuiButton selectButton;
    public MGuiTextField hexField;
    public MGuiSlider redSlider;
    public MGuiSlider greenSlider;
    public MGuiSlider blueSlider;
    public MGuiSlider alphaSlider;
    private boolean includeAlpha;
    public IMGuiListener listener;
    public Colour colour;
    
    public MGuiColourPicker(final IModularGui modularGui, final int xPos, final int yPos, final MGuiElementBase parent) {
        super(modularGui, xPos, yPos, parent);
        this.includeAlpha = true;
        this.colour = (Colour)new ColourARGB(-1);
        this.xSize = 80;
        this.ySize = 80;
        this.dragZoneSize = 3;
        if (parent instanceof IMGuiListener) {
            this.listener = (IMGuiListener)parent;
        }
    }
    
    @Override
    public void initElement() {
        if (!this.includeAlpha) {
            this.colour.a = -1;
        }
        this.addChild(this.hexField = new MGuiTextField(this.modularGui, this.xPos + 4, this.yPos + 4, this.xSize - 8, 12, this.fontRenderer).setText(Integer.toHexString(this.includeAlpha ? this.colour.argb() : this.colour.rgb())).setListener(this));
        this.hexField.setMaxStringLength(this.includeAlpha ? 8 : 6);
        this.hexField.setValidator((Predicate<String>)new Predicate<String>() {
            public boolean apply(@Nullable final String input) {
                try {
                    Utils.parseHex(input);
                    return true;
                }
                catch (final Exception e) {
                    return false;
                }
            }
        });
        this.addChild(this.redSlider = new MGuiSlider(this.modularGui, this.xPos + 4, this.hexField.yPos + 14, this.xSize - 8, 8).setListener(this).setBarSize(3.0));
        this.redSlider.horizontal = true;
        this.redSlider.setPos((this.colour.r & 0xFF) / 255.0);
        this.redSlider.sliderColour = -65536;
        this.addChild(this.greenSlider = new MGuiSlider(this.modularGui, this.xPos + 4, this.redSlider.yPos + 10, this.xSize - 8, 8).setListener(this).setBarSize(3.0));
        this.greenSlider.horizontal = true;
        this.greenSlider.setPos((this.colour.g & 0xFF) / 255.0);
        this.greenSlider.sliderColour = -16711936;
        this.addChild(this.blueSlider = new MGuiSlider(this.modularGui, this.xPos + 4, this.greenSlider.yPos + 10, this.xSize - 8, 8).setListener(this).setBarSize(3.0));
        this.blueSlider.horizontal = true;
        this.blueSlider.setPos((this.colour.b & 0xFF) / 255.0);
        this.blueSlider.sliderColour = -16776961;
        if (this.includeAlpha) {
            this.addChild(this.alphaSlider = new MGuiSlider(this.modularGui, this.xPos + 4, this.blueSlider.yPos + 10, this.xSize - 8, 8).setListener(this).setBarSize(3.0));
            this.alphaSlider.horizontal = true;
            this.alphaSlider.setPos((this.colour.a & 0xFF) / 255.0);
            this.alphaSlider.sliderColour = -1;
        }
        this.addChild(this.selectButton = new MGuiButtonSolid(this.modularGui, this.xPos + 4, this.yPos + this.ySize - 14, this.xSize / 2 - 5, 10, I18n.func_135052_a("generic.ok.txt", new Object[0])).setListener(this));
        this.addChild(this.cancelButton = new MGuiButtonSolid(this.modularGui, this.selectButton.xPos + this.selectButton.xSize + 2, this.yPos + this.ySize - 14, this.xSize / 2 - 5, 10, I18n.func_135052_a("gui.back", new Object[0])).setListener(this));
        super.initElement();
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.drawBorderedRect(this.xPos, this.yPos, this.xSize, this.ySize, 1.0, -1, -16777216);
        this.drawBorderedRect(this.xPos + 4, this.yPos + this.ySize - 22, this.xSize - 8, 6.0, 0.5, this.includeAlpha ? this.colour.argb() : MGuiElementBase.mixColours(-16777216, this.colour.argb()), -16777216);
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement == this.redSlider) {
            this.colour.r = (byte)(this.redSlider.getPos() * 255.0);
            this.hexField.setText(Integer.toHexString(this.includeAlpha ? this.colour.argb() : this.colour.rgb()));
        }
        else if (eventElement == this.greenSlider) {
            this.colour.g = (byte)(this.greenSlider.getPos() * 255.0);
            this.hexField.setText(Integer.toHexString(this.includeAlpha ? this.colour.argb() : this.colour.rgb()));
        }
        else if (eventElement == this.blueSlider) {
            this.colour.b = (byte)(this.blueSlider.getPos() * 255.0);
            this.hexField.setText(Integer.toHexString(this.includeAlpha ? this.colour.argb() : this.colour.rgb()));
        }
        else if (eventElement == this.alphaSlider) {
            this.colour.a = (byte)(this.alphaSlider.getPos() * 255.0);
            this.hexField.setText(Integer.toHexString(this.includeAlpha ? this.colour.argb() : this.colour.rgb()));
        }
        else if (eventElement == this.hexField) {
            try {
                final int pos = this.hexField.getCursorPosition();
                this.colour.set(Utils.parseHex(this.hexField.getText()));
                this.redSlider.setPos((this.colour.r & 0xFF) / 255.0);
                this.greenSlider.setPos((this.colour.g & 0xFF) / 255.0);
                this.blueSlider.setPos((this.colour.b & 0xFF) / 255.0);
                this.alphaSlider.setPos((this.colour.a & 0xFF) / 255.0);
                if (!this.includeAlpha) {
                    this.colour.a = -1;
                }
                this.hexField.setCursorPosition(pos);
            }
            catch (final Exception ex) {}
        }
        else if (eventElement == this.cancelButton) {
            if (this.listener != null) {
                this.listener.onMGuiEvent("COLOUR_PICK_CANCELED", this);
            }
            this.close();
        }
        else if (eventElement == this.selectButton) {
            if (this.listener != null) {
                this.listener.onMGuiEvent("COLOUR_PICKED", this);
            }
            this.close();
        }
    }
    
    public MGuiColourPicker setListener(final IMGuiListener listener) {
        this.listener = listener;
        return this;
    }
    
    public void setColour(final int colour) {
        this.colour = (Colour)new ColourARGB(colour);
    }
    
    public void setColour(final Colour colour) {
        this.colour = colour;
    }
    
    public Colour getColour() {
        return this.colour;
    }
    
    public int getColourARGB() {
        return this.colour.argb();
    }
    
    public MGuiColourPicker setIncludeAlpha(final boolean includeAlpha) {
        this.includeAlpha = includeAlpha;
        this.ySize = 70;
        return this;
    }
}
