// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.arboriculture.tiles.TileTreeContainer;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockContainer;

public abstract class BlockTreeContainer extends BlockContainer
{
    protected BlockTreeContainer(final Material material) {
        super(material);
        this.func_149675_a(true);
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (rand.nextFloat() > 0.1) {
            return;
        }
        final TileTreeContainer tile = TileUtil.getTile((IBlockAccess)world, pos, TileTreeContainer.class);
        if (tile == null) {
            return;
        }
        tile.onBlockTick(world, pos, state, rand);
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
}
