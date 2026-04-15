// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.entities;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public class ParticleColoredDripParticle extends Particle
{
    private int bobTimer;
    
    public ParticleColoredDripParticle(final World world, final double x, final double y, final double z, final float red, final float green, final float blue) {
        super(world, x, y, z, 0.0, 0.0, 0.0);
        final double field_187129_i = 0.0;
        this.field_187131_k = field_187129_i;
        this.field_187130_j = field_187129_i;
        this.field_187129_i = field_187129_i;
        this.field_70552_h = red;
        this.field_70553_i = green;
        this.field_70551_j = blue;
        this.func_70536_a(113);
        this.func_187115_a(0.01f, 0.01f);
        this.field_70545_g = 0.06f;
        this.bobTimer = 40;
        this.field_70547_e = (int)(64.0 / (Math.random() * 0.8 + 0.2));
        final double field_187129_i2 = 0.0;
        this.field_187131_k = field_187129_i2;
        this.field_187130_j = field_187129_i2;
        this.field_187129_i = field_187129_i2;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_187130_j -= this.field_70545_g;
        if (this.bobTimer-- > 0) {
            this.field_187129_i *= 0.02;
            this.field_187130_j *= 0.02;
            this.field_187131_k *= 0.02;
            this.func_70536_a(113);
        }
        else {
            this.func_70536_a(112);
        }
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.9800000190734863;
        this.field_187130_j *= 0.9800000190734863;
        this.field_187131_k *= 0.9800000190734863;
        if (this.field_70547_e-- <= 0) {
            this.func_187112_i();
        }
        if (this.field_187132_l) {
            this.func_70536_a(114);
            this.field_187129_i *= 0.699999988079071;
            this.field_187131_k *= 0.699999988079071;
        }
        final BlockPos blockpos = new BlockPos(this.field_187126_f, this.field_187127_g, this.field_187128_h);
        final IBlockState iblockstate = this.field_187122_b.func_180495_p(blockpos);
        final Material material = iblockstate.func_185904_a();
        if (material.func_76224_d() || material.func_76220_a()) {
            double d0 = 0.0;
            if (iblockstate.func_177230_c() instanceof BlockLiquid) {
                d0 = BlockLiquid.func_149801_b((int)iblockstate.func_177229_b((IProperty)BlockLiquid.field_176367_b));
            }
            final double d2 = MathHelper.func_76128_c(this.field_187127_g) + 1 - d0;
            if (this.field_187127_g < d2) {
                this.func_187112_i();
            }
        }
    }
}
