// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.world.ColorizerGrass;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class BlockColoring
{
    public static final IBlockColor FOLIAGE_COLORING;
    public static final IBlockColor GRASS_COLORING;
    public static final IItemColor BLOCK_ITEM_COLORING;
    
    static {
        FOLIAGE_COLORING = (IBlockColor)new IBlockColor() {
            public int func_186720_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int tintIndex) {
                return (world != null && pos != null) ? BiomeColorHelper.func_180287_b(world, pos) : ColorizerFoliage.func_77468_c();
            }
        };
        GRASS_COLORING = (IBlockColor)new IBlockColor() {
            @SideOnly(Side.CLIENT)
            public int func_186720_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int tintIndex) {
                return (world != null && pos != null) ? BiomeColorHelper.func_180286_a(world, pos) : ColorizerGrass.func_77480_a(0.5, 1.0);
            }
        };
        BLOCK_ITEM_COLORING = ((stack, tintIndex) -> {
            final IBlockState state = ((ItemBlock)stack.func_77973_b()).func_179223_d().func_176203_a(stack.func_77960_j());
            final IBlockColor blockColor = ((IBOPBlock)state.func_177230_c()).getBlockColor();
            return (blockColor == null) ? 16777215 : blockColor.func_186720_a(state, (IBlockAccess)null, (BlockPos)null, tintIndex);
        });
    }
}
