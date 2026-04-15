// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

@Deprecated
public interface IItemListOverlay
{
    @Deprecated
    boolean hasKeyboardFocus();
    
    @Nullable
    @Deprecated
    ItemStack getStackUnderMouse();
    
    @Deprecated
    void setFilterText(final String p0);
    
    @Deprecated
    String getFilterText();
    
    @Deprecated
    ImmutableList<ItemStack> getFilteredStacks();
    
    @Deprecated
    ImmutableList<ItemStack> getVisibleStacks();
    
    @Deprecated
    void highlightStacks(final Collection<ItemStack> p0);
}
