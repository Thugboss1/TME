// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.jei.proxy;

import java.util.Collections;
import java.awt.Rectangle;
import java.util.Set;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.item.ItemStack;

public interface IJEIProxy
{
    boolean isJEIEnabled();
    
    default void openRecipeGui(final ItemStack stack) {
    }
    
    default void openUsageGui(final ItemStack stack) {
    }
    
    default boolean isBlacklistedJEI(final ItemStack stack) {
        return false;
    }
    
    default Set<Rectangle> getExtraAreas(final GuiContainer container) {
        return Collections.emptySet();
    }
}
