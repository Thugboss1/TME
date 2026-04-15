// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui.elements;

import net.minecraft.client.Minecraft;

public class GuiButtonCheckbox extends GuiButtonState
{
    public GuiButtonCheckbox(final int buttonId, final int x, final int y, final String name, final boolean state) {
        super(buttonId, x, y, 8, 8, name, state, "immersiveengineering:textures/gui/hud_elements.png", 0, 128, -1);
    }
    
    @Override
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        super.func_191745_a(mc, mouseX, mouseY, partialTicks);
        if (this.field_146125_m && this.state) {
            this.func_73732_a(mc.field_71466_p, "\u2714", this.field_146128_h + this.field_146120_f / 2, this.field_146129_i - 2, this.field_146124_l ? (this.field_146123_n ? -557004 : 14737632) : 10526880);
        }
    }
}
