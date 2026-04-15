// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.button;

import amerifrance.guideapi.api.util.TextHelper;
import java.util.ArrayList;
import java.util.List;
import amerifrance.guideapi.api.SubTexture;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.Minecraft;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.button.ButtonGuideAPI;

public class ButtonSearch extends ButtonGuideAPI
{
    public ButtonSearch(final int id, final int x, final int y, final GuiBase guiBase) {
        super(id, x, y, guiBase);
        this.field_146120_f = 15;
        this.field_146121_g = 15;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            RenderHelper.func_74520_c();
            GlStateManager.func_179147_l();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179140_f();
            if (GuiHelper.isMouseBetween(mouseX, mouseY, this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g)) {
                SubTexture.MAGNIFYING_GLASS.draw(this.field_146128_h, this.field_146129_i + 1);
                this.guiBase.drawHoveringText(this.getHoveringText(), mouseX, mouseY, Minecraft.func_71410_x().field_71466_p);
            }
            else {
                SubTexture.MAGNIFYING_GLASS.draw(this.field_146128_h, this.field_146129_i);
            }
            GlStateManager.func_179084_k();
            RenderHelper.func_74518_a();
        }
    }
    
    public List<String> getHoveringText() {
        final ArrayList<String> list = new ArrayList<String>();
        list.add(TextHelper.localizeEffect("button.search.name", new Object[0]));
        return list;
    }
}
