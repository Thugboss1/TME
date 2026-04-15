// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.shared.block;

import net.minecraft.entity.EntityLiving;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import slimeknights.tconstruct.world.TinkerWorld;
import net.minecraft.util.EnumFacing;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.smeltery.block.BlockTinkerFluid;

public class BlockLiquidSlime extends BlockTinkerFluid
{
    public BlockLiquidSlime(final Fluid fluid, final Material material) {
        super(fluid, material);
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        final int oldLevel = (int)state.func_177229_b((IProperty)BlockLiquidSlime.LEVEL);
        super.func_180650_b(world, pos, state, rand);
        if (oldLevel > 0 && oldLevel == (int)state.func_177229_b((IProperty)BlockLiquidSlime.LEVEL)) {
            if (rand.nextFloat() > 0.6f) {
                final Block blockDown = world.func_180495_p(pos.func_177977_b()).func_177230_c();
                if (blockDown == Blocks.field_150346_d) {
                    for (final EnumFacing dir : EnumFacing.field_176754_o) {
                        final IBlockState state2 = world.func_180495_p(pos.func_177972_a(dir));
                        if (state2.func_177230_c() == this && (int)state2.func_177229_b((IProperty)BlockLiquidSlime.LEVEL) == (int)state.func_177229_b((IProperty)BlockLiquidSlime.LEVEL) - 1) {
                            final IBlockState dirt = world.func_180495_p(pos.func_177972_a(dir).func_177977_b());
                            if (dirt.func_177230_c() == TinkerWorld.slimeDirt) {
                                world.func_175656_a(pos.func_177977_b(), dirt);
                            }
                            if (dirt.func_177230_c() == TinkerWorld.slimeGrass) {
                                world.func_175656_a(pos.func_177977_b(), TinkerWorld.slimeGrass.getDirtState(dirt));
                            }
                        }
                    }
                }
            }
            world.func_180497_b(pos, (Block)this, 400 + rand.nextInt(200), 0);
        }
    }
    
    public boolean canCreatureSpawn(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return type == EntityLiving.SpawnPlacementType.IN_WATER || super.canCreatureSpawn(state, world, pos, type);
    }
}
