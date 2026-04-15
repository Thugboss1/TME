// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon.button;

import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.challenge.Challenge;

public class GuiButtonChallengeIcon extends GuiButtonLexicon
{
    public final Challenge challenge;
    
    public GuiButtonChallengeIcon(final int id, final int x, final int y, final Challenge challenge) {
        super(id, x, y, 16, 16, "");
        this.challenge = challenge;
    }
    
    public void func_191745_a(@Nonnull final Minecraft par1Minecraft, final int par2, final int par3, final float partialTicks) {
        this.field_146123_n = (par2 >= this.field_146128_h && par3 >= this.field_146129_i && par2 < this.field_146128_h + this.field_146120_f && par3 < this.field_146129_i + this.field_146121_g);
        final int k = this.func_146114_a(this.field_146123_n);
        RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        par1Minecraft.func_175599_af().func_175042_a(this.challenge.icon, this.field_146128_h, this.field_146129_i);
        RenderHelper.func_74518_a();
        GlStateManager.func_179147_l();
        if (this.challenge.complete) {
            GlStateManager.func_179097_i();
            par1Minecraft.field_71466_p.func_175063_a("\u2714", (float)(this.field_146128_h + 10), (float)(this.field_146129_i + 9), 19456);
            par1Minecraft.field_71466_p.func_175063_a("\u2714", (float)(this.field_146128_h + 10), (float)(this.field_146129_i + 8), 774669);
            GlStateManager.func_179126_j();
        }
        final List<String> tooltip = new ArrayList<String>();
        tooltip.add(TextFormatting.AQUA + I18n.func_135052_a(this.challenge.unlocalizedName, new Object[0]));
        final int tooltipY = (tooltip.size() - 1) * 10;
        if (k == 2) {
            vazkii.botania.client.core.helper.RenderHelper.renderTooltip(par2, par3 + tooltipY, tooltip);
        }
    }
}
