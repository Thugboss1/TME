// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import WayofTime.bloodmagic.item.types.ComponentTypes;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.RenderItem;
import WayofTime.bloodmagic.entity.projectile.EntityBloodLight;
import net.minecraft.client.renderer.entity.Render;

public class RenderEntityBloodLight extends Render<EntityBloodLight>
{
    private final RenderItem renderItem;
    
    public RenderEntityBloodLight(final RenderManager renderManagerIn) {
        super(renderManagerIn);
        this.renderItem = Minecraft.func_71410_x().func_175599_af();
    }
    
    public void doRender(final EntityBloodLight entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179091_B();
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179114_b(-this.field_76990_c.field_78735_i, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(this.field_76990_c.field_78732_j, 1.0f, 0.0f, 0.0f);
        this.func_110776_a(TextureMap.field_110575_b);
        this.renderItem.func_181564_a(ComponentTypes.REAGENT_BLOOD_LIGHT.getStack(), ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntityBloodLight entity) {
        return TextureMap.field_110575_b;
    }
}
