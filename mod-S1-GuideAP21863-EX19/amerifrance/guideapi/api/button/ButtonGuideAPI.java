// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.button;

import amerifrance.guideapi.gui.GuiBase;
import net.minecraft.client.gui.GuiButton;

public class ButtonGuideAPI extends GuiButton
{
    public GuiBase guiBase;
    
    public ButtonGuideAPI(final int id, final int x, final int y, final GuiBase guiBase) {
        super(id, x, y, "");
        this.guiBase = guiBase;
    }
}
