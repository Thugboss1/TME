// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.particle;

import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class GenericParticle extends Particle
{
    public GenericParticle(final World worldIn, final double posXIn, final double posYIn, final double posZIn, final int particleId, final int maxAge, final int color) {
        super(worldIn, posXIn, posYIn, posZIn, 0.0, 0.0, 0.0);
        this.func_70536_a(particleId);
        this.field_70547_e = maxAge;
        this.field_70552_h = (color >> 16 & 0xFF) / 256.0f;
        this.field_70553_i = (color >> 8 & 0xFF) / 256.0f;
        this.field_70551_j = (color & 0xFF) / 256.0f;
    }
    
    public void scaleSpeed(final double f) {
        this.field_187129_i *= f;
        this.field_187130_j *= f;
        this.field_187131_k *= f;
    }
}
