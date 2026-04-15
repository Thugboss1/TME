// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;

public interface IGuiHandlerEntity extends IGuiHandlerForestry
{
    @SideOnly(Side.CLIENT)
    GuiContainer getGui(final EntityPlayer p0, final int p1);
    
    Container getContainer(final EntityPlayer p0, final int p1);
    
    int getIdOfEntity();
}
