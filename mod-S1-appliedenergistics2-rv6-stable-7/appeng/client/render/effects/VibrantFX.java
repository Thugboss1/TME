// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.effects;

import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class VibrantFX extends Particle
{
    public VibrantFX(final World par1World, final double x, final double y, final double z, final double par8, final double par10, final double par12) {
        super(par1World, x, y, z, par8, par10, par12);
        final float f = this.field_187136_p.nextFloat() * 0.1f + 0.8f;
        this.field_70552_h = f * 0.7f;
        this.field_70553_i = f * 0.89f;
        this.field_70551_j = f * 0.9f;
        this.func_70536_a(0);
        this.func_187115_a(0.04f, 0.04f);
        this.field_70544_f *= this.field_187136_p.nextFloat() * 0.6f + 1.9f;
        this.field_187129_i = 0.0;
        this.field_187130_j = 0.0;
        this.field_187131_k = 0.0;
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_70547_e = (int)(20.0 / (Math.random() * 0.8 + 0.1));
    }
    
    public int func_189214_a(final float par1) {
        return 15728880;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_70544_f *= (float)0.95;
        if (this.field_70547_e <= 0 || this.field_70544_f < 0.1) {
            this.func_187112_i();
        }
        --this.field_70547_e;
    }
}
