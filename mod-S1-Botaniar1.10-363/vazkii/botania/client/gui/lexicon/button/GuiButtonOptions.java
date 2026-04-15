// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon.button;

import java.util.List;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.gui.lexicon.GuiLexicon;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;

public class GuiButtonOptions extends GuiButtonLexicon
{
    public GuiButtonOptions(final int id, final int x, final int y) {
        super(id, x, y, 11, 11, "");
    }
    
    public void func_191745_a(@Nonnull final Minecraft par1Minecraft, final int par2, final int par3, final float partialTicks) {
        this.field_146123_n = (par2 >= this.field_146128_h && par3 >= this.field_146129_i && par2 < this.field_146128_h + this.field_146120_f && par3 < this.field_146129_i + this.field_146121_g);
        final int k = this.func_146114_a(this.field_146123_n);
        par1Minecraft.field_71446_o.func_110577_a(GuiLexicon.texture);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, (k == 2) ? 109 : 98, 180, 11, 11);
        final List<String> tooltip = new ArrayList<String>();
        for (int i = 0; i < 3; ++i) {
            tooltip.add(((i == 0) ? TextFormatting.GREEN : TextFormatting.GRAY) + I18n.func_135052_a("botaniamisc.lexiconOptions" + i, new Object[0]));
        }
        if (k == 2) {
            RenderHelper.renderTooltip(par2, par3, tooltip);
        }
    }
}
