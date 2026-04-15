// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.blocks;

import forestry.api.core.EnumTemperature;
import javax.annotation.Nullable;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.render.ParticleRender;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.climatology.tiles.TileHabitatFormer;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import forestry.core.blocks.IColoredBlock;
import forestry.core.blocks.BlockBase;

public class BlockHabitatFormer extends BlockBase<BlockTypeClimatology> implements IColoredBlock
{
    public BlockHabitatFormer() {
        super(BlockTypeClimatology.HABITAT_FORMER);
        this.func_149711_c(1.0f);
        this.setHarvestLevel("pickaxe", 0);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        final TileHabitatFormer former = TileUtil.getTile((IBlockAccess)worldIn, pos, TileHabitatFormer.class);
        if (former != null) {
            ParticleRender.addClimateParticles(worldIn, pos, rand, former.getTemperature(), former.getHumidity());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @Override
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        if (worldIn == null || pos == null) {
            return 9511479;
        }
        final TileHabitatFormer former = TileUtil.getTile(worldIn, pos, TileHabitatFormer.class);
        if (former != null) {
            final EnumTemperature temperature = former.getTemperature();
            return temperature.color;
        }
        return 9511479;
    }
}
