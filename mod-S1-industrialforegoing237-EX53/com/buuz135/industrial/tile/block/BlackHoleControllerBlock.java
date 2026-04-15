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
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.misc.BlackHoleControllerTileReworked;

public class BlackHoleControllerBlock extends CustomOrientedBlock<BlackHoleControllerTileReworked>
{
    public BlackHoleControllerBlock() {
        super("black_hole_controller_reworked", BlackHoleControllerTileReworked.class, Material.field_151576_e, 0, 0);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pdp", "ece", "pmp", 'p', ItemRegistry.plastic, 'd', Blocks.field_150484_ah, 'e', ItemRegistry.pinkSlimeIngot, 'c', Blocks.field_150477_bB, 'm', MachineCaseItem.INSTANCE);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntity t = worldIn.func_175625_s(pos);
        if (t instanceof BlackHoleControllerTileReworked) {
            ((BlackHoleControllerTileReworked)t).dropItems();
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public BookCategory getCategory() {
        return BookCategory.STORAGE;
    }
}
