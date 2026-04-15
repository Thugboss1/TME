// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity.layer;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.client.render.entity.RenderCorruptedSpider;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSpider;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

@SideOnly(Side.CLIENT)
public class LayerCorruptedSpiderEyes implements LayerRenderer<EntityCorruptedSpider>
{
    private static final ResourceLocation SPIDER_EYES;
    private final RenderCorruptedSpider spiderRenderer;
    
    public LayerCorruptedSpiderEyes(final RenderCorruptedSpider spiderRendererIn) {
        this.spiderRenderer = spiderRendererIn;
    }
    
    public void doRenderLayer(final EntityCorruptedSpider entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.spiderRenderer.func_110776_a(LayerCorruptedSpiderEyes.SPIDER_EYES);
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
        if (entitylivingbaseIn.func_82150_aj()) {
            GlStateManager.func_179132_a(false);
        }
        else {
            GlStateManager.func_179132_a(true);
        }
        int i = 61680;
        int j = i % 65536;
        int k = i / 65536;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)j, (float)k);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.spiderRenderer.func_177087_b().func_78088_a((Entity)entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        i = entitylivingbaseIn.func_70070_b();
        j = i % 65536;
        k = i / 65536;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)j, (float)k);
        this.spiderRenderer.func_177105_a((EntityLiving)entitylivingbaseIn);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    static {
        SPIDER_EYES = new ResourceLocation("textures/entity/spider_eyes.png");
    }
}
