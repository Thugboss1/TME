// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import net.minecraft.util.math.Vec3d;
import com.creativemd.creativecore.common.gui.client.style.Style;
import net.minecraft.init.SoundEvents;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiTabStateButton extends GuiControl
{
    public String[] states;
    public int selected;
    
    public GuiTabStateButton(final String name, final int selected, final int x, final int y, final int height, final String... states) {
        super(name, x, y, GuiRenderHelper.instance.getStringWidth(String.join("", (CharSequence[])states)) + 5 * states.length - 5, height);
        this.selected = selected;
        this.states = states;
        this.marginWidth = 0;
    }
    
    public void setState(final int index) {
        if (this.selected == index) {
            return;
        }
        this.selected = index;
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
    
    public int getState() {
        return this.selected;
    }
    
    @Override
    public boolean mousePressed(final int posX, final int posY, final int button) {
        int x = 0;
        for (int i = 0; i < this.states.length; ++i) {
            final int buttonWidth = GuiRenderHelper.instance.getStringWidth(this.states[i]) + 4;
            if (posX >= this.posX + x && posX <= this.posX + x + buttonWidth) {
                this.setState(i);
                GuiControl.playSound(SoundEvents.field_187909_gi);
                return true;
            }
            x += buttonWidth + 1;
        }
        return false;
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        int posX = 0;
        final Vec3d pos = this.rotateMouseVec(this.getParent().getMousePos());
        for (int i = 0; i < this.states.length; ++i) {
            final int buttonWidth = helper.getStringWidth(this.states[i]) + 4;
            if (i > 0) {
                this.getStyle().getBorder(this).renderStyle(posX - 1, 0, helper, 1, height);
            }
            this.getStyle().getBackground(null).renderStyle(posX, 0, helper, buttonWidth, height);
            if (i == this.selected) {
                if (this.isMouseOver((int)pos.field_72450_a, (int)pos.field_72448_b) && pos.field_72450_a >= this.posX + posX && pos.field_72450_a <= this.posX + posX + buttonWidth) {
                    this.getStyle().getMouseOverBackground(this).renderStyle(posX, 0, helper, buttonWidth, height);
                }
            }
            else {
                this.getStyle().getDisableEffect(this).renderStyle(posX, 0, helper, buttonWidth, height);
            }
            helper.font.func_175063_a(this.states[i], (float)(i + posX + 2), 4.0f, -1);
            posX += buttonWidth + 1;
        }
    }
}
