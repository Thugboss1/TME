// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.block.BlockFramingTable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemFramingTable extends ItemBlock
{
    public ItemFramingTable(final Block block) {
        super(block);
        this.func_77656_e(0);
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, EnumFacing side, final float hitX, final float hitY, final float hitZ, IBlockState newState) {
        newState = newState.func_177226_a((IProperty)BlockFramingTable.RIGHT_SIDE, (Comparable)true);
        if (side == EnumFacing.DOWN) {
            return false;
        }
        if (side == EnumFacing.UP) {
            side = EnumFacing.func_176733_a((double)player.field_70177_z).func_176734_d();
        }
        newState = newState.func_177226_a((IProperty)BlockFramingTable.FACING, (Comparable)side);
        int xOff = 0;
        int zOff = 0;
        if (side == EnumFacing.NORTH) {
            xOff = 1;
        }
        if (side == EnumFacing.SOUTH) {
            xOff = -1;
        }
        if (side == EnumFacing.WEST) {
            zOff = -1;
        }
        if (side == EnumFacing.EAST) {
            zOff = 1;
        }
        if (!world.func_175623_d(pos) || !world.func_175623_d(pos.func_177982_a(0, 1, 0))) {
            return false;
        }
        if (!world.func_175623_d(pos.func_177982_a(xOff, 0, zOff)) || !world.func_175623_d(pos.func_177982_a(xOff, 1, zOff))) {
            if (side == EnumFacing.NORTH || side == EnumFacing.SOUTH) {
                xOff *= -1;
            }
            if (side == EnumFacing.WEST || side == EnumFacing.EAST) {
                zOff *= -1;
            }
            if (!world.func_175623_d(pos.func_177982_a(xOff, 0, zOff)) || !world.func_175623_d(pos.func_177982_a(xOff, 1, zOff))) {
                return false;
            }
            newState = newState.func_177226_a((IProperty)BlockFramingTable.RIGHT_SIDE, (Comparable)false);
        }
        if (!world.func_180501_a(pos, newState, 3)) {
            return false;
        }
        final IBlockState altState = newState.func_177226_a((IProperty)BlockFramingTable.RIGHT_SIDE, (Comparable)!(boolean)newState.func_177229_b((IProperty)BlockFramingTable.RIGHT_SIDE));
        if (!world.func_180501_a(pos.func_177982_a(xOff, 0, zOff), altState, 3)) {
            world.func_175698_g(pos);
            return false;
        }
        if (world.func_180495_p(pos).func_177230_c() == this.field_150939_a) {
            this.field_150939_a.func_180633_a(world, pos, newState, (EntityLivingBase)player, stack);
        }
        return true;
    }
}
