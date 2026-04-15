// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.handler;

import codechicken.nei.api.TaggedInventoryArea;
import java.util.List;
import java.util.Collections;
import codechicken.nei.util.NEIServerUtils;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import codechicken.nei.api.INEIGuiHandler;

public class NEIChestGuiHandler implements INEIGuiHandler
{
    public int chestSize(final GuiContainer gui) {
        return ((ContainerChest)gui.field_147002_h).func_85151_d().func_70302_i_();
    }
    
    @Override
    public Iterable<Integer> getItemSpawnSlots(final GuiContainer gui, final ItemStack item) {
        return (gui instanceof GuiChest) ? NEIServerUtils.getRange(0, this.chestSize(gui)) : Collections.emptyList();
    }
    
    @Override
    public List<TaggedInventoryArea> getInventoryAreas(final GuiContainer gui) {
        return (gui instanceof GuiChest) ? Collections.singletonList(new TaggedInventoryArea("Chest", 0, this.chestSize(gui), gui.field_147002_h)) : null;
    }
}
