// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import net.minecraft.tileentity.TileEntity;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawersStandard;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.jaquadro.minecraft.storagedrawers.block.dynamic.StatusModelData;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import net.minecraft.block.properties.PropertyEnum;

public class BlockStandardDrawers extends BlockDrawers
{
    public static final PropertyEnum<EnumBasicDrawer> BLOCK;
    @SideOnly(Side.CLIENT)
    private StatusModelData[] statusInfo;
    
    public BlockStandardDrawers(final String registryName, final String blockName) {
        super(Material.field_151575_d, registryName, blockName);
    }
    
    @Override
    protected void initDefaultState() {
        super.initDefaultState();
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockStandardDrawers.BLOCK, (Comparable)EnumBasicDrawer.FULL2));
    }
    
    @Override
    public int getDrawerCount(final IBlockState state) {
        if (state != null && state.func_177230_c() instanceof BlockDrawers) {
            final EnumBasicDrawer info = (EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK);
            if (info != null) {
                return info.getDrawerCount();
            }
        }
        return 0;
    }
    
    @Override
    public boolean isHalfDepth(final IBlockState state) {
        if (state != null && state.func_177230_c() instanceof BlockDrawers) {
            final EnumBasicDrawer info = (EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK);
            if (info != null) {
                return info.isHalfDepth();
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initDynamic() {
        this.statusInfo = new StatusModelData[EnumBasicDrawer.values().length];
        for (final EnumBasicDrawer type : EnumBasicDrawer.values()) {
            final ResourceLocation location = new ResourceLocation("storagedrawers:models/dynamic/basicDrawers_" + type.func_176610_l() + ".json");
            this.statusInfo[type.getMetadata()] = new StatusModelData(type.getDrawerCount(), location);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public StatusModelData getStatusInfo(final IBlockState state) {
        if (state != null) {
            final EnumBasicDrawer info = (EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK);
            if (info != null) {
                return this.statusInfo[info.getMetadata()];
            }
        }
        return null;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return this.func_149662_c(state);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        try {
            switch ((EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK)) {
                case FULL1:
                case FULL2:
                case FULL4: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        catch (final Exception e) {
            return true;
        }
    }
    
    public boolean doesSideBlockRendering(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        switch ((EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK)) {
            case FULL1:
            case FULL2:
            case FULL4: {
                return true;
            }
            default: {
                final TileEntityDrawers tile = this.getTileEntity(world, pos);
                return tile != null && tile.getDirection() == face.func_176734_d().func_176745_a();
            }
        }
    }
    
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        switch ((EnumBasicDrawer)blockState.func_177229_b((IProperty)BlockStandardDrawers.BLOCK)) {
            case FULL1:
            case FULL2:
            case FULL4: {
                return super.func_176225_a(blockState, blockAccess, pos, side);
            }
            default: {
                final TileEntityDrawers tile = this.getTileEntity(blockAccess, pos);
                return (tile != null && tile.getDirection() == side.func_176745_a()) || super.func_176225_a(blockState, blockAccess, pos, side);
            }
        }
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)BlockStandardDrawers.BLOCK, (Comparable)EnumBasicDrawer.byMetadata(meta));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockStandardDrawers.BLOCK, (Comparable)EnumBasicDrawer.byMetadata(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK)).getMetadata();
    }
    
    @Override
    protected int getDrawerSlot(final int drawerCount, final int side, final float hitX, final float hitY, final float hitZ) {
        if (drawerCount == 1) {
            return 0;
        }
        if (drawerCount == 2) {
            return this.hitTop(hitY) ? 0 : 1;
        }
        if (this.hitLeft(side, hitX, hitZ)) {
            return this.hitTop(hitY) ? 0 : 1;
        }
        return this.hitTop(hitY) ? 2 : 3;
    }
    
    public TileEntityDrawers createNewTileEntity(final World world, final int meta) {
        final IBlockState state = this.func_176203_a(meta);
        final EnumBasicDrawer type = (EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK);
        return TileEntityDrawersStandard.createEntity(type.getDrawerCount());
    }
    
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BlockStandardDrawers.BLOCK, (IProperty)BlockStandardDrawers.FACING }, new IUnlistedProperty[] { BlockStandardDrawers.STATE_MODEL });
    }
    
    @Override
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return super.func_176221_a(state, worldIn, pos).func_177226_a((IProperty)BlockStandardDrawers.BLOCK, state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK));
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileEntityDrawersStandard.Legacy) {
            ((TileEntityDrawersStandard.Legacy)tile).replaceWithCurrent();
        }
    }
    
    static {
        BLOCK = PropertyEnum.func_177709_a("block", (Class)EnumBasicDrawer.class);
    }
}
