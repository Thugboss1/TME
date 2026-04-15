// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.core.ILocatable;

public interface IGuiHandlerTile extends IGuiHandlerForestry, ILocatable
{
    @Nullable
    @SideOnly(Side.CLIENT)
    GuiContainer getGui(final EntityPlayer p0, final int p1);
    
    @Nullable
    Container getContainer(final EntityPlayer p0, final int p1);
}
