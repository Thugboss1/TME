// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.guihook;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.inventory.GuiContainer;

public interface IContainerObjectHandler
{
    void guiTick(final GuiContainer p0);
    
    void refresh(final GuiContainer p0);
    
    void load(final GuiContainer p0);
    
    ItemStack getStackUnderMouse(final GuiContainer p0, final int p1, final int p2);
    
    boolean objectUnderMouse(final GuiContainer p0, final int p1, final int p2);
    
    boolean shouldShowTooltip(final GuiScreen p0);
}
