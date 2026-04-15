// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import net.minecraft.util.BlockRenderLayer;
import appeng.helpers.MetaRotation;
import appeng.api.util.IOrientable;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.Minecraft;
import appeng.client.render.effects.LightningFX;
import appeng.core.AppEng;
import appeng.core.AEConfig;
import java.util.Random;
import java.util.List;
import java.util.Collections;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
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
import appeng.block.AEBaseBlock;

public class BlockQuartzFixture extends AEBaseBlock implements IOrientableBlock, ICustomCollision
{
    public static final PropertyDirection FACING;
    public static final PropertyBool ODD;
    
    public BlockQuartzFixture() {
        super(Material.field_151594_q);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockQuartzFixture.FACING, (Comparable)EnumFacing.UP).func_177226_a((IProperty)BlockQuartzFixture.ODD, (Comparable)false));
        this.func_149715_a(0.9375f);
        this.func_149713_g(0);
        this.setFullSize(false);
        this.setOpaque(false);
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final boolean oddPlacement = (pos.func_177958_n() + pos.func_177956_o() + pos.func_177952_p()) % 2 != 0;
        return super.func_176221_a(state, worldIn, pos).func_177226_a((IProperty)BlockQuartzFixture.ODD, (Comparable)oddPlacement);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockQuartzFixture.FACING)).ordinal();
    }
    
    public IBlockState func_176203_a(final int meta) {
        final EnumFacing facing = EnumFacing.values()[meta];
        return this.func_176223_P().func_177226_a((IProperty)BlockQuartzFixture.FACING, (Comparable)facing);
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockQuartzFixture.FACING, (IProperty)BlockQuartzFixture.ODD };
    }
    
    public boolean isValidOrientation(final World w, final BlockPos pos, final EnumFacing forward, final EnumFacing up) {
        return this.canPlaceAt(w, pos, up.func_176734_d());
    }
    
    private boolean canPlaceAt(final World w, final BlockPos pos, final EnumFacing dir) {
        final BlockPos test = pos.func_177972_a(dir);
        return w.isSideSolid(test, dir.func_176734_d(), false);
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity e, final boolean isVisual) {
        final EnumFacing up = this.getOrientable((IBlockAccess)w, pos).getUp();
        final double xOff = -0.3 * up.func_82601_c();
        final double yOff = -0.3 * up.func_96559_d();
        final double zOff = -0.3 * up.func_82599_e();
        return Collections.singletonList(new AxisAlignedBB(xOff + 0.3, yOff + 0.3, zOff + 0.3, xOff + 0.7, yOff + 0.7, zOff + 0.7));
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List out, final Entity e) {
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World w, final BlockPos pos, final Random r) {
        if (!AEConfig.instance().isEnableEffects()) {
            return;
        }
        if (r.nextFloat() < 0.98) {
            return;
        }
        final EnumFacing up = this.getOrientable((IBlockAccess)w, pos).getUp();
        final double xOff = -0.3 * up.func_82601_c();
        final double yOff = -0.3 * up.func_96559_d();
        final double zOff = -0.3 * up.func_82599_e();
        for (int bolts = 0; bolts < 3; ++bolts) {
            if (AppEng.proxy.shouldAddParticles(r)) {
                final LightningFX fx = new LightningFX(w, xOff + 0.5 + pos.func_177958_n(), yOff + 0.5 + pos.func_177956_o(), zOff + 0.5 + pos.func_177952_p(), 0.0, 0.0, 0.0);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
            }
        }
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
        return true;
    }
    
    @Override
    public IOrientable getOrientable(final IBlockAccess w, final BlockPos pos) {
        return new MetaRotation(w, pos, (IProperty<EnumFacing>)BlockQuartzFixture.FACING);
    }
    
    public boolean isOpaque() {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    static {
        FACING = PropertyDirection.func_177714_a("facing");
        ODD = PropertyBool.func_177716_a("odd");
    }
}
