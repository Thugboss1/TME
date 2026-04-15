// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.particle;

import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class FlyingBloodParticle extends Particle
{
    private final String TAG = "FlyingBloodParticle";
    private final double destX;
    private final double destY;
    private final double destZ;
    
    public FlyingBloodParticle(final World world, final double posX, final double posY, final double posZ, final double destX, final double destY, final double destZ, final int maxage, final int particleId) {
        super(world, posX, posY, posZ, 0.0, 0.0, 0.0);
        this.field_70547_e = maxage;
        this.destX = destX;
        this.destY = destY;
        this.destZ = destZ;
        this.field_70552_h = 0.95f;
        final float n = 0.05f;
        this.field_70553_i = n;
        this.field_70551_j = n;
        this.func_70536_a(particleId);
        final double wayX = destX - this.field_187126_f;
        final double wayZ = destZ - this.field_187128_h;
        final double wayY = destY - this.field_187127_g;
        this.field_187129_i = this.field_187122_b.field_73012_v.nextDouble() / 10.0 - 0.05 + wayX / this.field_70547_e;
        this.field_187130_j = this.field_187122_b.field_73012_v.nextDouble() / 10.0 - 0.01 + wayY / this.field_70547_e;
        this.field_187131_k = this.field_187122_b.field_73012_v.nextDouble() / 10.0 - 0.05 + wayZ / this.field_70547_e;
        this.func_189213_a();
    }
    
    public FlyingBloodParticle(final World world, final double posX, final double posY, final double posZ, final double destX, final double destY, final double destZ, final int maxage) {
        this(world, posX, posY, posZ, destX, destY, destZ, maxage, 65);
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        final double wayX = this.destX - this.field_187126_f;
        final double wayY = this.destY - this.field_187127_g;
        final double wayZ = this.destZ - this.field_187128_h;
        final int tleft = this.field_70547_e - this.field_70546_d;
        if (tleft < this.field_70547_e / 1.2) {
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
