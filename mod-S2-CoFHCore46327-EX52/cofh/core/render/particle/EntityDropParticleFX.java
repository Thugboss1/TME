// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render.particle;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockLiquid;
import net.minecraft.util.math.BlockPos;
import cofh.core.util.helpers.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class EntityDropParticleFX extends Particle
{
    private int bobTimer;
    
    public EntityDropParticleFX(final World world, final double x, final double y, final double z, final float particleRed, final float particleGreen, final float particleBlue) {
        this(world, x, y, z, particleRed, particleGreen, particleBlue, -1);
    }
    
    public EntityDropParticleFX(final World world, final double x, final double y, final double z, final float particleRed, final float particleGreen, final float particleBlue, final int gravityMod) {
        super(world, x, y, z, 0.0, 0.0, 0.0);
        final double field_187129_i = 0.0;
        this.field_187131_k = field_187129_i;
        this.field_187130_j = field_187129_i;
        this.field_187129_i = field_187129_i;
        this.field_70552_h = particleRed;
        this.field_70553_i = particleGreen;
        this.field_70551_j = particleBlue;
        this.func_70536_a(113);
        this.func_187115_a(0.01f, 0.01f);
        this.field_70545_g = -0.06f * gravityMod;
        this.bobTimer = 40;
        this.field_70547_e = (int)(48.0 / (Math.random() * 0.8 + 0.2));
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
        final BlockPos posFloor = new BlockPos(MathHelper.floor(this.field_187126_f), MathHelper.floor(this.field_187127_g), MathHelper.floor(this.field_187128_h));
        final BlockPos posCeli = new BlockPos(MathHelper.ceil(this.field_187126_f), MathHelper.ceil(this.field_187127_g), MathHelper.ceil(this.field_187128_h));
        if (this.field_70545_g > 0.0f) {
            final IBlockState state = this.field_187122_b.func_180495_p(posFloor);
            final Material material = state.func_185904_a();
            if (material.func_76224_d() || material.func_76220_a()) {
                final double d0 = MathHelper.floor(this.field_187127_g) + 1 - BlockLiquid.func_149801_b(state.func_177230_c().func_176201_c(state));
                if (this.field_187127_g < d0) {
                    this.func_187112_i();
                }
            }
        }
        else {
            final IBlockState state = this.field_187122_b.func_180495_p(posCeli);
            final Material material = state.func_185904_a();
            if (material.func_76224_d() || material.func_76220_a()) {
                final double d0 = MathHelper.ceil(this.field_187127_g) + 1 - BlockLiquid.func_149801_b(state.func_177230_c().func_176201_c(state));
                if (this.field_187127_g > d0) {
                    this.func_187112_i();
                }
            }
        }
    }
}
