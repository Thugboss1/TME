// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common;

import net.minecraft.tileentity.TileEntity;
import cpw.mods.ironchest.common.gui.shulker.ContainerIronShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityIronShulkerBox;
import net.minecraft.inventory.IInventory;
import cpw.mods.ironchest.common.gui.chest.ContainerIronChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityIronChest;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class CommonProxy implements IGuiHandler
{
    public void preInit() {
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return null;
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
        if (te != null && te instanceof TileEntityIronChest) {
            final TileEntityIronChest icte = (TileEntityIronChest)te;
            return new ContainerIronChest((IInventory)player.field_71071_by, (IInventory)icte, icte.getType(), 0, 0);
        }
        if (te != null && te instanceof TileEntityIronShulkerBox) {
            final TileEntityIronShulkerBox icte2 = (TileEntityIronShulkerBox)te;
            return new ContainerIronShulkerBox((IInventory)player.field_71071_by, (IInventory)icte2, icte2.getType(), 0, 0);
        }
        return null;
    }
    
    public World getClientWorld() {
        return null;
    }
}
