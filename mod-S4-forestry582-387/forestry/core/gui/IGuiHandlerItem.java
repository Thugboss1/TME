// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface IGuiHandlerItem extends IGuiHandlerForestry
{
    @Nullable
    @SideOnly(Side.CLIENT)
    GuiScreen getGui(final EntityPlayer p0, final ItemStack p1, final int p2);
    
    @Nullable
    Container getContainer(final EntityPlayer p0, final ItemStack p1, final int p2);
}
