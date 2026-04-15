// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.ledgers;

import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import forestry.core.utils.Translator;
import java.util.Random;
import java.util.List;

public class HintLedger extends Ledger
{
    private final String hintString;
    private final String hintTooltip;
    
    public HintLedger(final LedgerManager manager, final List<String> hints) {
        super(manager, "hint");
        final int position = new Random().nextInt(hints.size());
        final String hint = hints.get(position);
        this.hintString = Translator.translateToLocal("for.hints." + hint + ".desc");
        this.hintTooltip = Translator.translateToLocal("for.hints." + hint + ".tag");
        final Minecraft minecraft = Minecraft.func_71410_x();
        final FontRenderer fontRenderer = minecraft.field_71466_p;
        final int lineCount = fontRenderer.func_78271_c(this.hintString, this.maxTextWidth).size();
        this.maxHeight = (lineCount + 1) * fontRenderer.field_78288_b + 20;
    }
    
    @Override
    public void draw(final int x, final int y) {
        this.drawBackground(x, y);
        this.drawSprite(TextureManagerForestry.getInstance().getDefault("misc/hint"), x + 3, y + 4);
        if (!this.isFullyOpened()) {
            return;
        }
        this.drawHeader(Translator.translateToLocal("for.gui.didyouknow") + '?', x + 22, y + 8);
        this.drawSplitText(this.hintString, x + 12, y + 20, this.maxTextWidth);
    }
    
    @Override
    public String getTooltip() {
        return this.hintTooltip;
    }
}
