// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon.button;

import java.util.Arrays;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import java.util.List;

public class GuiButtonBackWithShift extends GuiButtonBack
{
    public GuiButtonBackWithShift(final int par1, final int par2, final int par3) {
        super(par1, par2, par3);
    }
    
    @Override
    public List<String> getTooltip() {
        return Arrays.asList(I18n.func_135052_a("botaniamisc.back", new Object[0]), TextFormatting.GRAY + I18n.func_135052_a("botaniamisc.clickToIndex", new Object[0]));
    }
}
