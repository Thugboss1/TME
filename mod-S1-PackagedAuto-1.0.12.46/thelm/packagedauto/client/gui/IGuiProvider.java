// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client.gui;

import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;

public interface IGuiProvider
{
    @SideOnly(Side.CLIENT)
    GuiContainer getClientGuiElement(final EntityPlayer p0, final Object... p1);
    
    Container getServerGuiElement(final EntityPlayer p0, final Object... p1);
}
