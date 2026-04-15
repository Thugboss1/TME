// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.Minecraft;

public class GuiCCButton extends GuiWidget
{
    public String text;
    public String actionCommand;
    private boolean isEnabled;
    public boolean visible;
    
    public GuiCCButton(final int x, final int y, final int width, final int height, final String text) {
        super(x, y, width, height);
        this.isEnabled = true;
        this.visible = true;
        this.text = text;
    }
    
    public void setText(final String s) {
        this.text = s;
    }
    
    public boolean isEnabled() {
        return this.isEnabled;
    }
    
    public void setEnabled(final boolean b) {
        this.isEnabled = b;
    }
    
    @Override
    public void mouseClicked(final int x, final int y, final int button) {
        if (this.isEnabled && this.pointInside(x, y) && this.actionCommand != null) {
            this.sendAction(this.actionCommand, button);
            Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
        }
    }
    
    @Override
    public void draw(final int mousex, final int mousey, final float frame) {
        if (!this.visible) {
            return;
        }
        this.drawButtonTex(mousex, mousey);
        if (this.text != null) {
            this.drawText(mousex, mousey);
        }
    }
    
    public void drawButtonTex(final int mousex, final int mousey) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.renderEngine.func_110577_a(GuiCCButton.guiTex);
        final int state = this.getButtonTex(mousex, mousey);
        this.func_73729_b(this.x, this.y, 0, 46 + state * 20, this.width / 2, this.height / 2);
        this.func_73729_b(this.x + this.width / 2, this.y, 200 - this.width / 2, 46 + state * 20, this.width / 2, this.height / 2);
        this.func_73729_b(this.x, this.y + this.height / 2, 0, 46 + state * 20 + 20 - this.height / 2, this.width / 2, this.height / 2);
        this.func_73729_b(this.x + this.width / 2, this.y + this.height / 2, 200 - this.width / 2, 46 + state * 20 + 20 - this.height / 2, this.width / 2, this.height / 2);
    }
    
    public int getButtonTex(final int mousex, final int mousey) {
        return this.isEnabled ? (this.pointInside(mousex, mousey) ? 2 : 1) : 0;
    }
    
    public void drawText(final int mousex, final int mousey) {
        this.func_73732_a(this.fontRenderer, this.text, this.x + this.width / 2, this.y + (this.height - 8) / 2, this.getTextColour(mousex, mousey));
    }
    
    public int getTextColour(final int mousex, final int mousey) {
        return this.isEnabled ? (this.pointInside(mousex, mousey) ? -96 : -2039584) : -6250336;
    }
    
    public GuiCCButton setActionCommand(final String string) {
        this.actionCommand = string;
        return this;
    }
}
