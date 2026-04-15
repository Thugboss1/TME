// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.gui;

import net.minecraft.tileentity.TileEntity;
import cofh.thermalfoundation.gui.client.GuiLexiconTransmute;
import cofh.thermalfoundation.gui.container.ContainerLexiconTransmute;
import cofh.thermalfoundation.gui.client.GuiLexiconStudy;
import cofh.thermalfoundation.gui.container.ContainerLexiconStudy;
import net.minecraft.item.Item;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalfoundation.init.TFItems;
import cofh.core.block.TileCore;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static final int TILE_ID = 0;
    public static final int LEXICON_STUDY_ID = 1;
    public static final int LEXICON_TRANSMUTE_ID = 2;
    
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
                if (ItemHelper.isPlayerHoldingMainhand((Item)TFItems.itemTomeLexicon, player)) {
                    return new GuiLexiconStudy(player.field_71071_by, new ContainerLexiconStudy(player.func_184614_ca(), player.field_71071_by));
                }
                return null;
            }
            case 2: {
                if (ItemHelper.isPlayerHoldingMainhand((Item)TFItems.itemTomeLexicon, player)) {
                    return new GuiLexiconTransmute(player.field_71071_by, new ContainerLexiconTransmute(player.field_71071_by));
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
                if (ItemHelper.isPlayerHoldingMainhand((Item)TFItems.itemTomeLexicon, player)) {
                    return new ContainerLexiconStudy(player.func_184614_ca(), player.field_71071_by);
                }
                return null;
            }
            case 2: {
                if (ItemHelper.isPlayerHoldingMainhand((Item)TFItems.itemTomeLexicon, player)) {
                    return new ContainerLexiconTransmute(player.field_71071_by);
                }
                return null;
            }
            default: {
                return null;
            }
        }
    }
}
