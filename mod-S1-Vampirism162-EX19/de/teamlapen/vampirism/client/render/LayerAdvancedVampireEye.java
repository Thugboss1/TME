// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.client.render.entities.RenderAdvancedVampire;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.vampire.EntityAdvancedVampire;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

@SideOnly(Side.CLIENT)
public class LayerAdvancedVampireEye implements LayerRenderer<EntityAdvancedVampire>
{
    private final RenderAdvancedVampire renderer;
    private final ResourceLocation[] overlays;
    
    public LayerAdvancedVampireEye(final RenderAdvancedVampire renderer) {
        this.renderer = renderer;
        this.overlays = new ResourceLocation[16];
        for (int i = 0; i < this.overlays.length; ++i) {
            this.overlays[i] = new ResourceLocation("vampirism:textures/entity/vanilla/eyes" + i + ".png");
        }
    }
    
    public void doRenderLayer(final EntityAdvancedVampire entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        int type = entitylivingbaseIn.getEyeType();
        if (type < 0 || type >= this.overlays.length) {
            type = 0;
        }
        this.renderer.func_110776_a(this.overlays[type]);
        GlStateManager.func_179094_E();
        if (entitylivingbaseIn.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        ((ModelBiped)this.renderer.func_177087_b()).field_78116_c.func_78785_a(scale);
        GlStateManager.func_179121_F();
    }
    
    public boolean func_177142_b() {
        return true;
    }
}
