// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon.button;

import java.util.Collections;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.gui.lexicon.GuiLexicon;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;

public class GuiButtonShare extends GuiButtonLexicon
{
    public GuiButtonShare(final int par1, final int par2, final int par3) {
        super(par1, par2, par3, 10, 12, "");
    }
    
    public void func_191745_a(@Nonnull final Minecraft par1Minecraft, final int par2, final int par3, final float partialTicks) {
        this.field_146123_n = (par2 >= this.field_146128_h && par3 >= this.field_146129_i && par2 < this.field_146128_h + this.field_146120_f && par3 < this.field_146129_i + this.field_146121_g);
        final int k = this.func_146114_a(this.field_146123_n);
        par1Minecraft.field_71446_o.func_110577_a(GuiLexicon.texture);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, (k == 2) ? 10 : 0, 200, 10, 12);
        final List<String> tooltip = this.getTooltip();
        final int tooltipY = (tooltip.size() - 1) * 10;
        if (k == 2) {
            RenderHelper.renderTooltip(par2, par3 + tooltipY, tooltip);
        }
    }
    
    public List<String> getTooltip() {
        return Collections.singletonList(TextFormatting.AQUA + I18n.func_135052_a("botaniamisc.clickToShare", new Object[0]));
    }
}
