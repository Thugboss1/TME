// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.entities;

import net.minecraft.world.World;
import net.minecraft.client.particle.ParticleRedstone;

public class ParticleHoneydust extends ParticleRedstone
{
    public ParticleHoneydust(final World world, final double x, final double y, final double z, final float f1, final float f2, final float f3) {
        super(world, x, y, z, 1.0f, f1, f2, f3);
        this.field_70552_h = 0.9f + world.field_73012_v.nextFloat() * 0.1f;
        this.field_70553_i = 0.75f + world.field_73012_v.nextFloat() * 0.2f;
        this.field_70551_j = 0.0f + world.field_73012_v.nextFloat() * 0.2f;
    }
}
