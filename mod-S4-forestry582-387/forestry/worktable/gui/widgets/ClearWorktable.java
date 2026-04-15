// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.gui.widgets;

import forestry.core.utils.SoundUtil;
import forestry.worktable.gui.ContainerWorktable;
import forestry.core.gui.widgets.WidgetManager;
import forestry.core.gui.widgets.Widget;

public class ClearWorktable extends Widget
{
    public ClearWorktable(final WidgetManager manager, final int xPos, final int yPos) {
        super(manager, xPos, yPos);
        this.width = 7;
        this.height = 7;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        ContainerWorktable.clearRecipe();
        SoundUtil.playButtonClick();
    }
}
