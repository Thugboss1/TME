// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.fx;

import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class ParticleIEBubble extends Particle
{
    public ParticleIEBubble(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn);
        this.field_70552_h = 1.0f;
        this.field_70553_i = 1.0f;
        this.field_70551_j = 1.0f;
        this.func_70536_a(32);
        this.func_187115_a(0.02f, 0.02f);
        this.field_70544_f *= this.field_187136_p.nextFloat() * 0.6f + 0.2f;
        this.field_187129_i = xSpeedIn * 0.20000000298023224 + (Math.random() * 2.0 - 1.0) * 0.019999999552965164;
        this.field_187130_j = ySpeedIn * 0.20000000298023224 + (Math.random() * 2.0 - 1.0) * 0.019999999552965164;
        this.field_187131_k = zSpeedIn * 0.20000000298023224 + (Math.random() * 2.0 - 1.0) * 0.019999999552965164;
        this.field_70547_e = (int)(8.0 / (Math.random() * 0.8 + 0.2));
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_187130_j += 0.002;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.8500000238418579;
        this.field_187130_j *= 0.8500000238418579;
        this.field_187131_k *= 0.8500000238418579;
        if (this.field_70547_e-- <= 0) {
            this.func_187112_i();
        }
    }
}
