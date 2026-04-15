// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.entities;

import forestry.core.utils.ColourUtil;
import net.minecraft.world.World;
import net.minecraft.client.particle.ParticleRedstone;

public class ParticleClimate extends ParticleRedstone
{
    public ParticleClimate(final World world, final double x, final double y, final double z) {
        this(world, x, y, z, 3623002);
    }
    
    public ParticleClimate(final World worldIn, final double x, final double y, final double z, final int color) {
        super(worldIn, x, y, z, 0.0f, 0.0f, 0.0f);
        this.field_70552_h = ColourUtil.getRedAsFloat(color);
        this.field_70553_i = ColourUtil.getGreenAsFloat(color);
        this.field_70551_j = ColourUtil.getBlueAsFloat(color);
    }
}
