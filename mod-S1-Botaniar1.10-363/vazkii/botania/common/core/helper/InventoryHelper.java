// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.helper;

import net.minecraft.block.Block;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.common.block.tile.TileSimpleInventory;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.api.corporea.InvWithLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class InventoryHelper
{
    public static InvWithLocation getInventoryWithLocation(final World world, final BlockPos pos, final EnumFacing side) {
        final IItemHandler ret = getInventory(world, pos, side);
        if (ret == null) {
            return null;
        }
        return new InvWithLocation(ret, world, pos);
    }
    
    public static IItemHandler getInventory(final World world, final BlockPos pos, final EnumFacing side) {
        final TileEntity te = world.func_175625_s(pos);
        if (te == null) {
            return null;
        }
        IItemHandler ret = te.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side) ? ((IItemHandler)te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) : null;
        if (ret == null && te.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
            ret = (IItemHandler)te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        }
        return ret;
    }
    
    public static void dropInventory(final TileSimpleInventory inv, final World world, final IBlockState state, final BlockPos pos) {
        if (inv != null) {
            for (int j1 = 0; j1 < inv.getSizeInventory(); ++j1) {
                final ItemStack itemstack = inv.getItemHandler().getStackInSlot(j1);
                if (!itemstack.func_190926_b()) {
                    net.minecraft.inventory.InventoryHelper.func_180173_a(world, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), itemstack);
                }
            }
            world.func_175666_e(pos, state.func_177230_c());
        }
    }
    
    public static void withdrawFromInventory(final TileSimpleInventory inv, final EntityPlayer player) {
        for (int i = inv.getSizeInventory() - 1; i >= 0; --i) {
            final ItemStack stackAt = inv.getItemHandler().getStackInSlot(i);
            if (!stackAt.func_190926_b()) {
                final ItemStack copy = stackAt.func_77946_l();
                ItemHandlerHelper.giveItemToPlayer(player, copy);
                inv.getItemHandler().setStackInSlot(i, ItemStack.field_190927_a);
                player.field_70170_p.func_175666_e(inv.func_174877_v(), (Block)null);
                break;
            }
        }
    }
}
