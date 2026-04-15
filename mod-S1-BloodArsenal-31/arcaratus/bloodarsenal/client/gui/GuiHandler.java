// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.client.gui;

import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.inventory.IInventory;
import arcaratus.bloodarsenal.tile.container.ContainerAltareAenigmatica;
import arcaratus.bloodarsenal.tile.TileAltareAenigmatica;
import arcaratus.bloodarsenal.item.inventory.ContainerAugmentedHolding;
import arcaratus.bloodarsenal.item.inventory.InventoryAugmentedHolding;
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
                return new ContainerAugmentedHolding(player, new InventoryAugmentedHolding(player.func_184614_ca()), player.func_184614_ca());
            }
            case 1: {
                return new ContainerAltareAenigmatica(player.field_71071_by, (IInventory)world.func_175625_s(pos));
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
                    return new GuiAugmentedHolding(player, new InventoryAugmentedHolding(player.func_184614_ca()));
                }
                case 1: {
                    return new GuiAltareAenigmatica(player.field_71071_by, (IInventory)world.func_175625_s(pos));
                }
            }
        }
        return null;
    }
}
