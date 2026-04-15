// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions;

import net.foxmcloud.draconicadditions.client.gui.GUIChaosInfuser;
import net.foxmcloud.draconicadditions.client.gui.GUIItemDrainer;
import net.foxmcloud.draconicadditions.client.gui.GUIChaosLiquefier;
import net.foxmcloud.draconicadditions.client.gui.GUIArmorGenerator;
import net.minecraft.tileentity.TileEntity;
import net.foxmcloud.draconicadditions.inventory.ContainerChaosInfuser;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileChaosInfuser;
import net.foxmcloud.draconicadditions.inventory.ContainerItemDrainer;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileItemDrainer;
import net.foxmcloud.draconicadditions.inventory.ContainerChaosLiquefier;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileChaosLiquefier;
import net.foxmcloud.draconicadditions.inventory.ContainerArmorGenerator;
import net.foxmcloud.draconicadditions.blocks.tileentity.TileArmorGenerator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GUIHandler implements IGuiHandler
{
    public static final GUIHandler instance;
    public static final int GUIID_ARMOR_GENERATOR = 0;
    public static final int GUIID_CHAOS_LIQUEFIER = 1;
    public static final int GUIID_ITEM_DRAINER = 2;
    public static final int GUIID_CHAOS_INFUSER = 3;
    
    public static void initialize() {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)DraconicAdditions.instance, (IGuiHandler)GUIHandler.instance);
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        final TileEntity tile = world.func_175625_s(pos);
        switch (ID) {
            case 0: {
                if (tile instanceof TileArmorGenerator) {
                    return new ContainerArmorGenerator(player, (TileArmorGenerator)tile);
                }
                break;
            }
            case 1: {
                if (tile instanceof TileChaosLiquefier) {
                    return new ContainerChaosLiquefier(player, (TileChaosLiquefier)tile);
                }
                break;
            }
            case 2: {
                if (tile instanceof TileItemDrainer) {
                    return new ContainerItemDrainer(player, (TileItemDrainer)tile);
                }
                break;
            }
            case 3: {
                if (tile instanceof TileChaosInfuser) {
                    return new ContainerChaosInfuser(player, (TileChaosInfuser)tile);
                }
                break;
            }
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        final TileEntity tile = world.func_175625_s(pos);
        switch (ID) {
            case 0: {
                if (tile instanceof TileArmorGenerator) {
                    return new GUIArmorGenerator(player, (TileArmorGenerator)tile);
                }
                break;
            }
            case 1: {
                if (tile instanceof TileChaosLiquefier) {
                    return new GUIChaosLiquefier(player, (TileChaosLiquefier)tile);
                }
                break;
            }
            case 2: {
                if (tile instanceof TileItemDrainer) {
                    return new GUIItemDrainer(player, (TileItemDrainer)tile);
                }
                break;
            }
            case 3: {
                if (tile instanceof TileChaosInfuser) {
                    return new GUIChaosInfuser(player, (TileChaosInfuser)tile);
                }
                break;
            }
        }
        return null;
    }
    
    static {
        instance = new GUIHandler();
    }
}
