// 
// Decompiled by Procyon v0.6.0
// 

package appeng.decorative.solid;

import appeng.helpers.AEGlassMaterial;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.common.property.IExtendedBlockState;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import appeng.block.AEBaseBlock;

public class BlockQuartzGlass extends AEBaseBlock
{
    public static final UnlistedGlassStateProperty GLASS_STATE;
    
    public BlockQuartzGlass() {
        super(Material.field_151592_s);
        this.func_149713_g(0);
        this.setOpaque(false);
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        final IProperty[] listedProperties = new IProperty[0];
        final IUnlistedProperty[] unlistedProperties = { (IUnlistedProperty)BlockQuartzGlass.GLASS_STATE };
        return (BlockStateContainer)new ExtendedBlockState((Block)this, listedProperties, unlistedProperties);
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final EnumSet<EnumFacing> flushWith = EnumSet.noneOf(EnumFacing.class);
        for (final EnumFacing facing : EnumFacing.values()) {
            if (isGlassBlock(world, pos, facing)) {
                flushWith.add(facing);
            }
        }
        final GlassState glassState = new GlassState(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), flushWith);
        final IExtendedBlockState extState = (IExtendedBlockState)state;
        return (IBlockState)extState.withProperty((IUnlistedProperty)BlockQuartzGlass.GLASS_STATE, (Object)glassState);
    }
    
    private static boolean isGlassBlock(final IBlockAccess world, final BlockPos pos, final EnumFacing facing) {
        return world.func_180495_p(pos.func_177972_a(facing)).func_177230_c() instanceof BlockQuartzGlass;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean func_176225_a(final IBlockState state, final IBlockAccess w, final BlockPos pos, final EnumFacing side) {
        final BlockPos adjacentPos = pos.func_177972_a(side);
        final Material mat = w.func_180495_p(adjacentPos).func_185904_a();
        return ((mat != Material.field_151592_s && mat != AEGlassMaterial.INSTANCE) || w.func_180495_p(adjacentPos).func_185901_i() != this.func_149645_b(state)) && w.func_180495_p(pos).func_185894_c(w, adjacentPos, side);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    static {
        GLASS_STATE = new UnlistedGlassStateProperty();
    }
}
