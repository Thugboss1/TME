// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.gui;

import net.minecraft.tileentity.TileEntity;
import cofh.thermalinnovation.gui.client.GuiMagnetFilter;
import cofh.thermalinnovation.gui.container.ContainerMagnetFilter;
import net.minecraft.item.Item;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalinnovation.init.TIItems;
import cofh.core.block.TileCore;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static final int TILE_ID = 0;
    public static final int TILE_CONFIG_ID = 1;
    public static final int MAGNET_FILTER_ID = 17;
    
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
            case 17: {
                if (ItemHelper.isPlayerHoldingMainhand((Item)TIItems.itemMagnet, player)) {
                    return new GuiMagnetFilter(player.field_71071_by, new ContainerMagnetFilter(player.func_184614_ca(), player.field_71071_by));
                }
                return null;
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
            case 17: {
                if (ItemHelper.isPlayerHoldingMainhand((Item)TIItems.itemMagnet, player)) {
                    return new ContainerMagnetFilter(player.func_184614_ca(), player.field_71071_by);
                }
                return null;
            }
            default: {
                return null;
            }
        }
    }
}
