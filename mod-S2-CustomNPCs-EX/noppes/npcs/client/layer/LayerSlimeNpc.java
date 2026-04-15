// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.layer;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.client.model.ModelNpcSlime;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class LayerSlimeNpc implements LayerRenderer
{
    private final RenderLiving renderer;
    private final ModelBase slimeModel;
    
    public LayerSlimeNpc(final RenderLiving renderer) {
        this.slimeModel = new ModelNpcSlime(0);
        this.renderer = renderer;
    }
    
    public boolean func_177142_b() {
        return true;
    }
    
    public void func_177141_a(final EntityLivingBase living, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (living.func_82150_aj()) {
            return;
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179108_z();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        this.slimeModel.func_178686_a(this.renderer.func_177087_b());
        this.slimeModel.func_78088_a((Entity)living, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        GlStateManager.func_179084_k();
        GlStateManager.func_179133_A();
    }
}
