// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.button;

import amerifrance.guideapi.api.util.TextHelper;
import java.util.ArrayList;
import java.util.List;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.Minecraft;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.button.ButtonGuideAPI;

public class ButtonBack extends ButtonGuideAPI
{
    public ButtonBack(final int id, final int x, final int y, final GuiBase guiBase) {
        super(id, x, y, guiBase);
        this.field_146120_f = 18;
        this.field_146121_g = 10;
    }
    
    public void func_191745_a(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            RenderHelper.func_74520_c();
            GlStateManager.func_179147_l();
            GlStateManager.func_179140_f();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            minecraft.func_110434_K().func_110577_a(new ResourceLocation("guideapi", "textures/gui/book_colored.png"));
            if (GuiHelper.isMouseBetween(mouseX, mouseY, this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g)) {
                this.func_73729_b(this.field_146128_h, this.field_146129_i + 1, 70, 201, 18, 10);
                this.guiBase.drawHoveringText(this.getHoveringText(), mouseX, mouseY, Minecraft.func_71410_x().field_71466_p);
            }
            else {
                this.func_73729_b(this.field_146128_h, this.field_146129_i, 94, 201, 18, 10);
            }
            GlStateManager.func_179084_k();
            RenderHelper.func_74518_a();
        }
    }
    
    public List<String> getHoveringText() {
        final ArrayList<String> list = new ArrayList<String>();
        final String s = TextHelper.localizeEffect("button.back.name", new Object[0]);
        list.add(s);
        return list;
    }
}
