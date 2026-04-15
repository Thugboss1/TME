// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.core.handlers;

import com.jaquadro.minecraft.storagedrawers.client.gui.GuiFraming;
import com.jaquadro.minecraft.storagedrawers.client.gui.GuiDrawers;
import net.minecraft.tileentity.TileEntity;
import com.jaquadro.minecraft.storagedrawers.inventory.ContainerFramingTable;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityFramingTable;
import com.jaquadro.minecraft.storagedrawers.inventory.ContainerDrawers;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static int drawersGuiID;
    public static int framingGuiID;
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final TileEntity tile = world.func_175625_s(new BlockPos(x, y, z));
        if (tile instanceof TileEntityDrawers) {
            return new ContainerDrawers(player.field_71071_by, (TileEntityDrawers)tile);
        }
        if (tile instanceof TileEntityFramingTable) {
            return new ContainerFramingTable(player.field_71071_by, (TileEntityFramingTable)tile);
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final TileEntity tile = world.func_175625_s(new BlockPos(x, y, z));
        if (tile instanceof TileEntityDrawers) {
            return new GuiDrawers(player.field_71071_by, (TileEntityDrawers)tile);
        }
        if (tile instanceof TileEntityFramingTable) {
            return new GuiFraming(player.field_71071_by, (TileEntityFramingTable)tile);
        }
        return null;
    }
    
    static {
        GuiHandler.drawersGuiID = 0;
        GuiHandler.framingGuiID = 1;
    }
}
