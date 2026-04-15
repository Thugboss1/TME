// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon.button;

import java.util.List;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.gui.lexicon.GuiLexicon;

public class GuiButtonBookmark extends GuiButtonLexicon
{
    final GuiLexicon gui;
    
    public GuiButtonBookmark(final int par1, final int par2, final int par3, final GuiLexicon gui, final String str) {
        super(par1, par2, par3, gui.bookmarkWidth(str) + 5, 11, str);
        this.gui = gui;
    }
    
    public void func_191745_a(@Nonnull final Minecraft mc, final int par2, final int par3, final float partialTicks) {
        this.gui.drawBookmark(this.field_146128_h, this.field_146129_i, this.field_146126_j, false);
        this.field_146123_n = (par2 >= this.field_146128_h && par3 >= this.field_146129_i && par2 < this.field_146128_h + this.field_146120_f && par3 < this.field_146129_i + this.field_146121_g);
        final int k = this.func_146114_a(this.field_146123_n);
        final List<String> tooltip = new ArrayList<String>();
        if (this.field_146126_j.equals("+")) {
            tooltip.add(I18n.func_135052_a("botaniamisc.clickToAdd", new Object[0]));
        }
        else {
            tooltip.add(I18n.func_135052_a("botaniamisc.bookmark", new Object[] { this.field_146127_k - 1337 + 1 }));
            tooltip.add(TextFormatting.GRAY + I18n.func_135052_a("botaniamisc.clickToSee", new Object[0]));
            tooltip.add(TextFormatting.GRAY + I18n.func_135052_a("botaniamisc.shiftToRemove", new Object[0]));
        }
        final int tooltipY = (tooltip.size() + 1) * 5;
        if (k == 2) {
            RenderHelper.renderTooltip(par2, par3 + tooltipY, tooltip);
        }
    }
}
