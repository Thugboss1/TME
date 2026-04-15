// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.block;

import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import slimeknights.tconstruct.smeltery.tileentity.TileSmeltery;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;

public class BlockSmelteryController extends BlockMultiblockController
{
    public BlockSmelteryController() {
        super(Material.field_151576_e);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabSmeltery);
        this.func_149711_c(3.0f);
        this.func_149752_b(20.0f);
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    @Nonnull
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        return (TileEntity)new TileSmeltery();
    }
    
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        if (this.isActive((IBlockAccess)world, pos)) {
            final EnumFacing enumfacing = (EnumFacing)state.func_177229_b((IProperty)BlockSmelteryController.FACING);
            final double d0 = pos.func_177958_n() + 0.5;
            final double d2 = pos.func_177956_o() + 0.5 + rand.nextFloat() * 6.0f / 16.0f;
            final double d3 = pos.func_177952_p() + 0.5;
            final double d4 = 0.52;
            final double d5 = rand.nextDouble() * 0.6 - 0.3;
            this.spawnFireParticles(world, enumfacing, d0, d2, d3, d4, d5);
        }
    }
}
