// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.gui.GuiButton;
import xaero.common.IXaeroMinimap;

public interface ISettingEntry
{
    String getStringForSearch(final IXaeroMinimap p0);
    
    GuiButton createWidget(final int p0, final int p1, final int p2, final IXaeroMinimap p3, final int p4, final boolean p5);
}
