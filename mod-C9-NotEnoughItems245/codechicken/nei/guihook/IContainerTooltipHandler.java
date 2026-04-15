// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.guihook;

import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;

public interface IContainerTooltipHandler
{
    void handleTooltip(final GuiScreen p0, final int p1, final int p2, final List<String> p3);
    
    void handleItemDisplayName(final GuiScreen p0, final ItemStack p1, final List<String> p2);
}
