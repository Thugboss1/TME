// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;

public class MGuiPopupTextField extends MGuiPopUpDialog implements IMGuiListener
{
    public MGuiTextField textField;
    public MGuiButton okButton;
    
    public MGuiPopupTextField(final IModularGui modularGui, final MGuiElementBase parent) {
        super(modularGui, parent);
        this.initElement();
    }
    
    public MGuiPopupTextField(final IModularGui modularGui, final int xPos, final int yPos, final MGuiElementBase parent) {
        super(modularGui, xPos, yPos, parent);
        this.xSize = 100;
        this.ySize = 20;
        this.initElement();
    }
    
    public MGuiPopupTextField(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize, final MGuiElementBase parent) {
        super(modularGui, xPos, yPos, xSize, ySize, parent);
        this.initElement();
    }
    
    @Override
    public void initElement() {
        this.addChild(this.textField = new MGuiTextField(this.modularGui, this.xPos, this.yPos, this.xSize - 20, this.ySize, this.modularGui.getMinecraft().field_71466_p).setListener(this));
        this.addChild(this.okButton = new MGuiButton(this.modularGui, this.xPos + this.textField.xSize, this.yPos, 20, this.ySize, "OK").setListener(this));
        super.initElement();
    }
    
    @Override
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement == this.okButton && this.parent instanceof IMGuiListener) {
            ((IMGuiListener)this.parent).onMGuiEvent(this.textField.getText(), this);
            this.close();
        }
    }
}
