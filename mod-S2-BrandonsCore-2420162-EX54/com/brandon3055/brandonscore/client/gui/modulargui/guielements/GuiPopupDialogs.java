// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiAlign;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IButtonListener;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiButton;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiPopUpDialogBase;

public class GuiPopupDialogs extends GuiPopUpDialogBase<GuiPopupDialogs>
{
    public GuiButton yesButton;
    public GuiButton noButton;
    public GuiButton okButton;
    public GuiButton cancelButton;
    
    public GuiPopupDialogs(final MGuiElementBase parent) {
        super(parent);
    }
    
    public GuiPopupDialogs setYesListener(final IButtonListener yesListener) {
        if (this.yesButton != null) {
            this.yesButton.setListener(yesListener);
        }
        return this;
    }
    
    public GuiPopupDialogs setNoListener(final IButtonListener noListener) {
        if (this.noButton != null) {
            this.noButton.setListener(noListener);
        }
        return this;
    }
    
    public GuiPopupDialogs setOkListener(final IButtonListener okListener) {
        if (this.okButton != null) {
            this.okButton.setListener(okListener);
        }
        return this;
    }
    
    public GuiPopupDialogs setCancelListener(final IButtonListener cancelListener) {
        if (this.cancelButton != null) {
            this.cancelButton.setListener(cancelListener);
        }
        return this;
    }
    
