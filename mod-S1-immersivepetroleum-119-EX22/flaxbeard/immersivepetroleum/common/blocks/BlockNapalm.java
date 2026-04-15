// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks;

import java.util.ArrayList;
import java.util.List;
import flaxbeard.immersivepetroleum.common.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockFire;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;

public class BlockNapalm extends BlockIPFluid
{
    public BlockNapalm(final String name, final Fluid fluid, final Material material) {
        super(name, fluid, material);
    }
    
    public void func_176213_c(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final BlockPos notifyPos = pos.func_177972_a(facing);
            if (world.func_180495_p(notifyPos).func_177230_c() instanceof BlockFire || world.func_180495_p(notifyPos).func_185904_a() == Material.field_151581_o) {
                world.func_180501_a(pos, Blocks.field_150480_ab.func_176223_P(), 3);
                break;
            }
        }
        super.func_176213_c(world, pos, state);
    }
    
    public void func_189540_a(@Nonnull final IBlockState state, @Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final Block neighborBlock, @Nonnull final BlockPos neighbourPos) {
        if ((world.func_180495_p(neighbourPos).func_177230_c() instanceof BlockFire || world.func_180495_p(neighbourPos).func_185904_a() == Material.field_151581_o) && (!EventHandler.napalmPositions.containsKey(world) || !EventHandler.napalmPositions.get(world).contains(neighbourPos))) {
            this.processFire(world, pos);
        }
        super.func_189540_a(state, world, pos, neighborBlock, neighbourPos);
    }
    
    public void processFire(final World world, final BlockPos pos) {
        if (!EventHandler.napalmPositions.containsKey(world)) {
            EventHandler.napalmPositions.put(world, new ArrayList<BlockPos>());
        }
        EventHandler.napalmPositions.get(world).add(pos);
        world.func_180501_a(pos, Blocks.field_150480_ab.func_176223_P(), 3);
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final BlockPos notifyPos = pos.func_177972_a(facing);
            final Block block = world.func_180495_p(notifyPos).func_177230_c();
            if (block instanceof BlockNapalm) {
                EventHandler.napalmPositions.get(world).add(notifyPos);
            }
        }
    }
}
