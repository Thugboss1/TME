// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.fx;

import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.particle.Particle;

public class FXBlockWardFixed extends Particle
{
    protected static final ResourceLocation[] TEXTURES;
    protected EnumFacing side;
    protected int rotation;
    protected float sx;
    protected float sy;
    protected float sz;
    
    public FXBlockWardFixed(final World world, final double x, final double y, final double z, final EnumFacing side, final float hX, final float hY, final float hZ) {
        super(world, x, y, z, 0.0, 0.0, 0.0);
        this.rotation = 0;
        this.sx = 0.0f;
        this.sy = 0.0f;
        this.sz = 0.0f;
        this.side = side;
        this.sx = hX;
        this.sy = hY;
        this.sz = hZ;
        this.field_187129_i = 0.0;
        this.field_187130_j = 0.0;
        this.field_187131_k = 0.0;
        this.field_70545_g = 0.0f;
        this.field_70547_e = 12 + this.field_187136_p.nextInt(5);
        this.func_187115_a(0.01f, 0.01f);
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_70544_f = (float)(1.4 + this.field_187136_p.nextGaussian() * 0.3);
        this.rotation = this.field_187136_p.nextInt(360);
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entity, final float partialTicks, final float rotX, final float rotZ, final float rotYZ, final float rotXY, final float rotXZ) {
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179094_E();
        final float fade = (this.field_70546_d + partialTicks) / this.field_70547_e;
        final int frame = (int)Math.min((float)(FXBlockWardFixed.TEXTURES.length - 1), Math.max(0.0f, (FXBlockWardFixed.TEXTURES.length - 1) * fade));
        Minecraft.func_71410_x().field_71446_o.func_110577_a(FXBlockWardFixed.TEXTURES[frame]);
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.field_82339_as / 2.0f);
        final float drawX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - FXBlockWardFixed.field_70556_an);
        final float drawY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - FXBlockWardFixed.field_70554_ao);
        final float drawZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - FXBlockWardFixed.field_70555_ap);
        GlStateManager.func_179109_b(drawX + this.sx, drawY + this.sy, drawZ + this.sz);
        GlStateManager.func_179114_b(90.0f, (float)this.side.func_96559_d(), (float)(-this.side.func_82601_c()), (float)this.side.func_82599_e());
        GlStateManager.func_179114_b((float)this.rotation, 0.0f, 0.0f, 1.0f);
        if (this.side.func_82599_e() > 0) {
            GlStateManager.func_179137_b(0.0, 0.0, 0.501);
            GlStateManager.func_179114_b(180.0f, 0.0f, -1.0f, 0.0f);
        }
        else {
            GlStateManager.func_179137_b(0.0, 0.0, -0.501);
        }
        buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
        final int s = 0;
        final int b = 240;
        buffer.func_181662_b(-0.5 * this.field_70544_f, 0.5 * this.field_70544_f, 0.0).func_187315_a(0.0, 1.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as / 2.0f).func_187314_a(s, b).func_181675_d();
        buffer.func_181662_b(0.5 * this.field_70544_f, 0.5 * this.field_70544_f, 0.0).func_187315_a(1.0, 1.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as / 2.0f).func_187314_a(s, b).func_181675_d();
        buffer.func_181662_b(0.5 * this.field_70544_f, -0.5 * this.field_70544_f, 0.0).func_187315_a(1.0, 0.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as / 2.0f).func_187314_a(s, b).func_181675_d();
        buffer.func_181662_b(-0.5 * this.field_70544_f, -0.5 * this.field_70544_f, 0.0).func_187315_a(0.0, 0.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as / 2.0f).func_187314_a(s, b).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179121_F();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ParticleManager.field_110737_b);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        final float threshold = this.field_70547_e / 5.0f;
        if (this.field_70546_d <= threshold) {
            this.field_82339_as = this.field_70546_d / threshold;
        }
        else {
            this.field_82339_as = (this.field_70547_e - this.field_70546_d) / (float)this.field_70547_e;
        }
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.field_187130_j -= 0.04 * this.field_70545_g;
        this.field_187126_f += this.field_187129_i;
        this.field_187127_g += this.field_187130_j;
        this.field_187128_h += this.field_187131_k;
    }
    
    public void setGravity(final float value) {
        this.field_70545_g = value;
    }
    
    static {
        TEXTURES = new ResourceLocation[15];
        for (int i = 0; i < FXBlockWardFixed.TEXTURES.length; ++i) {
            FXBlockWardFixed.TEXTURES[i] = new ResourceLocation("thaumcraft", "textures/models/hemis" + (i + 1) + ".png");
        }
    }
}
