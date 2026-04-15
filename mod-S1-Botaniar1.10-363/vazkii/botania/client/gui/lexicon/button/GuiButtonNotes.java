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
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.gui.lexicon.GuiLexicon;

public class GuiButtonNotes extends GuiButtonLexicon
{
    final GuiLexicon parent;
    
    public GuiButtonNotes(final GuiLexicon parent, final int id, final int x, final int y) {
        super(id, x, y, 11, 11, "");
        this.parent = parent;
    }
    
    public void func_191745_a(@Nonnull final Minecraft par1Minecraft, final int par2, final int par3, final float partialTicks) {
        this.field_146123_n = (par2 >= this.field_146128_h && par3 >= this.field_146129_i && par2 < this.field_146128_h + this.field_146120_f && par3 < this.field_146129_i + this.field_146121_g);
        final int k = this.func_146114_a(this.field_146123_n);
        par1Minecraft.field_71446_o.func_110577_a(GuiLexicon.texture);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, (k == 2) ? 130 : 120, 191, 10, 11);
        final List<String> tooltip = new ArrayList<String>();
        if (GuiLexicon.notesEnabled) {
            tooltip.add(TextFormatting.GREEN + I18n.func_135052_a("botaniamisc.hideNotes", new Object[0]));
        }
        else {
            tooltip.add(TextFormatting.GREEN + I18n.func_135052_a("botaniamisc.showNotes", new Object[0]));
            if (this.parent.note != null && !this.parent.note.isEmpty()) {
                Minecraft.func_71410_x().field_71466_p.func_175063_a("!", (float)(this.field_146128_h + 10), (float)this.field_146129_i, 16711680);
            }
        }
        final int tooltipY = (tooltip.size() - 1) * 10;
        if (k == 2) {
            RenderHelper.renderTooltip(par2, par3 + tooltipY, tooltip);
        }
    }
}
