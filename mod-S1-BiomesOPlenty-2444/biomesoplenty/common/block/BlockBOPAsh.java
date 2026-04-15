// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.block.material.MapColor;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;

public class BlockBOPAsh extends BlockBOPGeneric
{
    protected static final AxisAlignedBB COLLISION_BOX;
    
    public BlockBOPAsh() {
        super(Material.field_151595_p, SoundType.field_185855_h);
        this.func_149711_c(0.4f);
        this.setHarvestLevel("shovel", 0);
        this.func_149672_a(SoundType.field_185855_h);
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockBOPAsh.COLLISION_BOX;
    }
    
    public boolean isFireSource(final World world, final BlockPos pos, final EnumFacing side) {
        return side == EnumFacing.UP;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return BOPItems.ash;
    }
    
    public int func_149745_a(final Random random) {
        return 4;
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return MapColor.field_151646_E;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random random) {
        if (random.nextInt(2) == 0) {
            world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(pos.func_177958_n() + random.nextFloat()), (double)(pos.func_177956_o() + 1.1f), (double)(pos.func_177952_p() + random.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    static {
        COLLISION_BOX = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.875, 1.0);
    }
}
