// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.items;

import net.minecraft.client.gui.GuiScreen;
import forestry.mail.gui.ContainerCatalogue;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.mail.gui.GuiCatalogue;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.items.ItemWithGui;

public class ItemCatalogue extends ItemWithGui
{
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new GuiCatalogue(player);
    }
    
    @Override
    public Container getContainer(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new ContainerCatalogue(player);
    }
}
