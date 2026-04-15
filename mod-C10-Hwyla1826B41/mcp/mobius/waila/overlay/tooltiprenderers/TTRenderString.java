// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.overlay.tooltiprenderers;

import mcp.mobius.waila.config.OverlayConfig;
import mcp.mobius.waila.api.IWailaCommonAccessor;
import mcp.mobius.waila.overlay.DisplayUtil;
import java.awt.Dimension;
import mcp.mobius.waila.api.IWailaTooltipRenderer;

public class TTRenderString implements IWailaTooltipRenderer
{
    final String data;
    final Dimension size;
    
    public TTRenderString(final String data) {
        this.data = data;
        this.size = new Dimension(DisplayUtil.getDisplayWidth(data), data.equals("") ? 0 : 8);
    }
    
    @Override
    public Dimension getSize(final String[] params, final IWailaCommonAccessor accessor) {
        return this.size;
    }
    
    @Override
    public void draw(final String[] params, final IWailaCommonAccessor accessor) {
        DisplayUtil.drawString(this.data, 0, 0, OverlayConfig.fontcolor, true);
    }
}
