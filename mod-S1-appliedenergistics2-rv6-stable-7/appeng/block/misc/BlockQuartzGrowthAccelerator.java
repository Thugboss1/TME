// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.Minecraft;
import appeng.client.render.effects.LightningFX;
import appeng.util.Platform;
import appeng.core.AppEng;
import appeng.core.AEConfig;
import java.util.Random;
import net.minecraft.world.World;
import appeng.tile.misc.TileQuartzGrowthAccelerator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import appeng.api.util.IOrientableBlock;
import appeng.block.AEBaseTileBlock;

public class BlockQuartzGrowthAccelerator extends AEBaseTileBlock implements IOrientableBlock
{
    private static final PropertyBool POWERED;
    
    public BlockQuartzGrowthAccelerator() {
        super(Material.field_151576_e);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockQuartzGrowthAccelerator.POWERED, (Comparable)false));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileQuartzGrowthAccelerator te = this.getTileEntity(world, pos);
        final boolean powered = te != null && te.isPowered();
        return super.func_176221_a(state, world, pos).func_177226_a((IProperty)BlockQuartzGrowthAccelerator.POWERED, (Comparable)powered);
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockQuartzGrowthAccelerator.POWERED };
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World w, final BlockPos pos, final Random r) {
        if (!AEConfig.instance().isEnableEffects()) {
            return;
        }
        final TileQuartzGrowthAccelerator cga = this.getTileEntity((IBlockAccess)w, pos);
        if (cga != null && cga.isPowered() && AppEng.proxy.shouldAddParticles(r)) {
            final double d0 = r.nextFloat() - 0.5f;
            final double d2 = r.nextFloat() - 0.5f;
            final EnumFacing up = cga.getUp();
            final EnumFacing forward = cga.getForward();
            final EnumFacing west = Platform.crossProduct(forward, up);
            double rx = 0.5 + pos.func_177958_n();
            double ry = 0.5 + pos.func_177956_o();
            double rz = 0.5 + pos.func_177952_p();
            rx += up.func_82601_c() * d0;
            ry += up.func_96559_d() * d0;
            rz += up.func_82599_e() * d0;
            final int x = pos.func_177958_n();
            final int y = pos.func_177956_o();
            final int z = pos.func_177952_p();
            double dz = 0.0;
            double dx = 0.0;
            BlockPos pt = null;
            switch (r.nextInt(4)) {
                case 0: {
                    dx = 0.6;
                    dz = d2;
                    pt = new BlockPos(x + west.func_82601_c(), y + west.func_96559_d(), z + west.func_82599_e());
                    break;
                }
                case 1: {
                    dx = d2;
                    dz += 0.6;
                    pt = new BlockPos(x + forward.func_82601_c(), y + forward.func_96559_d(), z + forward.func_82599_e());
                    break;
                }
                case 2: {
                    dx = d2;
                    dz = -0.6;
                    pt = new BlockPos(x - forward.func_82601_c(), y - forward.func_96559_d(), z - forward.func_82599_e());
                    break;
                }
                case 3: {
                    dx = -0.6;
                    dz = d2;
                    pt = new BlockPos(x - west.func_82601_c(), y - west.func_96559_d(), z - west.func_82599_e());
                    break;
                }
            }
            if (!w.func_180495_p(pt).func_177230_c().isAir(w.func_180495_p(pt), (IBlockAccess)w, pt)) {
                return;
            }
            rx += dx * west.func_82601_c();
            ry += dx * west.func_96559_d();
            rz += dx * west.func_82599_e();
            rx += dz * forward.func_82601_c();
            ry += dz * forward.func_96559_d();
            rz += dz * forward.func_82599_e();
            final LightningFX fx = new LightningFX(w, rx, ry, rz, 0.0, 0.0, 0.0);
            Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
        }
    }
    
    @Override
    public boolean usesMetadata() {
        return false;
    }
    
    static {
        POWERED = PropertyBool.func_177716_a("powered");
    }
}
