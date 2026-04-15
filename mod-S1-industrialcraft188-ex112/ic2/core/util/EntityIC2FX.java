// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.util;

import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public class EntityIC2FX extends Particle
{
    public EntityIC2FX(final World world, final double x, final double y, final double z, final int maxAge, final double[] velocity, final float[] colour) {
        super(world, x, y, z, velocity[0], velocity[1], velocity[2]);
        this.field_70552_h = colour[0];
        this.field_70553_i = colour[1];
        this.field_70551_j = colour[2];
        this.field_70545_g = 0.0f;
        this.field_82339_as = 0.6f;
        this.field_70547_e = maxAge;
        this.func_187115_a(0.02f, 0.02f);
        this.field_70544_f *= this.field_187136_p.nextFloat() * 0.6f + 0.5f;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.func_187110_a(0.0, 0.019999999552965164, 0.0);
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
    }
}
