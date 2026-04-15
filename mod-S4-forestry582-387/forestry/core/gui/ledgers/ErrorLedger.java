// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.ledgers;

import forestry.core.utils.StringUtil;
import forestry.core.utils.Translator;
import javax.annotation.Nullable;
import forestry.api.core.IErrorState;

public class ErrorLedger extends Ledger
{
    @Nullable
    private IErrorState state;
    
    public ErrorLedger(final LedgerManager manager) {
        super(manager, "error", false);
        this.maxHeight = 72;
    }
    
    public void setState(@Nullable final IErrorState state) {
        this.state = state;
        if (state != null) {
            final int lineHeight = StringUtil.getLineHeight(this.maxTextWidth, this.getTooltip(), Translator.translateToLocal(state.getUnlocalizedHelp()));
            this.maxHeight = lineHeight + 20;
        }
    }
    
    @Override
    public void draw(final int x, int y) {
        if (this.state == null) {
            return;
        }
        this.drawBackground(x, y);
        y += 4;
        final int xIcon = x + 5;
        final int xBody = x + 14;
        final int xHeader = x + 24;
        this.drawSprite(this.state.getSprite(), xIcon, y);
        y += 4;
        if (this.isFullyOpened()) {
            y += this.drawHeader(this.getTooltip(), xHeader, y);
            y += 4;
            final String helpString = Translator.translateToLocal(this.state.getUnlocalizedHelp());
            this.drawSplitText(helpString, xBody, y, this.maxTextWidth);
        }
    }
    
    @Override
    public boolean isVisible() {
        return this.state != null;
    }
    
    @Override
    public String getTooltip() {
        if (this.state == null) {
            return "";
        }
        return Translator.translateToLocal(this.state.getUnlocalizedDescription());
    }
}
