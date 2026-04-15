// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.tile.TileScanner;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import com.rwtema.extrautils2.tile.TileUse;
import com.rwtema.extrautils2.utils.datastructures.ThreadLocalBoolean;
import com.rwtema.extrautils2.tile.TileMine;
import com.rwtema.extrautils2.tile.TileAdvInteractor;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.tile.XUTile;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.tile.TilePower;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.backend.XUBlockStatic;

public abstract class BlockAdvInteractor extends XUBlockStatic
{
    private final String texture;
    
    public BlockAdvInteractor(final String texture) {
        this.texture = texture;
    }
    
    public static EnumFacing func_185647_a(final BlockPos pos, final EntityLivingBase entity) {
        if (MathHelper.func_76135_e((float)entity.field_70165_t - pos.func_177958_n()) < 2.0f && MathHelper.func_76135_e((float)entity.field_70161_v - pos.func_177952_p()) < 2.0f) {
            final double d0 = entity.field_70163_u + entity.func_70047_e();
            if (d0 - pos.func_177956_o() > 2.0) {
                return EnumFacing.UP;
            }
            if (pos.func_177956_o() - d0 > 0.0) {
                return EnumFacing.DOWN;
            }
        }
        return entity.func_174811_aO().func_176734_d();
    }
    
    @Override
    public BoxModel getModel(final IBlockState state) {
        final BoxModel model = this.getModel();
        model.rotateToSide(((EnumFacing)state.func_177229_b((IProperty)XUBlockStateCreator.ROTATION_ALL)).func_176734_d());
        return model;
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator.Builder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<EnumFacing>)XUBlockStateCreator.ROTATION_ALL, EnumFacing.UP).addMetaProperty(TilePower.ENABLED_STATE).build();
    }
    
    @Nonnull
    @Override
    public IBlockState xuOnBlockPlacedBase(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        final EnumFacing value = func_185647_a(pos, placer);
        return super.xuOnBlockPlacedBase(worldIn, pos, facing, hitX, hitY, hitZ, meta, placer).func_177226_a((IProperty)XUBlockStateCreator.ROTATION_ALL, (Comparable)value);
    }
    
    protected BoxModel getModel() {
        final BoxModel model = BoxModel.newStandardBlock("interact_side");
        model.setTextures(EnumFacing.UP, this.texture);
        model.setTextures(EnumFacing.DOWN, "interact_back");
        return model;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public abstract XUTile createTileEntity(@Nonnull final World p0, @Nonnull final IBlockState p1);
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, @Nullable final EnumFacing side) {
        return true;
    }
    
    public static class Mine extends BlockAdvInteractor
    {
        public Mine() {
            super("interact_mine");
        }
        
        @Nonnull
        @Override
        public TileAdvInteractor createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
            return new TileMine();
        }
    }
    
    public static class Use extends BlockAdvInteractor
    {
        public static final ThreadLocalBoolean rayTraceFlag;
        
        public Use() {
            super("interact_use");
        }
        
        @Nonnull
        @Override
        public TileAdvInteractor createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
            return new TileUse();
        }
        
        @Nullable
        @Override
        public RayTraceResult func_180636_a(final IBlockState blockState, @Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final Vec3d start, @Nonnull final Vec3d end) {
            if (Use.rayTraceFlag.get()) {
                return null;
            }
            return super.func_180636_a(blockState, worldIn, pos, start, end);
        }
        
        static {
            rayTraceFlag = new ThreadLocalBoolean(false);
        }
    }
    
    public static class Scanner extends BlockAdvInteractor
    {
        public Scanner() {
            super("interact_scanner");
        }
        
        public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
            final XUTile tile = this.getTile(blockAccess, pos);
            return (tile instanceof TileScanner && ((TileScanner)tile).isPowered()) ? 15 : 0;
        }
        
        public boolean shouldCheckWeakPower(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
            return false;
        }
        
        public boolean func_149744_f(final IBlockState state) {
            return true;
        }
        
        @Nonnull
        @Override
        public XUTile createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
            return new TileScanner();
        }
        
        @Nonnull
        @Override
        protected XUBlockStateCreator createBlockState() {
            return new XUBlockStateCreator.Builder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<EnumFacing>)XUBlockStateCreator.ROTATION_ALL, EnumFacing.UP).build();
        }
    }
}
