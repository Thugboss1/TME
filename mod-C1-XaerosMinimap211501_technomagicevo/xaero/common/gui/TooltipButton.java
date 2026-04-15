// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.graphics.CursorBox;
import xaero.common.IXaeroMinimap;
import java.util.function.Function;

public abstract class TooltipButton extends GuiActionButton implements ICanTooltip
{
    private Function<IXaeroMinimap, CursorBox> tooltipSupplier;
    
    public TooltipButton(final int x, final int y, final int w, final int h, final String text, final Function<IXaeroMinimap, CursorBox> tooltipSupplier) {
        super(x, y, w, h, text);
        this.tooltipSupplier = tooltipSupplier;
    }
    
    @Override
    public Function<IXaeroMinimap, CursorBox> getXaero_tooltip() {
        return this.tooltipSupplier;
    }
}
