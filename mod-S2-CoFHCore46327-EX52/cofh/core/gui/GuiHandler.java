// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui;

import cofh.core.gui.container.ContainerAugments;
import cofh.core.gui.container.ContainerFriendsList;
import net.minecraft.tileentity.TileEntity;
import cofh.core.gui.client.GuiAugments;
import cofh.core.gui.client.GuiFriendList;
import cofh.core.block.TileCore;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static final int TILE_ID = 0;
    public static final int TILE_CONFIG_ID = 1;
    public static final int FRIENDS_ID = 2;
    public static final int AUGMENTS_ID = 3;
    
    public Object getClientGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (id) {
            case 0: {
                final TileEntity tile = world.func_175625_s(new BlockPos(x, y, z));
                if (tile instanceof TileCore) {
                    return ((TileCore)tile).getGuiClient(player.field_71071_by);
                }
                return null;
            }
            case 1: {
                final TileEntity tile = world.func_175625_s(new BlockPos(x, y, z));
                if (tile instanceof TileCore) {
                    return ((TileCore)tile).getConfigGuiClient(player.field_71071_by);
                }
                return null;
            }
            case 2: {
                return new GuiFriendList(player.field_71071_by);
            }
            case 3: {
                return new GuiAugments(player.field_71071_by);
            }
            default: {
                return null;
            }
        }
    }
    
    public Object getServerGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (id) {
            case 0: {
                final TileEntity tile = world.func_175625_s(new BlockPos(x, y, z));
                if (tile instanceof TileCore) {
                    return ((TileCore)tile).getGuiServer(player.field_71071_by);
                }
                return null;
            }
            case 1: {
                final TileEntity tile = world.func_175625_s(new BlockPos(x, y, z));
                if (tile instanceof TileCore) {
                    return ((TileCore)tile).getConfigGuiServer(player.field_71071_by);
                }
                return null;
            }
            case 2: {
                return new ContainerFriendsList(player.field_71071_by);
            }
            case 3: {
                return new ContainerAugments(player.field_71071_by);
            }
            default: {
                return null;
            }
        }
    }
}
