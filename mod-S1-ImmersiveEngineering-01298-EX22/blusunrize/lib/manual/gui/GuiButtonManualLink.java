// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.lib.manual.gui;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import java.util.List;
import java.util.Collections;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;
import blusunrize.lib.manual.ManualInstance;
import net.minecraft.client.gui.GuiButton;

public class GuiButtonManualLink extends GuiButton
{
    public String localized;
    public ManualInstance.ManualLink link;
    GuiManual gui;
    
    public GuiButtonManualLink(final GuiManual gui, final int id, final int x, final int y, final int w, final int h, final ManualInstance.ManualLink link, final String localized) {
        super(id, x, y, w, h, "");
        this.gui = gui;
        this.link = link;
        this.localized = localized;
        if (gui.manual.improveReadability()) {
            this.localized = TextFormatting.BOLD + localized;
        }
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mx, final int my) {
        return super.func_146116_c(mc, mx, my);
    }
    
    public void func_191745_a(final Minecraft mc, final int mx, final int my, final float partialTicks) {
        this.field_146123_n = (mx >= this.field_146128_h && my >= this.field_146129_i && mx < this.field_146128_h + this.field_146120_f && my < this.field_146129_i + this.field_146121_g);
        if (this.field_146123_n) {
            final FontRenderer font = mc.field_71466_p;
            final boolean uni = font.func_82883_a();
            font.func_78264_a(true);
            font.func_78276_b(this.localized, this.field_146128_h, this.field_146129_i, this.gui.manual.getHighlightColour());
            font.func_78264_a(false);
            this.gui.drawHoveringText(Collections.singletonList(this.gui.manual.formatLink(this.link)), mx + 8, my + 4, font);
            font.func_78264_a(uni);
            GlStateManager.func_179147_l();
        }
    }
}
