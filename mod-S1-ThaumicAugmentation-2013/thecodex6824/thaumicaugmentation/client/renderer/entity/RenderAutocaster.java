// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.entity;

import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import thaumcraft.common.items.casters.ItemFocus;
import net.minecraft.client.renderer.GlStateManager;
import thaumcraft.client.lib.obj.AdvancedModelLoader;
import net.minecraft.client.renderer.entity.RenderManager;
import thaumcraft.client.lib.obj.IModelCustom;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.Render;
import thecodex6824.thaumicaugmentation.common.entity.EntityAutocasterBase;

public class RenderAutocaster<T extends EntityAutocasterBase> extends Render<T>
{
    protected static final ResourceLocation MODEL;
    protected boolean eldritch;
    protected IModelCustom model;
    
    public RenderAutocaster(final RenderManager manager, final boolean eldritchTexture) {
        super(manager);
        this.eldritch = eldritchTexture;
        this.model = AdvancedModelLoader.loadModel(RenderAutocaster.MODEL);
    }
    
    public void doRender(final EntityAutocasterBase entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        this.func_110776_a(this.getEntityTexture(entity));
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.0, 0.5, 0.0);
        final EnumFacing facing = entity.getFacing();
        switch (facing) {
            case DOWN: {
                GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(270.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
            case NORTH: {
                GlStateManager.func_179114_b(270.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case SOUTH: {
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
        }
        boolean damageTint = false;
        GlStateManager.func_179137_b(0.0, -0.5, 0.0);
        if (entity.field_70737_aN > 0) {
            damageTint = true;
            GlStateManager.func_179131_c(1.0f, 0.5f, 0.5f, 1.0f);
        }
        this.model.renderPart("base");
        GlStateManager.func_179121_F();
        GlStateManager.func_179137_b(0.0, 0.5, 0.0);
        GlStateManager.func_179114_b(entity.field_70758_at + (entity.field_70759_as - entity.field_70758_at) * partialTicks, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179137_b(0.0, -0.5, 0.0);
        if (entity.field_70737_aN > 0) {
            final float shake = entity.field_70737_aN / 2048.0f;
            GlStateManager.func_179137_b(entity.func_70681_au().nextGaussian() * shake, entity.func_70681_au().nextGaussian() * shake, entity.func_70681_au().nextGaussian() * shake);
        }
        this.model.renderPart("sphere");
        final ItemStack focus = entity.func_184614_ca();
        if (focus != null && focus.func_77973_b() instanceof ItemFocus) {
            final int color = ((ItemFocus)focus.func_77973_b()).getFocusColor(focus);
            GlStateManager.func_179131_c((color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / (damageTint ? 510.0f : 255.0f), (color & 0xFF) / (damageTint ? 510.0f : 255.0f), 1.0f);
            this.model.renderPart("focus");
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityAutocasterBase entity) {
        return this.eldritch ? TATextures.AUTOCASTER_ELDRITCH : TATextures.AUTOCASTER_NORMAL;
    }
    
    static {
        MODEL = new ResourceLocation("thaumicaugmentation", "models/entity/autocaster.obj");
    }
}
