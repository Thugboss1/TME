// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.effects;

import appeng.client.EffectType;
import appeng.core.AppEng;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.world.World;
import appeng.entity.EntityFloatingItem;
import appeng.entity.ICanDie;
import net.minecraft.client.particle.Particle;

public class AssemblerFX extends Particle implements ICanDie
{
    private final EntityFloatingItem fi;
    private final float speed;
    private float time;
    
    public AssemblerFX(final World w, final double x, final double y, final double z, final double r, final double g, final double b, final float speed, final IAEItemStack is) {
        super(w, x, y, z, r, g, b);
        this.time = 0.0f;
        this.field_187129_i = 0.0;
        this.field_187130_j = 0.0;
        this.field_187131_k = 0.0;
        this.speed = speed;
        final ItemStack displayItem = is.asItemStackRepresentation();
        w.func_72838_d((Entity)(this.fi = new EntityFloatingItem(this, w, x, y, z, displayItem)));
        this.field_70547_e = (int)Math.ceil(Math.max(1.0f, 100.0f / speed)) + 2;
    }
    
    public boolean isDead() {
        return this.field_187133_m;
    }
    
    public int func_189214_a(final float par1) {
        final int j1 = 13;
        return 13631696;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.field_187130_j -= 0.04 * this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.9800000190734863;
        this.field_187130_j *= 0.9800000190734863;
        this.field_187131_k *= 0.9800000190734863;
        if (this.field_187133_m) {
            this.fi.func_70106_y();
        }
        else {
            final float lifeSpan = this.field_70546_d / (float)this.field_70547_e;
            this.fi.setProgress(lifeSpan);
        }
    }
    
    public void func_180434_a(final BufferBuilder par1Tessellator, final Entity p_180434_2_, final float l, final float rX, final float rY, final float rZ, final float rYZ, final float rXY) {
        this.time += l;
        if (this.time > 4.0) {
            this.time -= 4.0;
            for (int x = 0; x < (int)Math.ceil(this.speed / 5.0f); ++x) {
                AppEng.proxy.spawnEffect(EffectType.Crafting, this.field_187122_b, this.field_187126_f, this.field_187127_g, this.field_187128_h, null);
            }
        }
    }
}
