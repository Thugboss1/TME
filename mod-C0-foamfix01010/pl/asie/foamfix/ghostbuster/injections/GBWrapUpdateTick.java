// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.ghostbuster.injections;

import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class GBWrapUpdateTick extends Block
{
    public GBWrapUpdateTick(final Material blockMaterialIn, final MapColor blockMapColorIn) {
        super(blockMaterialIn, blockMapColorIn);
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (worldIn.func_175697_a(pos, 1)) {
            this.updateTick_foamfix_old(worldIn, pos, state, rand);
        }
    }
    
    public void updateTick_foamfix_old(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
    }
}
