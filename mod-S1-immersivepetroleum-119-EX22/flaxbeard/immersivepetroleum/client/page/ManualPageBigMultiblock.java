// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.page;

import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.client.gui.GuiButton;
import java.util.List;
import blusunrize.lib.manual.gui.GuiManual;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.lib.manual.ManualInstance;
import blusunrize.immersiveengineering.api.ManualPageMultiblock;

public class ManualPageBigMultiblock extends ManualPageMultiblock
{
    public ManualPageBigMultiblock(final ManualInstance manual, final MultiblockHandler.IMultiblock multiblock) {
        super(manual, "blank_text", multiblock);
    }
    
    public void initPage(final GuiManual gui, final int x, final int y, final List<GuiButton> pageButtons) {
        super.initPage(gui, x, y, (List)pageButtons);
        final float yOff = (float)ReflectionHelper.getPrivateValue((Class)ManualPageMultiblock.class, (Object)this, 6);
        ReflectionHelper.setPrivateValue((Class)ManualPageMultiblock.class, (Object)this, (Object)(yOff + 30.0f), 6);
    }
    
    public void mouseDragged(final int x, final int y, final int clickX, int clickY, final int mx, int my, final int lastX, int lastY, final int button) {
        if (clickX >= 40 && clickX < 144 && mx >= 20 && mx < 164 && clickY >= 30 && clickY < 175 && my >= 30 && my < 225) {
            if (clickY >= 130 || my >= 180) {
                clickY -= 50;
                lastY -= 50;
                my -= 50;
            }
            super.mouseDragged(x, y, clickX, clickY, mx, my, lastX, lastY, button);
        }
    }
}
