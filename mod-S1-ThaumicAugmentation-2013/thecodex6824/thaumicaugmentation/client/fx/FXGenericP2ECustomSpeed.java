// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.fx;

import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import java.lang.ref.WeakReference;
import thaumcraft.client.fx.particles.FXGeneric;

public class FXGenericP2ECustomSpeed extends FXGeneric
{
    protected WeakReference<Entity> entity;
    protected double speedMin;
    protected double speedMax;
    
    public FXGenericP2ECustomSpeed(final World world, final double x, final double y, final double z, final Entity target) {
        this(world, x, y, z, target, -0.105, 0.105);
    }
    
    public FXGenericP2ECustomSpeed(final World world, final double x, final double y, final double z, final Entity target, final double minSpeed, final double maxSpeed) {
        super(world, x, y, z, 0.0, 0.0, 0.0);
        this.entity = new WeakReference<Entity>(target);
        this.speedMin = minSpeed;
        this.speedMax = maxSpeed;
    }
    
    public void func_189213_a() {
        super.func_189213_a();
        final Entity target = this.entity.get();
        if (target == null) {
            this.func_187112_i();
        }
        else {
            final double dist = target.func_70011_f(this.field_187126_f, this.field_187127_g, this.field_187128_h);
            if (dist < 0.6) {
                this.func_187112_i();
            }
            else if (dist < 4.0) {
                this.field_70544_f *= 0.9f;
            }
            final double dx = (target.field_70165_t - this.field_187126_f) / dist;
            final double dy = (target.field_70163_u - this.field_187127_g) / dist;
            final double dz = (target.field_70161_v - this.field_187128_h) / dist;
            this.field_187129_i = MathHelper.func_151237_a(this.field_187129_i + dx, this.speedMin, this.speedMax);
            this.field_187130_j = MathHelper.func_151237_a(this.field_187130_j + dy, this.speedMin, this.speedMax);
            this.field_187131_k = MathHelper.func_151237_a(this.field_187131_k + dz, this.speedMin, this.speedMax);
        }
    }
}
