// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import net.minecraft.util.EnumBlockRenderType;
import java.util.List;
import java.util.Collections;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import appeng.tile.misc.TileSkyCompass;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import net.minecraftforge.common.property.PropertyFloat;
import appeng.helpers.ICustomCollision;
import appeng.block.AEBaseTileBlock;

public class BlockSkyCompass extends AEBaseTileBlock implements ICustomCollision
{
    public static final PropertyFloat ROTATION;
    
    public BlockSkyCompass() {
        super(Material.field_151594_q);
        this.func_149713_g(0);
        this.setFullSize(false);
        this.setOpaque(false);
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, this.getAEStates(), new IUnlistedProperty[] { (IUnlistedProperty)BlockSkyCompass.FORWARD, (IUnlistedProperty)BlockSkyCompass.UP, (IUnlistedProperty)BlockSkyCompass.ROTATION });
    }
    
    public boolean isValidOrientation(final World w, final BlockPos pos, final EnumFacing forward, final EnumFacing up) {
        final TileSkyCompass sc = this.getTileEntity((IBlockAccess)w, pos);
        return sc == null && this.canPlaceAt(w, pos, forward.func_176734_d());
    }
    
    private boolean canPlaceAt(final World w, final BlockPos pos, final EnumFacing dir) {
        return w.isSideSolid(pos.func_177972_a(dir), dir.func_176734_d(), false);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileSkyCompass sc = this.getTileEntity((IBlockAccess)world, pos);
        final EnumFacing forward = sc.getForward();
        if (!this.canPlaceAt(world, pos, forward.func_176734_d())) {
            this.dropTorch(world, pos);
        }
    }
    
    private void dropTorch(final World w, final BlockPos pos) {
        final IBlockState prev = w.func_180495_p(pos);
        w.func_175655_b(pos, true);
        w.func_184138_a(pos, prev, w.func_180495_p(pos), 3);
    }
    
    public boolean func_176196_c(final World w, final BlockPos pos) {
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            if (this.canPlaceAt(w, pos, dir)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity thePlayer, final boolean b) {
        final TileSkyCompass tile = this.getTileEntity((IBlockAccess)w, pos);
        if (tile != null) {
            final EnumFacing forward = tile.getForward();
            double minX = 0.0;
            double minY = 0.0;
            double minZ = 0.0;
            double maxX = 1.0;
            double maxY = 1.0;
            double maxZ = 1.0;
            switch (forward) {
                case DOWN: {
                    minX = (minZ = 0.3125);
                    maxX = (maxZ = 0.6875);
                    maxY = 1.0;
                    minY = 0.875;
                    break;
                }
                case EAST: {
                    minY = (minZ = 0.3125);
                    maxY = (maxZ = 0.6875);
                    maxX = 0.125;
                    minX = 0.0;
                    break;
                }
                case NORTH: {
                    minX = (minY = 0.3125);
                    maxX = (maxY = 0.6875);
                    maxZ = 1.0;
                    minZ = 0.875;
                    break;
                }
                case SOUTH: {
                    minX = (minY = 0.3125);
                    maxX = (maxY = 0.6875);
                    maxZ = 0.125;
                    minZ = 0.0;
                    break;
                }
                case UP: {
                    minX = (minZ = 0.3125);
                    maxX = (maxZ = 0.6875);
                    maxY = 0.125;
                    minY = 0.0;
                    break;
                }
                case WEST: {
                    minY = (minZ = 0.3125);
                    maxY = (maxZ = 0.6875);
                    maxX = 1.0;
                    minX = 0.875;
                    break;
                }
            }
            return Collections.singletonList(new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ));
        }
        return Collections.singletonList(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    static {
        ROTATION = new PropertyFloat("rotation");
    }
}
