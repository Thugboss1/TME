// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.conveyor.gui;

import javax.annotation.Nullable;
import java.util.List;
import com.buuz135.industrial.gui.conveyor.GuiConveyor;

public interface IGuiComponent
{
    int getXPos();
    
    int getYPos();
    
    int getXSize();
    
    int getYSize();
    
    void handleClick(final GuiConveyor p0, final int p1, final int p2, final int p3, final int p4);
    
    void drawGuiBackgroundLayer(final int p0, final int p1, final int p2, final int p3);
    
    void drawGuiForegroundLayer(final int p0, final int p1, final int p2, final int p3);
    
    default boolean isInside(final int mouseX, final int mouseY) {
        return mouseX > this.getXPos() && mouseX < this.getXPos() + this.getXSize() && mouseY > this.getYPos() && mouseY < this.getYPos() + this.getYSize();
    }
    
    @Nullable
    List<String> getTooltip(final int p0, final int p1, final int p2, final int p3);
}
