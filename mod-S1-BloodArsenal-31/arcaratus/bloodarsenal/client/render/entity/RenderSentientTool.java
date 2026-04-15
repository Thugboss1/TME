// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.RenderItem;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import arcaratus.bloodarsenal.entity.projectile.EntitySummonedTool;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderSentientTool extends Render<EntitySummonedTool>
{
    private final RenderItem renderItem;
    
    public RenderSentientTool(final RenderManager renderManager) {
        super(renderManager);
        this.renderItem = Minecraft.func_71410_x().func_175599_af();
    }
    
    public void doRender(final EntitySummonedTool entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179147_l();
        GlStateManager.func_179091_B();
        GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179114_b(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks, 0.0f, 0.0f, 1.0f);
        this.func_110776_a(TextureMap.field_110575_b);
        this.renderItem.func_181564_a(entity.getStack(), ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179101_C();
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation getEntityTexture(final EntitySummonedTool entity) {
        return TextureMap.field_110575_b;
    }
}
