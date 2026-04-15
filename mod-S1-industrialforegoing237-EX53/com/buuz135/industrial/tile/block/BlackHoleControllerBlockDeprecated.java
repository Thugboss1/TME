// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import com.buuz135.industrial.book.BookCategory;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.misc.BlackHoleControllerTile;

public class BlackHoleControllerBlockDeprecated extends CustomOrientedBlock<BlackHoleControllerTile>
{
    public BlackHoleControllerBlockDeprecated() {
        super("black_hole_controller", BlackHoleControllerTile.class, Material.field_151576_e, 0, 0);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapelessRecipe("black_hole_controller_deprecated", new ItemStack((Block)BlockRegistry.blackHoleControllerBlock), new ItemStack((Block)this));
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntity t = worldIn.func_175625_s(pos);
        if (t instanceof BlackHoleControllerTile) {
            ((BlackHoleControllerTile)t).dropItems();
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public BookCategory getCategory() {
        return BookCategory.STORAGE;
    }
}
