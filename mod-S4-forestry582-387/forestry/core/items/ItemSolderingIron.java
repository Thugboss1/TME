// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraft.client.gui.GuiScreen;
import forestry.core.circuits.ContainerSolderingIron;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.circuits.GuiSolderingIron;
import forestry.core.inventory.ItemInventorySolderingIron;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.circuits.ISolderingIron;

public class ItemSolderingIron extends ItemWithGui implements ISolderingIron
{
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new GuiSolderingIron(player, new ItemInventorySolderingIron(player, heldItem));
    }
    
    @Override
    public Container getContainer(final EntityPlayer player, final ItemStack heldItem, final int data) {
        return new ContainerSolderingIron(player, new ItemInventorySolderingIron(player, heldItem));
    }
}
