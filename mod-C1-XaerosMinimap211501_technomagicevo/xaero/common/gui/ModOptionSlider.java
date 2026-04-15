// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModOptions;
import xaero.common.graphics.CursorBox;
import xaero.common.IXaeroMinimap;
import java.util.function.Function;

public class ModOptionSlider extends MyOptionSlider implements IXaeroClickableWidget
{
    private final Function<IXaeroMinimap, CursorBox> xaero_tooltip;
    
    public ModOptionSlider(final ModOptions modOption, final IXaeroMinimap modMain, final int p_i45017_1_, final int p_i45017_2_, final int p_i45017_3_, final int w, final int h, final int scaledScreenWidth) {
        super(modMain, p_i45017_1_, p_i45017_2_, p_i45017_3_, w, h, modOption, scaledScreenWidth);
        this.xaero_tooltip = new Function<IXaeroMinimap, CursorBox>() {
            @Override
            public CursorBox apply(final IXaeroMinimap modMain) {
                return modOption.getTooltip(modMain);
            }
        };
    }
    
    public Function<IXaeroMinimap, CursorBox> getXaero_tooltip() {
        return this.xaero_tooltip;
    }
    
    @Override
    public void setXaero_tooltip(final Function<IXaeroMinimap, CursorBox> tooltip) {
    }
}
