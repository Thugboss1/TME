// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import appeng.helpers.MetaRotation;
import appeng.api.util.IOrientable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.Block;
import java.util.List;
import java.util.Collections;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import java.util.Random;
import appeng.tile.misc.TileLightDetector;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import appeng.helpers.ICustomCollision;
import appeng.api.util.IOrientableBlock;
import appeng.block.AEBaseTileBlock;

public class BlockLightDetector extends AEBaseTileBlock implements IOrientableBlock, ICustomCollision
{
    public static final PropertyDirection FACING;
    public static final PropertyBool ODD;
    
    public BlockLightDetector() {
        super(Material.field_151594_q);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLightDetector.FACING, (Comparable)EnumFacing.UP).func_177226_a((IProperty)BlockLightDetector.ODD, (Comparable)false));
        this.func_149713_g(0);
        this.setFullSize(false);
        this.setOpaque(false);
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockLightDetector.FACING)).ordinal();
    }
    
    public IBlockState func_176203_a(final int meta) {
        final EnumFacing facing = EnumFacing.values()[meta];
        return this.func_176223_P().func_177226_a((IProperty)BlockLightDetector.FACING, (Comparable)facing);
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockLightDetector.FACING, (IProperty)BlockLightDetector.ODD };
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess w, final BlockPos pos, final EnumFacing side) {
        if (w instanceof World && this.getTileEntity(w, pos).isReady()) {
            return ((World)w).func_175671_l(pos) - 6;
        }
        return 0;
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        super.onNeighborChange(world, pos, neighbor);
        final TileLightDetector tld = this.getTileEntity(world, pos);
        if (tld != null) {
            tld.updateLight();
        }
    }
    
    public void func_180655_c(final IBlockState state, final World worldIn, final BlockPos pos, final Random rand) {
    }
    
    public boolean isValidOrientation(final World w, final BlockPos pos, final EnumFacing forward, final EnumFacing up) {
        return this.canPlaceAt(w, pos, up.func_176734_d());
    }
    
    private boolean canPlaceAt(final World w, final BlockPos pos, final EnumFacing dir) {
        return w.isSideSolid(pos.func_177972_a(dir), dir.func_176734_d(), false);
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity thePlayer, final boolean b) {
        final EnumFacing up = this.getOrientable((IBlockAccess)w, pos).getUp();
        final double xOff = -0.3 * up.func_82601_c();
        final double yOff = -0.3 * up.func_96559_d();
        final double zOff = -0.3 * up.func_82599_e();
        return Collections.singletonList(new AxisAlignedBB(xOff + 0.3, yOff + 0.3, zOff + 0.3, xOff + 0.7, yOff + 0.7, zOff + 0.7));
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final EnumFacing up = this.getOrientable((IBlockAccess)world, pos).getUp();
        if (!this.canPlaceAt(world, pos, up.func_176734_d())) {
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
    public boolean usesMetadata() {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @Override
    public IOrientable getOrientable(final IBlockAccess w, final BlockPos pos) {
        return new MetaRotation(w, pos, (IProperty<EnumFacing>)BlockLightDetector.FACING);
    }
    
    static {
        FACING = PropertyDirection.func_177714_a("facing");
        ODD = PropertyBool.func_177716_a("odd");
    }
}
