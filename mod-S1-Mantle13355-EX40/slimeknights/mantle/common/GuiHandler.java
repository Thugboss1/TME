// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.common;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
        if (te instanceof IInventoryGui) {
            return ((IInventoryGui)te).createContainer(player.field_71071_by, world, new BlockPos(x, y, z));
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
        if (te instanceof IInventoryGui) {
            return ((IInventoryGui)te).createGui(player.field_71071_by, world, new BlockPos(x, y, z));
        }
        return null;
    }
}
