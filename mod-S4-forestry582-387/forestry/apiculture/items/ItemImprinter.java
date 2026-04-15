// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import net.minecraft.client.gui.GuiScreen;
import forestry.apiculture.gui.ContainerImprinter;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.apiculture.gui.GuiImprinter;
import forestry.apiculture.inventory.ItemInventoryImprinter;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.core.Tabs;
import forestry.core.items.ItemWithGui;

public class ItemImprinter extends ItemWithGui
{
    public ItemImprinter() {
        this.func_77637_a(Tabs.tabApiculture);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new GuiImprinter(player.field_71071_by, new ItemInventoryImprinter(player, heldItem));
    }
    
    @Override
    public Container getContainer(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new ContainerImprinter(player.field_71071_by, new ItemInventoryImprinter(player, heldItem));
    }
}
