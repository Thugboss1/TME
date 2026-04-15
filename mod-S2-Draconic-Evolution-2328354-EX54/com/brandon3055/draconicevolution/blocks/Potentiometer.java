// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.brandon3055.draconicevolution.client.render.tile.RenderTilePotentiometer;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePotentiometer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyDirection;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class Potentiometer extends BlockBCore implements ITileEntityProvider, IRenderOverride
{
    public static final PropertyDirection FACING;
    protected static final AxisAlignedBB AABB_DOWN;
    protected static final AxisAlignedBB AABB_UP;
    protected static final AxisAlignedBB AABB_NORTH;
    protected static final AxisAlignedBB AABB_SOUTH;
    protected static final AxisAlignedBB AABB_WEST;
    protected static final AxisAlignedBB AABB_EAST;
    
    public Potentiometer() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)Potentiometer.FACING, (Comparable)EnumFacing.UP));
        this.canProvidePower = true;
        this.func_149711_c(2.0f);
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public IBlockState func_176203_a(final int meta) {
        EnumFacing enumfacing = null;
        switch (meta) {
            case 0: {
                enumfacing = EnumFacing.DOWN;
                break;
            }
            case 1: {
                enumfacing = EnumFacing.EAST;
                break;
            }
            case 2: {
                enumfacing = EnumFacing.WEST;
                break;
            }
            case 3: {
                enumfacing = EnumFacing.SOUTH;
                break;
            }
            case 4: {
                enumfacing = EnumFacing.NORTH;
                break;
            }
            default: {
                enumfacing = EnumFacing.UP;
                break;
            }
        }
        return this.func_176223_P().func_177226_a((IProperty)Potentiometer.FACING, (Comparable)enumfacing);
    }
    
    public int func_176201_c(final IBlockState state) {
        int i = 0;
        switch ((EnumFacing)state.func_177229_b((IProperty)Potentiometer.FACING)) {
            case EAST: {
                i = 1;
                break;
            }
            case WEST: {
                i = 2;
                break;
            }
            case SOUTH: {
                i = 3;
                break;
            }
            case NORTH: {
                i = 4;
                break;
            }
            default: {
                i = 5;
                break;
            }
            case DOWN: {
                i = 0;
                break;
            }
        }
        return i;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)Potentiometer.FACING });
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return super.func_176221_a(state, worldIn, pos);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TilePotentiometer();
    }
    
    protected static boolean canPlaceBlock(final World worldIn, final BlockPos pos, final EnumFacing direction) {
        final BlockPos blockpos = pos.func_177972_a(direction);
        return worldIn.func_180495_p(blockpos).isSideSolid((IBlockAccess)worldIn, blockpos, direction.func_176734_d());
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(world, pos, state, placer, stack);
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return canPlaceBlock(world, pos, facing.func_176734_d()) ? this.func_176223_P().func_177226_a((IProperty)Potentiometer.FACING, (Comparable)facing) : this.func_176223_P().func_177226_a((IProperty)Potentiometer.FACING, (Comparable)EnumFacing.DOWN);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (this.checkForDrop(world, pos, state) && !canPlaceBlock(world, pos, ((EnumFacing)state.func_177229_b((IProperty)Potentiometer.FACING)).func_176734_d())) {
            this.func_176226_b(world, pos, state, 0);
            world.func_175698_g(pos);
        }
    }
    
    private boolean checkForDrop(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (this.func_176196_c(worldIn, pos)) {
            return true;
        }
        this.func_176226_b(worldIn, pos, state, 0);
        worldIn.func_175698_g(pos);
        return false;
    }
    
    public boolean func_176198_a(final World worldIn, final BlockPos pos, final EnumFacing side) {
        return canPlaceBlock(worldIn, pos, side.func_176734_d());
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        for (final EnumFacing enumfacing : EnumFacing.values()) {
            if (canPlaceBlock(worldIn, pos, enumfacing)) {
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TilePotentiometer.class, (TileEntitySpecialRenderer)new RenderTilePotentiometer());
    }
    
    public boolean registerNormal(final Feature feature) {
        return true;
    }
    
    @Nullable
    public AxisAlignedBB getCollisionBoundingBox(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        return Potentiometer.field_185506_k;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final EnumFacing enumfacing = (EnumFacing)state.func_177229_b((IProperty)Potentiometer.FACING);
        switch (enumfacing) {
            case EAST: {
                return Potentiometer.AABB_EAST;
            }
            case WEST: {
                return Potentiometer.AABB_WEST;
            }
            case SOUTH: {
                return Potentiometer.AABB_SOUTH;
            }
            default: {
                return Potentiometer.AABB_NORTH;
            }
            case UP: {
                return Potentiometer.AABB_UP;
            }
            case DOWN: {
                return Potentiometer.AABB_DOWN;
            }
        }
    }
    
    static {
        FACING = PropertyDirection.func_177714_a("facing");
        AABB_DOWN = new AxisAlignedBB(0.0625, 0.9375, 0.0625, 0.9375, 1.0, 0.9375);
        AABB_UP = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.0625, 0.9375);
        AABB_NORTH = new AxisAlignedBB(0.0625, 0.0625, 0.9375, 0.9375, 0.9375, 1.0);
        AABB_SOUTH = new AxisAlignedBB(0.0625, 0.0625, 0.0, 0.9375, 0.9375, 0.0625);
        AABB_WEST = new AxisAlignedBB(0.9375, 0.0625, 0.0625, 1.0, 0.9375, 0.9375);
        AABB_EAST = new AxisAlignedBB(0.0, 0.0625, 0.0625, 0.0625, 0.9375, 0.9375);
    }
}
