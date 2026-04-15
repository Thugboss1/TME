// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.effects;

import net.minecraft.world.World;
import net.minecraft.client.particle.ParticleRedstone;

public class ChargedOreFX extends ParticleRedstone
{
    public ChargedOreFX(final World w, final double x, final double y, final double z, final float r, final float g, final float b) {
        super(w, x, y, z, 0.21f, 0.61f, 1.0f);
    }
    
    public int func_189214_a(final float par1) {
        int j1 = super.func_189214_a(par1);
        j1 = Math.max(j1 >> 20, j1 >> 4);
        j1 += 3;
        if (j1 > 15) {
            j1 = 15;
        }
        return j1 << 20 | j1 << 4;
    }
}
