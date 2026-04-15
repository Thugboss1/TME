// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.gui;

import com.buuz135.industrial.gui.conveyor.GuiConveyor;
import net.minecraft.inventory.Container;
import com.buuz135.industrial.book.GUIBookMain;
import javax.annotation.Nullable;
import com.buuz135.industrial.proxy.block.Cuboid;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import com.buuz135.industrial.gui.conveyor.ContainerConveyor;
import net.minecraft.util.EnumFacing;
import com.buuz135.industrial.proxy.block.tile.TileEntityConveyor;
import com.buuz135.industrial.proxy.block.BlockBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static final int BOOK = 0;
    public static final int CONVEYOR = 1;
    
    @Nullable
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (ID == 1) {
            final BlockPos pos = new BlockPos(x, y, z);
            final Block block = world.func_180495_p(pos).func_177230_c();
            final TileEntity entity = world.func_175625_s(pos);
            if (block instanceof BlockBase && entity instanceof TileEntityConveyor) {
                final Cuboid hit = ((BlockBase)block).getCuboidHit(world, pos, player);
                if (hit != null) {
                    final EnumFacing facing = EnumFacing.func_82600_a(hit.identifier);
                    return new ContainerConveyor((TileEntityConveyor)entity, facing, player.field_71071_by);
                }
            }
        }
        return null;
    }
    
    @Nullable
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (ID == 0) {
            return new GUIBookMain(world, x, y, z);
        }
        if (ID == 1) {
            return new GuiConveyor((Container)this.getServerGuiElement(ID, player, world, x, y, z));
        }
        return null;
    }
}
