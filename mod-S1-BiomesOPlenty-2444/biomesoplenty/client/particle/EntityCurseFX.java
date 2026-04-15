// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.client.particle;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import biomesoplenty.core.ClientProxy;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public class EntityCurseFX extends Particle
{
    private float defaultParticleScale;
    
    public EntityCurseFX(final World world, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double motionXIn, final double motionYIn, final double motionZIn) {
        this(world, xCoordIn, yCoordIn, zCoordIn, motionXIn, motionYIn, motionZIn, 1.0f);
    }
    
    public EntityCurseFX(final World world, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double motionXIn, final double motionYIn, final double motionZIn, final float par14) {
        super(world, xCoordIn, yCoordIn, zCoordIn, 0.0, 0.0, 0.0);
        this.field_94054_b = 7;
        this.field_94055_c = 5;
        this.field_187129_i *= 0.10000000149011612;
        this.field_187130_j *= 0.10000000149011612;
        this.field_187131_k *= 0.10000000149011612;
        this.field_187129_i += motionXIn;
        this.field_187130_j += motionYIn;
        this.field_187131_k += motionZIn;
        this.field_70544_f = 1.0f;
        this.defaultParticleScale = this.field_70544_f;
        this.field_70547_e = (int)(8.0 / (Math.random() * 0.8 + 0.2) * 8.0);
        this.field_70547_e *= (int)par14;
        this.field_70546_d = world.field_73012_v.nextInt(3);
        this.field_82339_as = 1.0f;
        this.field_70545_g = 0.02f;
        this.field_190017_n = false;
    }
    
    public int func_70537_b() {
        return 2;
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entity, final float partialTicks, final float rotX, final float rotXZ, final float rotZ, final float rotYZ, final float rotXY) {
        FMLClientHandler.instance().getClient().field_71446_o.func_110577_a(ClientProxy.particleTexturesLocation);
        float scaleMultiplier = (this.field_70546_d + partialTicks) / this.field_70547_e * 32.0f;
        scaleMultiplier = MathHelper.func_76131_a(scaleMultiplier, 0.0f, 1.0f);
        this.field_70544_f = this.defaultParticleScale * scaleMultiplier;
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 1);
        super.func_180434_a(buffer, entity, partialTicks, rotX, rotXZ, rotZ, rotYZ, rotXY);
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
    }
    
    public int func_189214_a(final float p_189214_1_) {
        float f = this.field_70547_e - (this.field_70546_d + p_189214_1_) / this.field_70547_e;
        f = MathHelper.func_76131_a(f, 0.0f, 1.0f);
        final int i = super.func_189214_a(p_189214_1_);
        int j = i & 0xFF;
        final int k = i >> 16 & 0xFF;
        j += (int)(f * 15.0f * 16.0f);
        if (j > 240) {
            j = 240;
        }
        return j | k << 16;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_70546_d += 2;
        if (this.field_70546_d >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.field_94054_b = 7 - this.field_70546_d * 8 / this.field_70547_e;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.field_187127_g == this.field_187124_d) {
            this.field_187129_i *= 1.1;
            this.field_187131_k *= 1.1;
        }
        this.field_187129_i *= 0.9599999785423279;
        this.field_187130_j *= 0.9599999785423279;
        this.field_187131_k *= 0.9599999785423279;
        if (this.field_187132_l) {
            this.field_187129_i *= 0.699999988079071;
            this.field_187131_k *= 0.699999988079071;
        }
    }
}
