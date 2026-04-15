// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.api;

import java.util.List;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import codechicken.nei.VisibilityData;
import net.minecraft.client.gui.inventory.GuiContainer;

public interface INEIGuiHandler
{
    default VisibilityData modifyVisibility(final GuiContainer gui, final VisibilityData currentVisibility) {
        return currentVisibility;
    }
    
    default Iterable<Integer> getItemSpawnSlots(final GuiContainer gui, final ItemStack item) {
        return (Iterable<Integer>)Collections.emptyList();
    }
    
    default List<TaggedInventoryArea> getInventoryAreas(final GuiContainer gui) {
        return null;
    }
    
    default boolean handleDragNDrop(final GuiContainer gui, final int mouseX, final int mouseY, final ItemStack draggedStack, final int button) {
        return false;
    }
    
    default boolean hideItemPanelSlot(final GuiContainer gui, final int x, final int y, final int w, final int h) {
        return false;
    }
}
