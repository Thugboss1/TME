// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.common;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Container;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;

public interface IInventoryGui
{
    Container createContainer(final InventoryPlayer p0, final World p1, final BlockPos p2);
    
    @SideOnly(Side.CLIENT)
    GuiContainer createGui(final InventoryPlayer p0, final World p1, final BlockPos p2);
}
