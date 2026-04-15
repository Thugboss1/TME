// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.fx;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.client.ClientProxy;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import noppes.npcs.ModelPartData;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.client.particle.ParticlePortal;

public class EntityEnderFX extends ParticlePortal
{
    private float portalParticleScale;
    private int particleNumber;
    private EntityCustomNpc npc;
    private static final ResourceLocation resource;
    private final ResourceLocation location;
    private boolean move;
    private float startX;
    private float startY;
    private float startZ;
    
    public EntityEnderFX(final EntityCustomNpc npc, final double par2, final double par4, final double par6, final double par8, final double par10, final double par12, final ModelPartData data) {
        super(npc.field_70170_p, par2, par4, par6, par8, par10, par12);
        this.move = true;
        this.startX = 0.0f;
        this.startY = 0.0f;
        this.startZ = 0.0f;
        this.npc = npc;
        this.particleNumber = npc.func_70681_au().nextInt(2);
        final float n = this.field_187136_p.nextFloat() * 0.2f + 0.5f;
        this.field_70544_f = n;
        this.portalParticleScale = n;
        this.field_70552_h = (data.color >> 16 & 0xFF) / 255.0f;
        this.field_70553_i = (data.color >> 8 & 0xFF) / 255.0f;
        this.field_70551_j = (data.color & 0xFF) / 255.0f;
        if (npc.func_70681_au().nextInt(3) == 1) {
            this.move = false;
            this.startX = (float)npc.field_70165_t;
            this.startY = (float)npc.field_70163_u;
            this.startZ = (float)npc.field_70161_v;
        }
        if (data.playerTexture) {
            this.location = npc.textureLocation;
        }
        else {
            this.location = data.getResource();
        }
    }
    
    public void func_180434_a(final BufferBuilder renderer, final Entity entity, final float partialTicks, final float par3, final float par4, final float par5, final float par6, final float par7) {
        if (this.move) {
            this.startX = (float)(this.npc.field_70169_q + (this.npc.field_70165_t - this.npc.field_70169_q) * partialTicks);
            this.startY = (float)(this.npc.field_70167_r + (this.npc.field_70163_u - this.npc.field_70167_r) * partialTicks);
            this.startZ = (float)(this.npc.field_70166_s + (this.npc.field_70161_v - this.npc.field_70166_s) * partialTicks);
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_78381_a();
        float scale = (this.field_70546_d + partialTicks) / this.field_70547_e;
        scale = 1.0f - scale;
        scale *= scale;
        scale = 1.0f - scale;
        this.field_70544_f = this.portalParticleScale * scale;
        ClientProxy.bindTexture(this.location);
        final float f = 0.875f;
        final float f2 = f + 0.125f;
        final float f3 = 0.75f - this.particleNumber * 0.25f;
        final float f4 = f3 + 0.25f;
        final float f5 = 0.1f * this.field_70544_f;
        final float f6 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - EntityEnderFX.field_70556_an + this.startX);
        final float f7 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - EntityEnderFX.field_70554_ao + this.startY);
        final float f8 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - EntityEnderFX.field_70555_ap + this.startZ);
        final int i = this.func_189214_a(partialTicks);
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        renderer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
        renderer.func_181662_b((double)(f6 - par3 * f5 - par6 * f5), (double)(f7 - par4 * f5), (double)(f8 - par5 * f5 - par7 * f5)).func_187315_a((double)f2, (double)f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
        renderer.func_181662_b((double)(f6 - par3 * f5 + par6 * f5), (double)(f7 + par4 * f5), (double)(f8 - par5 * f5 + par7 * f5)).func_187315_a((double)f2, (double)f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
        renderer.func_181662_b((double)(f6 + par3 * f5 + par6 * f5), (double)(f7 + par4 * f5), (double)(f8 + par5 * f5 + par7 * f5)).func_187315_a((double)f, (double)f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
        renderer.func_181662_b((double)(f6 + par3 * f5 - par6 * f5), (double)(f7 - par4 * f5), (double)(f8 + par5 * f5 - par7 * f5)).func_187315_a((double)f, (double)f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
        tessellator.func_78381_a();
        ClientProxy.bindTexture(EntityEnderFX.resource);
        renderer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
    }
    
    public int func_70537_b() {
        return 0;
    }
    
    static {
        resource = new ResourceLocation("textures/particle/particles.png");
    }
}
