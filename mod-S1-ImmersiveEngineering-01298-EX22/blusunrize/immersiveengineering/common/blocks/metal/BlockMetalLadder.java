// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.BlockRenderLayer;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;

public class BlockMetalLadder extends IELadderBlock<BlockTypes_MetalLadder>
{
    protected static final AxisAlignedBB[] LADDER_AABB;
    protected static final AxisAlignedBB[] FRAME_AABB;
    
    public BlockMetalLadder() {
        super("metal_ladder", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalLadder.class), ItemBlockIEBase.class, new Object[] { IEProperties.FACING_HORIZONTAL });
        this.func_149711_c(3.0f);
        this.func_149752_b(15.0f);
        this.setBlockLayer(BlockRenderLayer.CUTOUT_MIPPED);
        this.setAllNotNormalBlock();
        this.field_149786_r = 0;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        final int meta = this.func_176201_c(state);
        if (meta == 0) {
            return BlockFaceShape.UNDEFINED;
        }
        if (side.func_176740_k() == EnumFacing.Axis.Y) {
            return BlockFaceShape.BOWL;
        }
        return BlockFaceShape.SOLID;
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final int meta = this.func_176201_c(state);
        return meta != 0 && side.func_176740_k() != EnumFacing.Axis.Y && super.isSideSolid(state, world, pos, side);
    }
    
    public boolean func_176225_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public void func_185477_a(final IBlockState state, final World world, final BlockPos pos, final AxisAlignedBB entityBox, final List<AxisAlignedBB> collidingBoxes, @Nullable final Entity entityIn, final boolean p_185477_7_) {
        final int meta = this.func_176201_c(state);
        if (meta == 0) {
            func_185492_a(pos, entityBox, (List)collidingBoxes, this.func_185496_a(state, (IBlockAccess)world, pos));
        }
        else {
            final EnumFacing dir = ((TileEntityLadder)world.func_175625_s(pos)).getFacing();
            for (int i = 0; i < 4; ++i) {
                if (i == dir.func_176745_a() - 2) {
                    func_185492_a(pos, entityBox, (List)collidingBoxes, BlockMetalLadder.LADDER_AABB[i]);
                }
                else {
                    func_185492_a(pos, entityBox, (List)collidingBoxes, BlockMetalLadder.FRAME_AABB[i]);
                }
            }
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (this.func_176201_c(state) == 0) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof IEBlockInterfaces.IDirectionalTile) {
                final IEBlockInterfaces.IDirectionalTile directionalTile = (IEBlockInterfaces.IDirectionalTile)tileEntity;
                return BlockMetalLadder.LADDER_AABB[directionalTile.getFacing().func_176745_a() - 2];
            }
        }
        return super.func_185496_a(state, world, pos);
    }
    
    @Override
    public boolean canIEBlockBePlaced(final World world, final BlockPos pos, final IBlockState newState, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityPlayer player, final ItemStack stack) {
        return stack.func_77960_j() > 0 || this.canAttachTo(world, pos.func_177976_e(), side) || this.canAttachTo(world, pos.func_177974_f(), side) || this.canAttachTo(world, pos.func_177978_c(), side) || this.canAttachTo(world, pos.func_177968_d(), side);
    }
    
    public boolean canAttachTo(final World world, final BlockPos pos, final EnumFacing facing) {
        final IBlockState state = world.func_180495_p(pos);
        final boolean flag = func_193382_c(state.func_177230_c());
        return !flag && state.func_193401_d((IBlockAccess)world, pos, facing) == BlockFaceShape.SOLID && !state.func_185897_m();
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityLadder) {
            final TileEntityLadder ladder = (TileEntityLadder)te;
            final EnumFacing enumfacing = ladder.getFacing();
            if (this.func_176201_c(state) == 0 && !this.canAttachTo(world, pos.func_177972_a(enumfacing.func_176734_d()), enumfacing)) {
                this.func_176226_b(world, pos, state, 0);
                world.func_175698_g(pos);
            }
        }
        super.func_189540_a(state, world, pos, blockIn, fromPos);
    }
    
    @Override
    public void onIEBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntityLadder tile = (TileEntityLadder)world.func_175625_s(pos);
        if (tile != null) {
            tile.setFacing(tile.getFacingForPlacement(placer, pos, side, hitX, hitY, hitZ));
        }
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.func_176221_a(state, world, pos);
        final TileEntityLadder tile = (TileEntityLadder)world.func_175625_s(pos);
        if (tile != null && tile.getFacing().func_176740_k().func_176722_c()) {
            state = this.applyProperty(state, (net.minecraft.block.properties.IProperty<Comparable>)IEProperties.FACING_HORIZONTAL, tile.getFacing());
        }
        return state;
    }
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        return true;
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileEntityLadder();
    }
    
    static {
        LADDER_AABB = new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.8125, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.1875), new AxisAlignedBB(0.8125, 0.0, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.1875, 1.0, 1.0) };
        FRAME_AABB = new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.9375, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 0.0625), new AxisAlignedBB(0.9375, 0.0, 0.0, 1.0, 1.0, 1.0), new AxisAlignedBB(0.0, 0.0, 0.0, 0.0625, 1.0, 1.0) };
    }
}
