// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.renderers.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.EnumDyeColor;
import com.verdantartifice.thaumicwonders.client.renderers.models.entity.ModelFlyingCarpet;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.verdantartifice.thaumicwonders.common.entities.EntityFlyingCarpet;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderFlyingCarpet extends Render<EntityFlyingCarpet>
{
    private static final ResourceLocation TEXTURE_WHITE;
    private static final ResourceLocation TEXTURE_ORANGE;
    private static final ResourceLocation TEXTURE_MAGENTA;
    private static final ResourceLocation TEXTURE_LIGHT_BLUE;
    private static final ResourceLocation TEXTURE_YELLOW;
    private static final ResourceLocation TEXTURE_LIME;
    private static final ResourceLocation TEXTURE_PINK;
    private static final ResourceLocation TEXTURE_GRAY;
    private static final ResourceLocation TEXTURE_SILVER;
    private static final ResourceLocation TEXTURE_CYAN;
    private static final ResourceLocation TEXTURE_PURPLE;
    private static final ResourceLocation TEXTURE_BLUE;
    private static final ResourceLocation TEXTURE_BROWN;
    private static final ResourceLocation TEXTURE_GREEN;
    private static final ResourceLocation TEXTURE_RED;
    private static final ResourceLocation TEXTURE_BLACK;
    protected ModelBase modelFlyingCarpet;
    
    public RenderFlyingCarpet(final RenderManager renderManager) {
        super(renderManager);
        this.modelFlyingCarpet = new ModelFlyingCarpet();
        this.field_76989_e = 0.5f;
    }
    
    protected ResourceLocation getEntityTexture(final EntityFlyingCarpet entity) {
        final EnumDyeColor color = entity.getDyeColor();
        if (color == null) {
            return RenderFlyingCarpet.TEXTURE_RED;
        }
        switch (color) {
            case WHITE: {
                return RenderFlyingCarpet.TEXTURE_WHITE;
            }
            case ORANGE: {
                return RenderFlyingCarpet.TEXTURE_ORANGE;
            }
            case MAGENTA: {
                return RenderFlyingCarpet.TEXTURE_MAGENTA;
            }
            case LIGHT_BLUE: {
                return RenderFlyingCarpet.TEXTURE_LIGHT_BLUE;
            }
            case YELLOW: {
                return RenderFlyingCarpet.TEXTURE_YELLOW;
            }
            case LIME: {
                return RenderFlyingCarpet.TEXTURE_LIME;
            }
            case PINK: {
                return RenderFlyingCarpet.TEXTURE_PINK;
            }
            case GRAY: {
                return RenderFlyingCarpet.TEXTURE_GRAY;
            }
            case SILVER: {
                return RenderFlyingCarpet.TEXTURE_SILVER;
            }
            case CYAN: {
                return RenderFlyingCarpet.TEXTURE_CYAN;
            }
            case PURPLE: {
                return RenderFlyingCarpet.TEXTURE_PURPLE;
            }
            case BLUE: {
                return RenderFlyingCarpet.TEXTURE_BLUE;
            }
            case BROWN: {
                return RenderFlyingCarpet.TEXTURE_BROWN;
            }
            case GREEN: {
                return RenderFlyingCarpet.TEXTURE_GREEN;
            }
            case BLACK: {
                return RenderFlyingCarpet.TEXTURE_BLACK;
            }
            default: {
                return RenderFlyingCarpet.TEXTURE_RED;
            }
        }
    }
    
    public void doRender(final EntityFlyingCarpet entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        this.setupTranslation(x, y, z);
        this.setupRotation(entity, entityYaw, partialTicks);
        this.func_180548_c((Entity)entity);
        if (this.field_188301_f) {
            GlStateManager.func_179142_g();
            GlStateManager.func_187431_e(this.func_188298_c((Entity)entity));
        }
        this.modelFlyingCarpet.func_78088_a((Entity)entity, partialTicks, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        if (this.field_188301_f) {
            GlStateManager.func_187417_n();
            GlStateManager.func_179119_h();
        }
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    public void setupRotation(final EntityFlyingCarpet entity, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179114_b(90.0f - entityYaw, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179152_a(-1.0f, -1.0f, 1.0f);
    }
    
    public void setupTranslation(final double x, final double y, final double z) {
        GlStateManager.func_179109_b((float)x, (float)y + 0.375f, (float)z);
    }
    
    static {
        TEXTURE_WHITE = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_white.png");
        TEXTURE_ORANGE = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_orange.png");
        TEXTURE_MAGENTA = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_magenta.png");
        TEXTURE_LIGHT_BLUE = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_light_blue.png");
        TEXTURE_YELLOW = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_yellow.png");
        TEXTURE_LIME = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_lime.png");
        TEXTURE_PINK = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_pink.png");
        TEXTURE_GRAY = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_gray.png");
        TEXTURE_SILVER = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_silver.png");
        TEXTURE_CYAN = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_cyan.png");
        TEXTURE_PURPLE = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_purple.png");
        TEXTURE_BLUE = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_blue.png");
        TEXTURE_BROWN = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_brown.png");
        TEXTURE_GREEN = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_green.png");
        TEXTURE_RED = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_red.png");
        TEXTURE_BLACK = new ResourceLocation("thaumicwonders", "textures/entities/flying_carpet_black.png");
    }
}
