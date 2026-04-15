// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.fx;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public class ParticleSparks extends Particle
{
    public ParticleSparks(final World world, final double x, final double y, final double z, final double mx, final double my, final double mz) {
        super(world, x, y, z, mx, my, mz);
        this.field_70547_e = 16;
        this.field_187126_f = x;
        this.field_187127_g = y;
        this.field_187128_h = z;
        this.field_187129_i = mx;
        this.field_187130_j = my;
        this.field_187131_k = mz;
        this.func_70536_a(Utils.RAND.nextInt(3));
    }
    
    public int func_189214_a(final float p_70070_1_) {
        return 15728880;
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        this.func_70538_b(1.0f, 0.2f + (16 - this.field_70546_d) / 16.0f, (this.field_70546_d > 4) ? 0.0f : ((4 - this.field_70546_d) / 4.0f));
        super.func_180434_a(buffer, entityIn, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
    }
}
