// 
// Decompiled by Procyon v0.6.0
// 

package primetoxinz.coralreef;

import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenReef extends WorldGenerator
{
    private final IBlockState state;
    
    public WorldGenReef(final IBlockState state) {
        this.state = state;
    }
    
    public boolean func_180709_b(final World worldIn, final Random rand, final BlockPos pos) {
        if (isOceanFloor(worldIn, pos) && rand.nextDouble() <= CoralReef.ConfigHandler.reef.reefSparsity) {
            worldIn.func_175656_a(pos, this.state);
            if (rand.nextDouble() <= CoralReef.ConfigHandler.reef.coralSparsity) {
                CoralReef.CORAL.placeAt(worldIn, pos.func_177984_a());
            }
        }
        return true;
    }
    
    public static boolean isMaterial(final Material material, final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_185904_a() == material;
    }
    
    public static boolean isOceanFloor(final World world, final BlockPos pos) {
        return isMaterial(Material.field_151586_h, world, pos.func_177981_b(1)) && isMaterial(Material.field_151586_h, world, pos.func_177981_b(2)) && !isMaterial(Material.field_151586_h, world, pos);
    }
}
