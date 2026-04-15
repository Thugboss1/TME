// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModOptions;
import xaero.common.graphics.CursorBox;
import xaero.common.IXaeroMinimap;
import java.util.function.Function;

public class ModOptionButton extends MySmallButton implements IXaeroClickableWidget
{
    private final Function<IXaeroMinimap, CursorBox> xaero_tooltip;
    
    public ModOptionButton(final ModOptions modOption, final int id, final int p_i51132_1_, final int p_i51132_2_, final int width, final int height, final String p_i51132_6_) {
        super(id, p_i51132_1_, p_i51132_2_, width, height, modOption, p_i51132_6_);
        this.xaero_tooltip = new Function<IXaeroMinimap, CursorBox>() {
            @Override
            public CursorBox apply(final IXaeroMinimap modMain) {
                return modOption.getTooltip(modMain);
            }
        };
    }
    
    public ModOptionButton(final ModOptions modOption, final int id, final int p_i51132_1_, final int p_i51132_2_, final String p_i51132_6_) {
        this(modOption, id, p_i51132_1_, p_i51132_2_, 150, 20, p_i51132_6_);
    }
    
    public Function<IXaeroMinimap, CursorBox> getXaero_tooltip() {
        return this.xaero_tooltip;
    }
    
    @Override
    public void setXaero_tooltip(final Function<IXaeroMinimap, CursorBox> tooltip) {
    }
}
