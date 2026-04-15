// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity.layer;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import WayofTime.bloodmagic.entity.mob.EntityDemonBase;

@SideOnly(Side.CLIENT)
public class LayerWill<T extends EntityDemonBase> implements LayerRenderer<T>
{
    private static final ResourceLocation RAW_TEXTURE;
    private final RenderLiving<T> renderer;
    private final ModelBase model;
    
    public LayerWill(final RenderLiving<T> rendererIn, final ModelBase model) {
        this.renderer = rendererIn;
        this.model = model;
    }
    
    public void doRenderLayer(final EntityDemonBase demon, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (demon.func_82150_aj()) {
            return;
        }
        final boolean flag = demon.func_82150_aj();
        GlStateManager.func_179132_a(!flag);
        this.renderer.func_110776_a(LayerWill.RAW_TEXTURE);
        GlStateManager.func_179128_n(5890);
        GlStateManager.func_179096_D();
        final float f = demon.field_70173_aa + partialTicks;
        GlStateManager.func_179109_b(f * 0.01f, f * 0.01f, 0.0f);
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179147_l();
        final float f2 = 0.5f;
        GlStateManager.func_179131_c(f2, f2, f2, 1.0f);
        GlStateManager.func_179140_f();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
        this.model.func_178686_a(this.renderer.func_177087_b());
        this.model.func_78088_a((Entity)demon, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        GlStateManager.func_179128_n(5890);
        GlStateManager.func_179096_D();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(flag);
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    static {
        RAW_TEXTURE = new ResourceLocation("bloodmagic", "textures/entities/overlay/overlay_raw.png");
    }
}
