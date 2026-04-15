// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal.conveyors;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;

public class ConveyorDrop extends ConveyorBasic
{
    public static ResourceLocation texture_on;
    public static ResourceLocation texture_off;
    
    @Override
    public void handleInsertion(final TileEntity tile, final EntityItem entity, final EnumFacing facing, final ConveyorHandler.ConveyorDirection conDir, final double distX, final double distZ) {
        final BlockPos posDown = tile.func_174877_v().func_177977_b();
        final TileEntity inventoryTile = tile.func_145831_w().func_175625_s(posDown);
        final boolean contact = Math.abs((facing.func_176740_k() == EnumFacing.Axis.Z) ? (tile.func_174877_v().func_177952_p() + 0.5 - entity.field_70161_v) : (tile.func_174877_v().func_177958_n() + 0.5 - entity.field_70165_t)) < 0.2;
        if (contact && inventoryTile != null && !(inventoryTile instanceof ConveyorHandler.IConveyorTile)) {
            if (!tile.func_145831_w().field_72995_K) {
                final ItemStack stack = entity.func_92059_d();
                if (!stack.func_190926_b()) {
                    final ItemStack ret = ApiUtils.insertStackIntoInventory(inventoryTile, stack, EnumFacing.UP);
                    if (ret.func_190926_b()) {
                        entity.func_70106_y();
                    }
                    else if (ret.func_190916_E() < stack.func_190916_E()) {
                        entity.func_92058_a(ret);
                    }
                }
            }
        }
        else if (contact && this.isEmptySpace(tile.func_145831_w(), posDown, inventoryTile)) {
            entity.field_70159_w = 0.0;
            entity.field_70179_y = 0.0;
            entity.func_70107_b(tile.func_174877_v().func_177958_n() + 0.5, tile.func_174877_v().func_177956_o() - 0.5, tile.func_174877_v().func_177952_p() + 0.5);
            if (!(inventoryTile instanceof ConveyorHandler.IConveyorTile)) {
                ConveyorHandler.revertMagnetSupression((Entity)entity, (ConveyorHandler.IConveyorTile)tile);
            }
        }
        else {
            super.handleInsertion(tile, entity, facing, conDir, distX, distZ);
        }
    }
    
    boolean isEmptySpace(final World world, final BlockPos pos, final TileEntity tile) {
        if (world.func_175623_d(pos)) {
            return true;
        }
        if (tile instanceof ConveyorHandler.IConveyorTile) {
            return true;
        }
        final IBlockState state = world.func_180495_p(pos);
        return state.func_177230_c() instanceof BlockTrapDoor && (boolean)state.func_177229_b((IProperty)BlockTrapDoor.field_176283_b);
    }
    
    @Override
    public ResourceLocation getActiveTexture() {
        return ConveyorDrop.texture_on;
    }
    
    @Override
    public ResourceLocation getInactiveTexture() {
        return ConveyorDrop.texture_off;
    }
    
    static {
        ConveyorDrop.texture_on = new ResourceLocation("immersiveengineering:blocks/conveyor_dropper");
        ConveyorDrop.texture_off = new ResourceLocation("immersiveengineering:blocks/conveyor_dropper_off");
    }
}
