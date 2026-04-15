// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.mob.MobDetectorTile;

public class MobDetectorBlock extends CustomAreaOrientedBlock<MobDetectorTile>
{
    public MobDetectorBlock() {
        super("mob_detector", MobDetectorTile.class, Material.field_151576_e, 100, 10, RangeType.FRONT, 5, 1, true);
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, @Nullable final EnumFacing side) {
        if (world.func_175625_s(pos) != null && world.func_175625_s(pos) instanceof MobDetectorTile) {
            final MobDetectorTile tile = (MobDetectorTile)world.func_175625_s(pos);
            return side == null || side.equals((Object)tile.getFacing().func_176734_d());
        }
        return true;
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        if (blockAccess.func_175625_s(pos) != null && blockAccess.func_175625_s(pos) instanceof MobDetectorTile) {
            final MobDetectorTile tile = (MobDetectorTile)blockAccess.func_175625_s(pos);
            if (side.equals((Object)tile.getFacing().func_176734_d())) {
                return tile.getRedstoneSignal();
            }
        }
        return super.func_176211_b(blockState, blockAccess, pos, side);
    }
    
    public int func_176211_b(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        if (blockAccess.func_175625_s(pos) != null && blockAccess.func_175625_s(pos) instanceof MobDetectorTile) {
            final MobDetectorTile tile = (MobDetectorTile)blockAccess.func_175625_s(pos);
            if (side.equals((Object)tile.getFacing().func_176734_d())) {
                return tile.getRedstoneSignal();
            }
        }
        return super.func_176211_b(blockState, blockAccess, pos, side);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "ppp", "rcr", "imi", 'p', ItemRegistry.plastic, 'r', Items.field_151107_aW, 'c', Items.field_151132_bS, 'i', Blocks.field_190976_dk, 'm', MachineCaseItem.INSTANCE);
    }
    
    public BookCategory getCategory() {
        return BookCategory.MOB;
    }
}