    public static GuiPopupDialogs createDialog(final MGuiElementBase parent, final DialogType type, final String message, final String title, final int xSize, final MGuiElementBase background, final boolean vanillaButtons, final int buttonFill, final int buttonFillHover, final int buttonBorder, final int buttonBorderHover) {
        final GuiPopupDialogs dialog = new GuiPopupDialogs(parent);
        dialog.setPreDrawCallback((minecraft, mouseX, mouseY, partialTicks, mouseOver) -> GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f));
        dialog.setXSize(xSize);
        dialog.setDragBar(12);
        dialog.addChild(background);
        final boolean hasTitle = title != null && !title.isEmpty();
        if (hasTitle) {
            dialog.addChild(new GuiLabel(TextFormatting.UNDERLINE + title).setSize(dialog.xSize() - 10, 10).setRelPos(5, 4).setTextColour(0).setShadow(false).setAlignment(GuiAlign.LEFT));
        }
        final GuiLabel messageLabel = new GuiLabel(message).setWrap(true).setHeightForText(dialog.xSize() - 10).setPos(5, hasTitle ? 20 : 4);
        messageLabel.setTextColour(0).setShadow(false);
        dialog.addChild(messageLabel);
        dialog.setYSize(messageLabel.ySize() + (hasTitle ? 20 : 4) + 25);
        background.setSize(dialog);
        final int buttonWidth = (dialog.xSize() - 10 - type.buttons) / (type.buttons + 1);
        int buttonX = dialog.xSize() / 2 - ((type.buttons + 1) * buttonWidth + type.buttons) / 2;
        if (type.yes) {
            final GuiButton button = new GuiButton(I18n.func_135052_a("generic.yes.txt", new Object[0])).setSize(buttonWidth, 14).setPos(buttonX, messageLabel.maxYPos() + 5);
            if (vanillaButtons) {
                button.setVanillaButtonRender(true);
            }
            else {
                button.setRectColours(buttonFill, buttonFillHover, buttonBorder, buttonBorderHover);
            }
            buttonX += buttonWidth + 1;
            dialog.addChild(dialog.yesButton = button);
        }
        if (type.no) {
            final GuiButton button = new GuiButton(I18n.func_135052_a("generic.no.txt", new Object[0])).setSize(buttonWidth, 14).setPos(buttonX, messageLabel.maxYPos() + 5);
            if (vanillaButtons) {
                button.setVanillaButtonRender(true);
            }
            else {
                button.setRectColours(buttonFill, buttonFillHover, buttonBorder, buttonBorderHover);
            }
            buttonX += buttonWidth + 1;
            dialog.addChild(dialog.noButton = button);
        }
        if (type.ok) {
            final GuiButton button = new GuiButton(I18n.func_135052_a("generic.ok.txt", new Object[0])).setSize(buttonWidth, 14).setPos(buttonX, messageLabel.maxYPos() + 5);
            if (vanillaButtons) {
                button.setVanillaButtonRender(true);
            }
            else {
                button.setRectColours(buttonFill, buttonFillHover, buttonBorder, buttonBorderHover);
            }
            buttonX += buttonWidth + 1;
            dialog.addChild(dialog.okButton = button);
        }
        if (type.cancel) {
            final GuiButton button = new GuiButton(I18n.func_135052_a("generic.cancel.txt", new Object[0])).setSize(buttonWidth, 14).setPos(buttonX, messageLabel.maxYPos() + 5);
            if (vanillaButtons) {
                button.setVanillaButtonRender(true);
            }
            else {
                button.setRectColours(buttonFill, buttonFillHover, buttonBorder, buttonBorderHover);
            }
            buttonX += buttonWidth + 1;
            dialog.addChild(dialog.cancelButton = button);
        }
        dialog.setCloseOnCapturedClick(true);
        return dialog;
    }
    
    public static GuiPopupDialogs createDialog(final MGuiElementBase parent, final DialogType type, final String message, final String title, final int xSize, final int buttonFill, final int buttonFillHover, final int buttonBorder, final int buttonBorderHover) {
        return createDialog(parent, type, message, title, xSize, GuiTexture.newVanillaGuiTexture(0, 0), false, buttonFill, buttonFillHover, buttonBorder, buttonBorderHover);
    }
    
    public static GuiPopupDialogs createDialog(final MGuiElementBase parent, final DialogType type, final String message, final String title, final int xSize) {
        return createDialog(parent, type, message, title, xSize, GuiTexture.newVanillaGuiTexture(0, 0), true, 0, 0, 0, 0);
    }
    
    public static GuiPopupDialogs createDialog(final MGuiElementBase parent, final DialogType type, final String message, final int xSize) {
        return createDialog(parent, type, message, "", xSize, GuiTexture.newVanillaGuiTexture(0, 0), true, 0, 0, 0, 0);
    }
    
    public static GuiPopupDialogs createDialog(final MGuiElementBase parent, final DialogType type, final String message, final String title, final int buttonFill, final int buttonFillHover, final int buttonBorder, final int buttonBorderHover) {
        return createDialog(parent, type, message, title, 200, GuiTexture.newVanillaGuiTexture(0, 0), false, buttonFill, buttonFillHover, buttonBorder, buttonBorderHover);
    }
    
    public static GuiPopupDialogs createDialog(final MGuiElementBase parent, final DialogType type, final String message, final String title) {
        return createDialog(parent, type, message, title, 200, GuiTexture.newVanillaGuiTexture(0, 0), true, 0, 0, 0, 0);
    }
    
    public static GuiPopupDialogs createDialog(final MGuiElementBase parent, final DialogType type, final String message) {
        return createDialog(parent, type, message, "", 200, GuiTexture.newVanillaGuiTexture(0, 0), true, 0, 0, 0, 0);
    }
    
    public enum DialogType
    {
        YES_NO_OPTION(true, true, false, false, 1), 
        YES_NO_CANCEL_OPTION(true, true, false, true, 2), 
        OK_CANCEL_OPTION(false, false, true, true, 1), 
        YES_OPTION(true, false, false, false, 0), 
        NO_OPTION(false, true, false, false, 0), 
        CANCEL_OPTION(false, false, false, true, 0), 
        OK_OPTION(false, false, true, false, 0);
        
        public final boolean yes;
        public final boolean no;
        public final boolean ok;
        public final boolean cancel;
        private int buttons;
        
        private DialogType(final boolean yes, final boolean no, final boolean ok, final boolean cancel, final int buttons) {
            this.yes = yes;
            this.no = no;
            this.ok = ok;
            this.cancel = cancel;
            this.buttons = buttons;
        }
    }
}
