// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca.client;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism_integrations.mca.EntityConvertedVillagerMCA;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

@SideOnly(Side.CLIENT)
public class LayerVampireFace implements LayerRenderer<EntityConvertedVillagerMCA>
{
    private final RenderVillagerMCAConverted renderer;
    private final ResourceLocation overlay;
    
    public LayerVampireFace(final RenderVillagerMCAConverted renderer, final ResourceLocation overlay) {
        this.renderer = renderer;
        this.overlay = overlay;
    }
    
    public void doRenderLayer(final EntityConvertedVillagerMCA entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        final ModelBiped biped = (ModelBiped)this.renderer.func_177087_b();
        GlStateManager.func_179094_E();
        if (entitylivingbaseIn.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        this.renderer.func_110776_a(this.overlay);
        biped.field_78116_c.func_78785_a(scale);
        GlStateManager.func_179121_F();
    }
    
    public boolean func_177142_b() {
        return true;
    }
}
