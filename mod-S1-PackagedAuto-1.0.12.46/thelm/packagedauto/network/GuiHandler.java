// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.network;

import net.minecraft.tileentity.TileEntity;
import thelm.packagedauto.client.gui.IGuiProvider;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static final GuiHandler INSTANCE;
    
    protected GuiHandler() {
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            return null;
        }
        if (tile instanceof IGuiProvider) {
            return ((IGuiProvider)tile).getClientGuiElement(player, ID);
        }
        return null;
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            return null;
        }
        if (tile instanceof IGuiProvider) {
            return ((IGuiProvider)tile).getServerGuiElement(player, ID);
        }
        return null;
    }
    
    public void launchGui(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        player.openGui((Object)"packagedauto", ID, world, x, y, z);
    }
    
    static {
        INSTANCE = new GuiHandler();
    }
}
