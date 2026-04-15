// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.gui.component;

import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.client.Minecraft;
import com.buuz135.industrial.gui.conveyor.GuiConveyor;
import com.buuz135.industrial.api.conveyor.gui.PositionedGuiComponent;

public abstract class TextGuiComponent extends PositionedGuiComponent
{
    public TextGuiComponent(final int x, final int y) {
        super(x, y, 0, 0);
    }
    
    @Override
    public void handleClick(final GuiConveyor conveyor, final int guiX, final int guiY, final int mouseX, final int mouseY) {
    }
    
    @Override
    public void drawGuiBackgroundLayer(final int guiX, final int guiY, final int mouseX, final int mouseY) {
        Minecraft.func_71410_x().field_71466_p.func_78276_b(this.getText(), guiX + this.getXPos(), guiY + this.getYPos(), 16777215);
    }
    
    @Override
    public void drawGuiForegroundLayer(final int guiX, final int guiY, final int mouseX, final int mouseY) {
    }
    
    @Nullable
    @Override
    public List<String> getTooltip(final int guiX, final int guiY, final int mouseX, final int mouseY) {
        return null;
    }
    
    public abstract String getText();
}
