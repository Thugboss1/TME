// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import forestry.api.core.ForestryAPI;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static void openGui(final EntityPlayer entityplayer, final IGuiHandlerEntity guiHandler) {
        openGui(entityplayer, guiHandler, (short)0);
    }
    
    public static void openGui(final EntityPlayer entityplayer, final IGuiHandlerEntity guiHandler, final short data) {
        final int guiData = encodeGuiData(guiHandler, data);
        entityplayer.openGui(ForestryAPI.instance, guiData, entityplayer.field_70170_p, guiHandler.getIdOfEntity(), 0, 0);
    }
    
    public static void openGui(final EntityPlayer entityplayer, final IGuiHandlerItem guiHandler) {
        openGui(entityplayer, guiHandler, (short)0);
    }
    
    public static void openGui(final EntityPlayer entityplayer, final IGuiHandlerItem guiHandler, final short data) {
        final int guiData = encodeGuiData(guiHandler, data);
        entityplayer.openGui(ForestryAPI.instance, guiData, entityplayer.field_70170_p, 0, 0, 0);
    }
    
    public static void openGui(final EntityPlayer entityplayer, final IGuiHandlerTile guiHandler) {
        openGui(entityplayer, guiHandler, (short)0);
    }
    
    public static void openGui(final EntityPlayer entityplayer, final IGuiHandlerTile guiHandler, final short data) {
        final int guiData = encodeGuiData(guiHandler, data);
        final BlockPos coordinates = guiHandler.getCoordinates();
        entityplayer.openGui(ForestryAPI.instance, guiData, entityplayer.field_70170_p, coordinates.func_177958_n(), coordinates.func_177956_o(), coordinates.func_177952_p());
    }
    
    private static int encodeGuiData(final IGuiHandlerForestry guiHandler, final short data) {
        final GuiId guiId = GuiIdRegistry.getGuiIdForGuiHandler(guiHandler);
        return data << 16 | guiId.getId();
    }
    
    @Nullable
    private static GuiId decodeGuiID(final int guiData) {
        final int guiId = guiData & 0xFF;
        return GuiIdRegistry.getGuiId(guiId);
    }
    
    private static short decodeGuiData(final int guiId) {
        return (short)(guiId >> 16);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public Object getClientGuiElement(final int guiData, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final GuiId guiId = decodeGuiID(guiData);
        if (guiId == null) {
            return null;
        }
        final short data = decodeGuiData(guiData);
        final BlockPos pos = new BlockPos(x, y, z);
        switch (guiId.getGuiType()) {
            case Item: {
                for (final EnumHand hand : EnumHand.values()) {
                    final ItemStack heldItem = player.func_184586_b(hand);
                    if (!heldItem.func_190926_b()) {
                        final Item item = heldItem.func_77973_b();
                        if (guiId.getGuiHandlerClass().isInstance(item)) {
                            return ((IGuiHandlerItem)item).getGui(player, heldItem, data);
                        }
                    }
                }
                break;
            }
            case Tile: {
                final TileEntity tileEntity = TileUtil.getTile((IBlockAccess)world, pos);
                if (guiId.getGuiHandlerClass().isInstance(tileEntity)) {
                    return ((IGuiHandlerTile)tileEntity).getGui(player, data);
                }
                break;
            }
            case Entity: {
                final Entity entity = world.func_73045_a(x);
                if (guiId.getGuiHandlerClass().isInstance(entity)) {
                    return ((IGuiHandlerEntity)entity).getGui(player, data);
                }
                break;
            }
        }
        return null;
    }
    
    @Nullable
    public Object getServerGuiElement(final int guiData, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final GuiId guiId = decodeGuiID(guiData);
        if (guiId == null) {
            return null;
        }
        final short data = decodeGuiData(guiData);
        final BlockPos pos = new BlockPos(x, y, z);
        switch (guiId.getGuiType()) {
            case Item: {
                for (final EnumHand hand : EnumHand.values()) {
                    final ItemStack heldItem = player.func_184586_b(hand);
                    if (!heldItem.func_190926_b()) {
                        final Item item = heldItem.func_77973_b();
                        if (guiId.getGuiHandlerClass().isInstance(item)) {
                            return ((IGuiHandlerItem)item).getContainer(player, heldItem, data);
                        }
                    }
                }
                break;
            }
            case Tile: {
                final TileEntity tileEntity = TileUtil.getTile((IBlockAccess)world, pos);
                if (guiId.getGuiHandlerClass().isInstance(tileEntity)) {
                    return ((IGuiHandlerTile)tileEntity).getContainer(player, data);
                }
                break;
            }
            case Entity: {
                final Entity entity = world.func_73045_a(x);
                if (guiId.getGuiHandlerClass().isInstance(entity)) {
                    return ((IGuiHandlerEntity)entity).getContainer(player, data);
                }
                break;
            }
        }
        return null;
    }
}
