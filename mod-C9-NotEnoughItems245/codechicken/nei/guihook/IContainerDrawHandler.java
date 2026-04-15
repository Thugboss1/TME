// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.guihook;

import net.minecraft.inventory.Slot;
import net.minecraft.client.gui.inventory.GuiContainer;

public interface IContainerDrawHandler
{
    void renderObjects(final GuiContainer p0, final int p1, final int p2);
    
    void postRenderObjects(final GuiContainer p0, final int p1, final int p2);
    
    void renderSlotOverlay(final GuiContainer p0, final Slot p1);
}
