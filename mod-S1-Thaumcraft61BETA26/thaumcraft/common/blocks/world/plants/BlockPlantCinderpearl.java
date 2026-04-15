// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.blocks.world.plants;

import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import thaumcraft.common.config.ConfigItems;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockBush;

public class BlockPlantCinderpearl extends BlockBush
{
    public BlockPlantCinderpearl() {
        super(Material.field_151585_k);
        this.func_149663_c("cinderpearl");
        this.setRegistryName("thaumcraft", "cinderpearl");
        this.func_149647_a(ConfigItems.TABTC);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149715_a(0.5f);
    }
    
    protected boolean func_185514_i(final IBlockState state) {
        return state.func_177230_c() == Blocks.field_150354_m || state.func_177230_c() == Blocks.field_150346_d || state.func_177230_c() == Blocks.field_150406_ce || state.func_177230_c() == Blocks.field_150405_ch;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Desert;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        if (rand.nextBoolean()) {
            final float xr = pos.func_177958_n() + 0.5f + (rand.nextFloat() - rand.nextFloat()) * 0.1f;
            final float yr = pos.func_177956_o() + 0.6f + (rand.nextFloat() - rand.nextFloat()) * 0.1f;
            final float zr = pos.func_177952_p() + 0.5f + (rand.nextFloat() - rand.nextFloat()) * 0.1f;
            world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)xr, (double)yr, (double)zr, 0.0, 0.0, 0.0, new int[0]);
            world.func_175688_a(EnumParticleTypes.FLAME, (double)xr, (double)yr, (double)zr, 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }
}
