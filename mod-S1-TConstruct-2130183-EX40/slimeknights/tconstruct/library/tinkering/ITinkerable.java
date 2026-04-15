// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tinkering;

import java.util.List;
import net.minecraft.item.ItemStack;

public interface ITinkerable
{
    void getTooltip(final ItemStack p0, final List<String> p1);
    
    void getTooltipDetailed(final ItemStack p0, final List<String> p1);
    
    void getTooltipComponents(final ItemStack p0, final List<String> p1);
}
