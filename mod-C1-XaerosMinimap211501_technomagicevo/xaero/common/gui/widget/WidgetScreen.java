// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public interface WidgetScreen
{
    @Deprecated
     <S extends GuiScreen & WidgetScreen> S getScreen();
    
    void addButtonVisible(final GuiButton p0);
}
