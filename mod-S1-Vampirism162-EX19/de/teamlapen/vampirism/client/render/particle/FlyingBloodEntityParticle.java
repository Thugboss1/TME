// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.particle;

import org.apache.commons.lang3.Validate;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class FlyingBloodEntityParticle extends Particle
{
    private final int MAX_AGE = 60;
    private final String TAG = "FlyingBloodParticle";
    private final Entity entity;
    
    public FlyingBloodEntityParticle(final World world, final double posX, final double posY, final double posZ, final Entity entity, final boolean direct) {
        super(world, posX, posY, posZ, 0.0, 0.0, 0.0);
        Validate.notNull((Object)entity);
        this.entity = entity;
        this.field_70552_h = 0.95f;
        final float n = 0.05f;
        this.field_70553_i = n;
        this.field_70551_j = n;
        if (direct) {
            this.field_70547_e = 30;
        }
        else {
            this.field_70547_e = 60;
        }
        this.func_70536_a(65);
        if (direct) {
            this.field_187129_i = (this.field_187122_b.field_73012_v.nextDouble() - 0.5) / 5.0;
            this.field_187130_j = this.field_187122_b.field_73012_v.nextDouble() / 5.0;
            this.field_187131_k = (this.field_187122_b.field_73012_v.nextDouble() - 0.5) / 5.0;
        }
        else {
            this.field_187129_i = this.field_187122_b.field_73012_v.nextDouble() - 0.5;
            this.field_187130_j = this.field_187122_b.field_73012_v.nextDouble() + 0.2;
            this.field_187131_k = this.field_187122_b.field_73012_v.nextDouble() - 0.5;
        }
        this.func_189213_a();
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        final double wayX = this.entity.field_70165_t - this.field_187126_f;
        final double wayY = this.entity.field_70163_u + this.entity.func_70047_e() - this.field_187127_g;
        final double wayZ = this.entity.field_70161_v - this.field_187128_h;
        final int tleft = this.field_70547_e - this.field_70546_d;
        if (tleft < this.field_70547_e / 2) {
            this.field_187129_i = wayX / tleft;
            this.field_187130_j = wayY / tleft;
            this.field_187131_k = wayZ / tleft;
        }
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (++this.field_70546_d >= this.field_70547_e) {
            this.func_187112_i();
        }
    }
}
