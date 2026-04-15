// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.decor;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockFence;
import net.minecraft.init.Blocks;
import forestry.arboriculture.ModuleArboriculture;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.ColorizerFoliage;
import forestry.api.arboriculture.EnumLeafType;
import forestry.api.core.Tabs;
import net.minecraft.block.material.Material;
import forestry.core.blocks.IColoredBlock;
import net.minecraft.block.Block;

public class BlockHedge extends Block implements IBlockFence, IColoredBlock
{
    public BlockHedge() {
        super(Material.field_151584_j);
        this.func_149647_a(Tabs.tabArboriculture);
        this.setRegistryName("hedge");
    }
    
    @SideOnly(Side.CLIENT)
    public static int getColor(final int meta) {
        final EnumLeafType type = EnumLeafType.values()[meta % 6];
        if (type == EnumLeafType.CONIFERS) {
            return ColorizerFoliage.func_77466_a();
        }
        final double d0 = 0.5;
        final double d2 = 1.0;
        return ColorizerFoliage.func_77470_a(0.5, 1.0);
    }
    
    public void func_185477_a(final IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean p_185477_7_) {
        final boolean connectNegZ = this.canConnectFenceTo((IBlockAccess)world, pos.func_177978_c());
        final boolean connectPosZ = this.canConnectFenceTo((IBlockAccess)world, pos.func_177968_d());
        final boolean connectNegX = this.canConnectFenceTo((IBlockAccess)world, pos.func_177976_e());
        final boolean connectPosX = this.canConnectFenceTo((IBlockAccess)world, pos.func_177974_f());
        float f = 0.25f;
        float f2 = 0.75f;
        float f3 = 0.25f;
        float f4 = 0.75f;
        if (connectNegZ) {
            f3 = 0.0f;
        }
        if (connectPosZ) {
            f4 = 1.0f;
        }
        if (connectNegZ || connectPosZ) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB((double)f, 0.0, (double)f3, (double)f2, 1.5, (double)f4));
        }
        f3 = 0.25f;
        f4 = 0.75f;
        if (connectNegX) {
            f = 0.0f;
        }
        if (connectPosX) {
            f2 = 1.0f;
        }
        if (connectNegX || connectPosX || (!connectNegZ && !connectPosZ)) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB((double)f, 0.0, (double)f3, (double)f2, 1.5, (double)f4));
        }
        if (connectNegZ) {
            f3 = 0.0f;
        }
        if (connectPosZ) {
            f4 = 1.0f;
        }
        func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB((double)f, 0.0, (double)f3, (double)f2, 1.0, (double)f4));
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final boolean connectNegZ = this.canConnectFenceTo(world, pos.func_177978_c());
        final boolean connectPosZ = this.canConnectFenceTo(world, pos.func_177968_d());
        final boolean connectNegX = this.canConnectFenceTo(world, pos.func_177976_e());
        final boolean connectPosX = this.canConnectFenceTo(world, pos.func_177974_f());
        float f = 0.25f;
        float f2 = 0.75f;
        float f3 = 0.25f;
        float f4 = 0.75f;
        if (connectNegZ) {
            f3 = 0.0f;
        }
        if (connectPosZ) {
            f4 = 1.0f;
        }
        if (connectNegX) {
            f = 0.0f;
        }
        if (connectPosX) {
            f2 = 1.0f;
        }
        return new AxisAlignedBB((double)f, 0.0, (double)f3, (double)f2, 1.0, (double)f4);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176205_b(final IBlockAccess worldIn, final BlockPos pos) {
        return false;
    }
    
    public boolean canConnectFenceTo(final IBlockAccess world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        return block == this || this.canConnectTo(world, pos) || block.isLeaves(state, world, pos) || (state.func_185904_a().func_76218_k() && state.func_185917_h() && state.func_185904_a() != Material.field_151572_C);
    }
    
    private boolean canConnectTo(final IBlockAccess worldIn, final BlockPos pos) {
        final IBlockState state = worldIn.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (ModuleArboriculture.validFences.contains(block)) {
            return true;
        }
        if (block != Blocks.field_180401_cv) {
            final Material blockMaterial = state.func_185904_a();
            if (block instanceof BlockFence || block instanceof BlockFenceGate || block instanceof IBlockFence) {
                return blockMaterial == this.field_149764_J;
            }
            if (blockMaterial.func_76218_k() && state.func_185917_h() && blockMaterial != Material.field_151572_C) {
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    private EnumLeafType getType(final int meta) {
        return EnumLeafType.values()[meta % 8];
    }
    
    private boolean isFull(final int meta) {
        return meta / 8 > 0;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (int i = 0; i < 6; ++i) {
            for (int f = 0; f < 2; ++f) {
                list.add((Object)new ItemStack((Block)this, 1, i + f * 8));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess world, @Nullable final BlockPos pos, final int tintIndex) {
        return getColor(this.func_176201_c(state));
    }
}
