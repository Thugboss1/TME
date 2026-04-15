// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block.beam;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderBeam extends Render<EntityParticle>
{
    private final ResourceLocation texture;
    
    public RenderBeam(final RenderManager manager) {
        super(manager);
        this.texture = new ResourceLocation("ic2", "textures/models/beam.png");
    }
    
    public void doRender(final EntityParticle entity, final double x, final double y, final double z, final float yaw, final float partialTickTime) {
        final EntityParticle particle = entity;
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final double playerX = player.field_70169_q + (player.field_70165_t - player.field_70169_q) * partialTickTime;
        final double playerY = player.field_70167_r + (player.field_70163_u - player.field_70167_r) * partialTickTime;
        final double playerZ = player.field_70166_s + (player.field_70161_v - player.field_70166_s) * partialTickTime;
        final double particleX = particle.field_70169_q + (particle.field_70165_t - particle.field_70169_q) * partialTickTime - playerX;
        final double particleY = particle.field_70167_r + (particle.field_70163_u - particle.field_70167_r) * partialTickTime - playerY;
        final double particleZ = particle.field_70166_s + (particle.field_70161_v - particle.field_70166_s) * partialTickTime - playerZ;
        final double u1 = 0.0;
        final double u2 = 1.0;
        final double v1 = 0.0;
        final double v2 = 1.0;
        final double scale = 0.1;
        this.func_110776_a(this.getEntityTexture(entity));
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldrenderer = tessellator.func_178180_c();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b(particleX - (ActiveRenderInfo.func_178808_b() + ActiveRenderInfo.func_178805_e()) * scale, particleY - ActiveRenderInfo.func_178809_c() * scale, particleZ - (ActiveRenderInfo.func_178803_d() + ActiveRenderInfo.func_178807_f()) * scale).func_187315_a(u2, v2).func_181675_d();
        worldrenderer.func_181662_b(particleX - (ActiveRenderInfo.func_178808_b() - ActiveRenderInfo.func_178805_e()) * scale, particleY + ActiveRenderInfo.func_178809_c() * scale, particleZ - (ActiveRenderInfo.func_178803_d() - ActiveRenderInfo.func_178807_f()) * scale).func_187315_a(u2, v1).func_181675_d();
        worldrenderer.func_181662_b(particleX + (ActiveRenderInfo.func_178808_b() + ActiveRenderInfo.func_178805_e()) * scale, particleY + ActiveRenderInfo.func_178809_c() * scale, particleZ + (ActiveRenderInfo.func_178803_d() + ActiveRenderInfo.func_178807_f()) * scale).func_187315_a(u1, v1).func_181675_d();
        worldrenderer.func_181662_b(particleX + (ActiveRenderInfo.func_178808_b() - ActiveRenderInfo.func_178805_e()) * scale, particleY - ActiveRenderInfo.func_178809_c() * scale, particleZ + (ActiveRenderInfo.func_178803_d() - ActiveRenderInfo.func_178807_f()) * scale).func_187315_a(u1, v2).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
    }
    
    protected ResourceLocation getEntityTexture(final EntityParticle entity) {
        return this.texture;
    }
}
