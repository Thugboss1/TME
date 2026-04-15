// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui;

import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.storage.GuiSatchelFilter;
import cofh.thermalexpansion.gui.container.storage.ContainerSatchelFilter;
import cofh.thermalexpansion.gui.client.storage.GuiSatchel;
import cofh.thermalexpansion.gui.container.storage.ContainerSatchel;
import net.minecraft.item.Item;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.init.TEItems;
import cofh.core.block.TileCore;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static final int TILE_ID = 0;
    public static final int TILE_CONFIG_ID = 1;
    public static final int SATCHEL_ID = 16;
    public static final int SATCHEL_FILTER_ID = 17;
    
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
            case 16: {
                if (ItemHelper.isPlayerHoldingMainhand((Item)TEItems.itemSatchel, player)) {
                    return new GuiSatchel(player.field_71071_by, new ContainerSatchel(player.func_184614_ca(), player.field_71071_by));
                }
                return null;
            }
            case 17: {
                if (ItemHelper.isPlayerHoldingMainhand((Item)TEItems.itemSatchel, player)) {
                    return new GuiSatchelFilter(player.field_71071_by, new ContainerSatchelFilter(player.func_184614_ca(), player.field_71071_by));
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
            case 16: {
                if (ItemHelper.isPlayerHoldingMainhand((Item)TEItems.itemSatchel, player)) {
                    return new ContainerSatchel(player.func_184614_ca(), player.field_71071_by);
                }
                return null;
            }
            case 17: {
                if (ItemHelper.isPlayerHoldingMainhand((Item)TEItems.itemSatchel, player)) {
                    return new ContainerSatchelFilter(player.func_184614_ca(), player.field_71071_by);
                }
                return null;
            }
            default: {
                return null;
            }
        }
    }
}
