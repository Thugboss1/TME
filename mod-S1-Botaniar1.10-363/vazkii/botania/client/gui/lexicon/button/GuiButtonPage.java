// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon.button;

import vazkii.botania.client.core.helper.RenderHelper;
import java.util.Collections;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.gui.lexicon.GuiLexicon;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;

public class GuiButtonPage extends GuiButtonLexicon
{
    final boolean right;
    
    public GuiButtonPage(final int par1, final int par2, final int par3, final boolean right) {
        super(par1, par2, par3, 18, 10, "");
        this.right = right;
    }
    
    public void func_191745_a(@Nonnull final Minecraft par1Minecraft, final int par2, final int par3, final float partialTicks) {
        if (this.field_146124_l) {
            this.field_146123_n = (par2 >= this.field_146128_h && par3 >= this.field_146129_i && par2 < this.field_146128_h + this.field_146120_f && par3 < this.field_146129_i + this.field_146121_g);
            final int k = this.func_146114_a(this.field_146123_n);
            par1Minecraft.field_71446_o.func_110577_a(GuiLexicon.texture);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_73729_b(this.field_146128_h, this.field_146129_i, (k == 2) ? 18 : 0, this.right ? 180 : 190, 18, 10);
            if (k == 2) {
                RenderHelper.renderTooltip(par2, par3, Collections.singletonList(I18n.func_135052_a(this.right ? "botaniamisc.nextPage" : "botaniamisc.prevPage", new Object[0])));
            }
        }
    }
}
