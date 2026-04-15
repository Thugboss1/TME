// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.gui;

import net.minecraft.client.multiplayer.WorldClient;
import WayofTime.bloodmagic.item.inventory.ContainerHolding;
import WayofTime.bloodmagic.item.inventory.InventoryHolding;
import WayofTime.bloodmagic.tile.container.ContainerAlchemyTable;
import WayofTime.bloodmagic.tile.TileAlchemyTable;
import WayofTime.bloodmagic.tile.container.ContainerMasterRoutingNode;
import WayofTime.bloodmagic.tile.routing.TileMasterRoutingNode;
import WayofTime.bloodmagic.tile.container.ContainerItemRoutingNode;
import WayofTime.bloodmagic.tile.routing.TileFilteredRoutingNode;
import WayofTime.bloodmagic.tile.container.ContainerSoulForge;
import WayofTime.bloodmagic.tile.TileSoulForge;
import net.minecraft.inventory.IInventory;
import WayofTime.bloodmagic.tile.container.ContainerTeleposer;
import WayofTime.bloodmagic.tile.TileTeleposer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public Object getServerGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        switch (id) {
            case 0: {
                return new ContainerTeleposer(player.field_71071_by, (IInventory)world.func_175625_s(pos));
            }
            case 1: {
                return new ContainerSoulForge(player.field_71071_by, (IInventory)world.func_175625_s(pos));
            }
            case 2: {
                return new ContainerItemRoutingNode(player.field_71071_by, (IInventory)world.func_175625_s(pos));
            }
            case 3: {
                return new ContainerMasterRoutingNode(player.field_71071_by, (IInventory)world.func_175625_s(pos));
            }
            case 4: {
                return new ContainerAlchemyTable(player.field_71071_by, (IInventory)world.func_175625_s(pos));
            }
            case 5: {
                return new ContainerHolding(player, new InventoryHolding(player.func_184614_ca()));
            }
            default: {
                return null;
            }
        }
    }
    
    public Object getClientGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (world instanceof WorldClient) {
            final BlockPos pos = new BlockPos(x, y, z);
            switch (id) {
                case 0: {
                    return new GuiTeleposer(player.field_71071_by, (IInventory)world.func_175625_s(pos));
                }
                case 1: {
                    return new GuiSoulForge(player.field_71071_by, (IInventory)world.func_175625_s(pos));
                }
                case 2: {
                    return new GuiItemRoutingNode(player.field_71071_by, (IInventory)world.func_175625_s(pos));
                }
                case 3: {
                    return new GuiMasterRoutingNode(player.field_71071_by, (IInventory)world.func_175625_s(pos));
                }
                case 4: {
                    return new GuiAlchemyTable(player.field_71071_by, (IInventory)world.func_175625_s(pos));
                }
                case 5: {
                    return new GuiHolding(player, new InventoryHolding(player.func_184614_ca()));
                }
            }
        }
        return null;
    }
}
