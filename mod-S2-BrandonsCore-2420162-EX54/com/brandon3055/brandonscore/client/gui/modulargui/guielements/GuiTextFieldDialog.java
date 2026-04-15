// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiEvent;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import java.util.function.Consumer;
import java.util.function.Predicate;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiButton;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventListener;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiPopUpDialogBase;

public class GuiTextFieldDialog extends GuiPopUpDialogBase<GuiTextFieldDialog> implements IGuiEventListener
{
    private String title;
    public int titleColour;
    public GuiTextField textField;
    public GuiButton okButton;
    protected int maxLength;
    protected String defaultText;
    protected Predicate<String> validator;
    protected Consumer<String> changeCallBack;
    protected Consumer<String> confirmCallBack;
    protected IGuiEventListener listener;
    
    public GuiTextFieldDialog(final MGuiElementBase parent) {
        super(parent);
        this.title = "";
        this.titleColour = 16777215;
        this.maxLength = 64;
        this.defaultText = "";
        this.validator = null;
        this.setSize(200, 20);
    }
    
    public GuiTextFieldDialog(final MGuiElementBase parent, final String title) {
        super(parent);
        this.title = "";
        this.titleColour = 16777215;
        this.maxLength = 64;
        this.defaultText = "";
        this.validator = null;
        this.title = title;
        this.setSize(200, 40);
        this.setDragBar(15);
        this.setInsets(18, 3, 3, 3);
    }
    
    public GuiTextFieldDialog(final int xPos, final int yPos, final MGuiElementBase parent) {
        super(xPos, yPos, parent);
        this.title = "";
        this.titleColour = 16777215;
        this.maxLength = 64;
        this.defaultText = "";
        this.validator = null;
        this.setSize(200, 20);
    }
    
    public GuiTextFieldDialog(final int xPos, final int yPos, final int xSize, final int ySize, final MGuiElementBase parent) {
        super(xPos, yPos, xSize, ySize, parent);
        this.title = "";
        this.titleColour = 16777215;
        this.maxLength = 64;
        this.defaultText = "";
        this.validator = null;
        this.setSize(200, 20);
    }
    
    @Override
    public void addChildElements() {
        this.addChild(this.textField = new GuiTextField().setPosAndSize(this.getInsetRect()).setXSize(this.getInsetRect().width - 20).setListener(this));
        this.textField.setMaxStringLength(this.maxLength);
        this.textField.setText(this.defaultText);
        if (this.validator != null) {
            this.textField.setValidator(this.validator);
        }
        this.addChild(this.okButton = new GuiButton(this.textField.maxXPos(), this.textField.yPos(), 20, this.textField.ySize(), I18n.func_135052_a("generic.ok.txt", new Object[0])).setTrim(false).setFillColour(-16777216).setBorderColours(-11184811, -8947849));
        this.okButton.setListener(() -> {
            if (this.confirmCallBack != null) {
                this.confirmCallBack.accept(this.textField.getText());
            }
            if (this.listener != null) {
                this.listener.onMGuiEvent(new GuiEvent.TextFieldEvent(this.textField, this.textField.getText(), false, true), this.textField);
            }
            this.close();
            return;
        });
        super.addChildElements();
    }
    
    @Override
    public void onMGuiEvent(final GuiEvent event, final MGuiElementBase eventElement) {
        if (event.isTextFiled()) {
            if (this.listener != null) {
                this.listener.onMGuiEvent(event, eventElement);
            }
            if (event.asTextField().textChanged() && this.changeCallBack != null) {
                this.changeCallBack.accept(this.textField.getText());
            }
            else if (event.asTextField().textEnterPressed() && this.confirmCallBack != null) {
                this.confirmCallBack.accept(this.textField.getText());
            }
            if (event.asTextField().textEnterPressed()) {
                this.close();
            }
        }
    }
    
    public GuiTextFieldDialog setValidator(final Predicate<String> validator) {
        this.validator = validator;
        if (this.textField != null) {
            this.textField.setValidator(validator);
        }
        return this;
    }
    
    public GuiTextFieldDialog setText(final String text) {
        this.defaultText = text;
        if (this.textField != null) {
            this.textField.setText(text);
        }
        return this;
    }
    
    public GuiTextFieldDialog addTextChangeCallback(final Consumer<String> changeCallBack) {
        this.changeCallBack = changeCallBack;
        return this;
    }
    
    public GuiTextFieldDialog addTextConfirmCallback(final Consumer<String> confirmCallBack) {
        this.confirmCallBack = confirmCallBack;
        return this;
    }
    
    public GuiTextFieldDialog setListener(final IGuiEventListener listener) {
        this.listener = listener;
        return this;
    }
    
    public GuiTextFieldDialog setMaxLength(final int maxLength) {
        this.maxLength = maxLength;
        if (this.textField != null) {
            this.textField.setMaxStringLength(maxLength);
        }
        return this;
    }
    
    public GuiTextFieldDialog setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public GuiTextFieldDialog setTitleColour(final int titleColour) {
        this.titleColour = titleColour;
        return this;
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
        if (!this.title.isEmpty()) {
            this.drawString(this.fontRenderer, this.title, (float)(this.xPos() + 4), (float)(this.yPos() + 6), this.titleColour);
        }
    }
}
