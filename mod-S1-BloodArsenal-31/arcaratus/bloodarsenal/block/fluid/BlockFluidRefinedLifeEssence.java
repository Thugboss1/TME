// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block.fluid;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalBlocks;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockFluidRefinedLifeEssence extends BlockFluidClassic
{
    public BlockFluidRefinedLifeEssence(final String name) {
        super(RegistrarBloodArsenalBlocks.FLUID_REFINED_LIFE_ESSENCE, Material.field_151586_h);
        this.func_149663_c("bloodarsenal.fluid." + name);
        this.setRegistryName(name);
        RegistrarBloodArsenalBlocks.FLUID_REFINED_LIFE_ESSENCE.setBlock((Block)this);
    }
    
    public boolean canDisplace(final IBlockAccess world, final BlockPos blockPos) {
        return !world.func_180495_p(blockPos).func_185904_a().func_76224_d() && super.canDisplace(world, blockPos);
    }
    
    public boolean displaceIfPossible(final World world, final BlockPos blockPos) {
        return !world.func_180495_p(blockPos).func_185904_a().func_76224_d() && super.displaceIfPossible(world, blockPos);
    }
}
