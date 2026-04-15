// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui;

import cofh.thermaldynamics.duct.Attachment;
import net.minecraft.tileentity.TileEntity;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import cofh.core.block.TileCore;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static final int TILE_ID = 0;
    public static final int TILE_CONFIG_ID = 1;
    public static final int TILE_ATTACHMENT_ID = 10;
    
    public Object getClientGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final TileEntity tile = world.func_175625_s(new BlockPos(x, y, z));
        switch (id) {
            case 0: {
                if (tile instanceof TileCore) {
                    return ((TileCore)tile).getGuiClient(player.field_71071_by);
                }
                return null;
            }
            case 1: {
                if (tile instanceof TileCore) {
                    return ((TileCore)tile).getConfigGuiClient(player.field_71071_by);
                }
                return null;
            }
            default: {
                if (id >= 10 && id <= 15 && tile instanceof TileGrid) {
                    final Attachment attachment = ((TileGrid)tile).getAttachment(id - 10);
                    if (attachment != null) {
                        return attachment.getGuiClient(player.field_71071_by);
                    }
                }
                return null;
            }
        }
    }
    
    public Object getServerGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final TileEntity tile = world.func_175625_s(new BlockPos(x, y, z));
        switch (id) {
            case 0: {
                if (tile instanceof TileCore) {
                    return ((TileCore)tile).getGuiServer(player.field_71071_by);
                }
                return null;
            }
            case 1: {
                if (tile instanceof TileCore) {
                    return ((TileCore)tile).getConfigGuiServer(player.field_71071_by);
                }
                return null;
            }
            default: {
                if (id >= 10 && id <= 15 && tile instanceof TileGrid) {
                    final Attachment attachment = ((TileGrid)tile).getAttachment(id - 10);
                    if (attachment != null) {
                        return attachment.getGuiServer(player.field_71071_by);
                    }
                }
                return null;
            }
        }
    }
}
