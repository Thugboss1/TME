// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;

public class BlockIEScaffoldSlab<E extends Enum<E> & IBlockEnum> extends BlockIESlab<E>
{
    public BlockIEScaffoldSlab(final String name, final Material material, final PropertyEnum property) {
        super(name, material, property);
        this.setBlockLayer(BlockRenderLayer.CUTOUT_MIPPED);
    }
    
    @Override
    public void func_185477_a(final IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean p_185477_7_) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityIESlab) {
            final int type = ((TileEntityIESlab)te).slabType;
            if (type == 0) {
                func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.5, 0.9375));
            }
            else if (type == 1) {
                func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB(0.0625, 0.5, 0.0625, 0.9375, 1.0, 0.9375));
            }
            else {
                func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 1.0, 0.9375));
            }
        }
        else {
            func_185492_a(pos, entityBox, (List)collidingBoxes, new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.5, 0.9375));
        }
    }
    
    @Override
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityIESlab)) {
            return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);
        }
        final int type = ((TileEntityIESlab)te).slabType;
        if (type == 0) {
            return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0);
        }
        if (type == 1) {
            return new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 1.0);
        }
        return BlockIEScaffoldSlab.field_185505_j;
    }
    
    @Override
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        super.func_180634_a(worldIn, pos, state, entityIn);
        if (entityIn instanceof EntityLivingBase && !((EntityLivingBase)entityIn).func_70617_f_() && this.isLadder(state, (IBlockAccess)worldIn, pos, (EntityLivingBase)entityIn)) {
            final float f5 = 0.15f;
            if (entityIn.field_70159_w < -f5) {
                entityIn.field_70159_w = -f5;
            }
            if (entityIn.field_70159_w > f5) {
                entityIn.field_70159_w = f5;
            }
            if (entityIn.field_70179_y < -f5) {
                entityIn.field_70179_y = -f5;
            }
            if (entityIn.field_70179_y > f5) {
                entityIn.field_70179_y = f5;
            }
            entityIn.field_70143_R = 0.0f;
            if (entityIn.field_70181_x < -0.15) {
                entityIn.field_70181_x = -0.15;
            }
            if (entityIn.field_70181_x < 0.0 && entityIn instanceof EntityPlayer && entityIn.func_70093_af()) {
                entityIn.field_70181_x = 0.0;
                return;
            }
            if (entityIn.field_70123_F) {
                entityIn.field_70181_x = 0.2;
            }
        }
    }
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        final TileEntity te = world.func_175625_s(pos);
        return !(te instanceof TileEntityIESlab) || ((TileEntityIESlab)te).slabType != 0 || entity.field_70163_u - pos.func_177956_o() < 0.5;
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
}
