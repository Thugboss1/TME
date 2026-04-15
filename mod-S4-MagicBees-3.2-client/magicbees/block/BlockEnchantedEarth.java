// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.block;

import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockEnchantedEarth extends Block
{
    public BlockEnchantedEarth() {
        super(Material.field_151578_c);
        this.func_149675_a(true);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random random) {
        Block block = world.func_180495_p(pos.func_177984_a()).func_177230_c();
        if (block.func_149653_t()) {
            world.func_180497_b(pos.func_177984_a(), block, 0, 0);
        }
        if (random.nextInt(2) == 0) {
            final int newX = pos.func_177958_n() + (random.nextInt(3) - 1);
            final int newY = pos.func_177956_o() + 1;
            final int newZ = pos.func_177952_p() + (random.nextInt(3) - 1);
            final BlockPos newPos = new BlockPos(newX, newY, newZ);
            block = world.func_180495_p(newPos).func_177230_c();
            if (block.func_149653_t()) {
                world.func_180497_b(newPos, block, random.nextInt(5) + 1, 0);
            }
        }
    }
    
    public boolean canSustainPlant(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, final BlockPos pos, @Nonnull final EnumFacing direction, final IPlantable plantable) {
        return true;
    }
}
