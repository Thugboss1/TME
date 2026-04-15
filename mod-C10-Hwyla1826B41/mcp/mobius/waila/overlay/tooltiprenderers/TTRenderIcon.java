// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.overlay.tooltiprenderers;

import mcp.mobius.waila.overlay.DisplayUtil;
import mcp.mobius.waila.overlay.IconUI;
import mcp.mobius.waila.api.SpecialChars;
import java.awt.Dimension;
import mcp.mobius.waila.api.IWailaCommonAccessor;
import mcp.mobius.waila.api.IWailaTooltipRenderer;

public class TTRenderIcon implements IWailaTooltipRenderer
{
    final String type;
    final int IconSize = 8;
    
    public TTRenderIcon(final String type) {
        this.type = type;
    }
    
    @Override
    public Dimension getSize(final String[] params, final IWailaCommonAccessor accessor) {
        return new Dimension(8, 8);
    }
    
    @Override
    public void draw(final String[] params, final IWailaCommonAccessor accessor) {
        DisplayUtil.renderIcon(0, 0, 8, 8, IconUI.bySymbol(SpecialChars.WailaStyle + SpecialChars.WailaIcon + this.type));
    }
}
