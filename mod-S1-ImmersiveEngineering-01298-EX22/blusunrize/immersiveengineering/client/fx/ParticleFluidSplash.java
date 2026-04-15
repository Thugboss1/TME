// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.fx;

import net.minecraft.client.particle.IParticleFactory;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class ParticleFluidSplash extends Particle
{
    public ParticleFluidSplash(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn);
        this.field_187129_i *= 0.30000001192092896;
        this.field_187130_j = Math.random() * 0.20000000298023224 + 0.10000000149011612;
        this.field_187131_k *= 0.30000001192092896;
        this.field_70552_h = 1.0f;
        this.field_70553_i = 1.0f;
        this.field_70551_j = 1.0f;
        this.func_187115_a(0.01f, 0.01f);
        this.field_70545_g = 0.06f;
        this.field_70547_e = (int)(8.0 / (Math.random() * 0.8 + 0.2));
        this.field_70544_f = 0.375f;
        this.func_187117_a(ClientUtils.getSprite(FluidRegistry.WATER.getStill()));
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_187130_j -= this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.9800000190734863;
        this.field_187130_j *= 0.9800000190734863;
        this.field_187131_k *= 0.9800000190734863;
        if (this.field_70547_e-- <= 0) {
            this.func_187112_i();
        }
        if (this.field_187132_l) {
            if (Math.random() < 0.5) {
                this.func_187112_i();
            }
            this.field_187129_i *= 0.699999988079071;
            this.field_187131_k *= 0.699999988079071;
        }
        final BlockPos blockpos = new BlockPos(this.field_187126_f, this.field_187127_g, this.field_187128_h);
        final IBlockState iblockstate = this.field_187122_b.func_180495_p(blockpos);
        final Material material = iblockstate.func_185904_a();
        if (material.func_76224_d() || material.func_76220_a()) {
            double d0;
            if (iblockstate.func_177230_c() instanceof BlockLiquid) {
                d0 = 1.0f - BlockLiquid.func_149801_b((int)iblockstate.func_177229_b((IProperty)BlockLiquid.field_176367_b));
            }
            else {
                d0 = iblockstate.func_185900_c((IBlockAccess)this.field_187122_b, blockpos).field_72337_e;
            }
            final double d2 = MathHelper.func_76128_c(this.field_187127_g) + d0;
            if (this.field_187127_g < d2) {
                this.func_187112_i();
            }
        }
    }
    
    public void setFluidTexture(final FluidStack fluid) {
        this.func_187117_a(ClientUtils.getSprite(fluid.getFluid().getStill(fluid)));
        final int argb = fluid.getFluid().getColor(fluid);
        this.field_82339_as = (argb >> 24 & 0xFF) / 255.0f;
        this.field_70552_h = (argb >> 16 & 0xFF) / 255.0f;
        this.field_70552_h = (argb >> 8 & 0xFF) / 255.0f;
        this.field_70552_h = (argb & 0xFF) / 255.0f;
    }
    
    public int func_70537_b() {
        return 1;
    }
    
    @SideOnly(Side.CLIENT)
    public static class Factory implements IParticleFactory
    {
        public Particle func_178902_a(final int particleID, final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn, final int... p_178902_15_) {
            return new ParticleFluidSplash(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn);
        }
    }
}
