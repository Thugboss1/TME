// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.client.renderer.entity.RenderManager;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import com.brandon3055.brandonscore.client.BCClientEventHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import net.minecraft.entity.EntityList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiEntityRenderer extends MGuiElementBase
{
    private static Map<ResourceLocation, Entity> entityCache;
    private static List<ResourceLocation> invalidEntities;
    private Entity entity;
    private ResourceLocation entityName;
    private boolean invalidEntity;
    
    public MGuiEntityRenderer(final IModularGui modularGui) {
        super(modularGui);
        this.invalidEntity = false;
    }
    
    public MGuiEntityRenderer(final IModularGui modularGui, final int xPos, final int yPos) {
        super(modularGui, xPos, yPos);
        this.invalidEntity = false;
    }
    
    public MGuiEntityRenderer(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.invalidEntity = false;
    }
    
    public MGuiEntityRenderer setEntity(final Entity entity) {
        this.entity = entity;
        this.entityName = EntityList.func_191301_a(entity);
        if (MGuiEntityRenderer.invalidEntities.contains(this.entityName)) {
            this.invalidEntity = true;
        }
        return this;
    }
    
    public MGuiEntityRenderer setEntity(final ResourceLocation entity) {
        this.entityName = entity;
        this.entity = MGuiEntityRenderer.entityCache.computeIfAbsent(entity, resourceLocation -> EntityList.func_188429_b(entity, (World)this.modularGui.getMinecraft().field_71441_e));
        if (MGuiEntityRenderer.invalidEntities.contains(this.entityName)) {
            this.invalidEntity = true;
        }
        return this;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, int mouseX, int mouseY, final float partialTicks) {
        mouseY = (mouseX = 0);
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
        if (this.invalidEntity) {
            return;
        }
        try {
            if (this.entity != null) {
                final float scale = this.ySize / this.entity.field_70131_O;
                final double zLevel = this.getRenderZLevel() + 100.0;
                final double posX = this.xPos + this.xSize / 2.0;
                if (this.entity instanceof EntityLivingBase || this.entity instanceof EntityMinecart) {
                    final Entity ent = this.entity;
                    GlStateManager.func_179142_g();
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179137_b((double)(float)posX, (double)(this.yPos + this.entity.field_70131_O * scale), zLevel);
                    GlStateManager.func_179152_a(-scale, scale, scale);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179114_b((float)BCClientEventHandler.elapsedTicks, 0.0f, 1.0f, 0.0f);
                    RenderHelper.func_74519_b();
                    GlStateManager.func_179114_b(-135.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179114_b(-(float)Math.atan(mouseY / 40.0f) * 20.0f, 1.0f, 0.0f, 0.0f);
                    final RenderManager rendermanager = Minecraft.func_71410_x().func_175598_ae();
                    rendermanager.func_178631_a(180.0f);
                    rendermanager.func_178633_a(false);
                    rendermanager.func_188391_a(ent, 0.0, 0.0, 0.0, 0.0f, 1.0f, false);
                    rendermanager.func_178633_a(true);
                    GlStateManager.func_179121_F();
                    RenderHelper.func_74518_a();
                    GlStateManager.func_179101_C();
                    GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
                    GlStateManager.func_179090_x();
                    GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
                }
            }
        }
        catch (final Throwable e) {
            this.invalidEntity = true;
            MGuiEntityRenderer.invalidEntities.add(this.entityName);
            LogHelperBC.error((Object)"Failed to render entity in GUI. This is not a bug there are just some entities that can not be rendered like this.");
            LogHelperBC.error((Object)("Entity: " + this.entity));
            e.printStackTrace();
        }
    }
    
    static {
        MGuiEntityRenderer.entityCache = new HashMap<ResourceLocation, Entity>();
        MGuiEntityRenderer.invalidEntities = new ArrayList<ResourceLocation>();
    }
}
