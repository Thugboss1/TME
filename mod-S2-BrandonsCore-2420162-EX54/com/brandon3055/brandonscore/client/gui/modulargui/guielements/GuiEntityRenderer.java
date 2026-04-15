// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.client.resources.DefaultPlayerSkin;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.tileentity.TileEntitySkull;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.Rectangle;
import net.minecraft.entity.EntityLivingBase;
import com.brandon3055.brandonscore.client.BCClientEventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import net.minecraft.entity.EntityList;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public class GuiEntityRenderer extends MGuiElementBase<GuiEntityRenderer>
{
    private static Map<ResourceLocation, Entity> entityCache;
    private static List<ResourceLocation> invalidEntities;
    private float rotationSpeed;
    private float lockedRotation;
    private Entity entity;
    private ResourceLocation entityName;
    private boolean invalidEntity;
    private boolean rotationLocked;
    private boolean trackMouse;
    private boolean drawName;
    public boolean silentErrors;
    public boolean force2dSize;
    
    public GuiEntityRenderer() {
        this.rotationSpeed = 1.0f;
        this.lockedRotation = 0.0f;
        this.invalidEntity = false;
        this.rotationLocked = false;
        this.trackMouse = false;
        this.drawName = false;
        this.silentErrors = false;
        this.force2dSize = false;
    }
    
    public GuiEntityRenderer(final int xPos, final int yPos) {
        super(xPos, yPos);
        this.rotationSpeed = 1.0f;
        this.lockedRotation = 0.0f;
        this.invalidEntity = false;
        this.rotationLocked = false;
        this.trackMouse = false;
        this.drawName = false;
        this.silentErrors = false;
        this.force2dSize = false;
    }
    
    public GuiEntityRenderer(final int xPos, final int yPos, final int xSize, final int ySize) {
        super(xPos, yPos, xSize, ySize);
        this.rotationSpeed = 1.0f;
        this.lockedRotation = 0.0f;
        this.invalidEntity = false;
        this.rotationLocked = false;
        this.trackMouse = false;
        this.drawName = false;
        this.silentErrors = false;
        this.force2dSize = false;
    }
    
    public GuiEntityRenderer setEntity(final Entity entity) {
        this.entity = entity;
        if (this.entity == null) {
            if (!this.silentErrors) {
                LogHelperBC.dev((Object)("GuiEntityRenderer#setEntity: Invalid Entity - " + this.entityName));
            }
            this.invalidEntity = true;
            return this;
        }
        this.entityName = EntityList.func_191301_a(entity);
        this.invalidEntity = false;
        if (GuiEntityRenderer.invalidEntities.contains(this.entityName)) {
            this.invalidEntity = true;
        }
        return this;
    }
    
    public GuiEntityRenderer setEntity(final ResourceLocation entity) {
        this.entityName = entity;
        this.entity = GuiEntityRenderer.entityCache.computeIfAbsent(entity, resourceLocation -> EntityList.func_188429_b(entity, (World)this.mc.field_71441_e));
        this.invalidEntity = false;
        if (this.entity == null) {
            if (!this.silentErrors) {
                LogHelperBC.dev((Object)("GuiEntityRenderer#setEntity: Invalid Entity - " + this.entityName));
            }
            this.invalidEntity = true;
        }
        if (GuiEntityRenderer.invalidEntities.contains(this.entityName)) {
            this.invalidEntity = true;
        }
        return this;
    }
    
    public GuiEntityRenderer setSilentErrors(final boolean silentErrors) {
        this.silentErrors = silentErrors;
        return this;
    }
    
    public GuiEntityRenderer setForce2dSize(final boolean force2dSize) {
        this.force2dSize = force2dSize;
        return this;
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
        if (this.invalidEntity && !this.silentErrors) {
            LogHelperBC.dev((Object)("GuiEntityRenderer: Invalid Entity - " + this.entityName));
            return;
        }
        try {
            if (this.entity != null) {
                final Rectangle rect = this.getInsetRect();
                final float scale = this.force2dSize ? Math.min(rect.height / this.entity.field_70131_O, rect.width / this.entity.field_70130_N) : (rect.height / this.entity.field_70131_O);
                final double zLevel = this.getRenderZLevel() + 100.0;
                final double posX = rect.x + rect.width / 2.0;
                final float rotation = this.isRotationLocked() ? this.getLockedRotation() : ((BCClientEventHandler.elapsedTicks + partialTicks) * this.getRotationSpeedMultiplier());
                if (this.entity instanceof EntityLivingBase) {
                    final int eyeOffset = (int)((this.entity.field_70131_O - this.entity.func_70047_e()) * scale);
                    drawEntityOnScreen(posX, rect.y, scale, (int)posX - mouseX, rect.y - mouseY + eyeOffset, (EntityLivingBase)this.entity, this.trackMouse, rotation, this.drawName, zLevel);
                }
                else {
                    drawEntityOnScreen(posX, rect.y, scale, this.entity, rotation, zLevel);
                }
            }
        }
        catch (final Throwable e) {
            this.invalidEntity = true;
            GuiEntityRenderer.invalidEntities.add(this.entityName);
            LogHelperBC.error((Object)"Failed to build entity in GUI. This is not a bug there are just some entities that can not be rendered like this.");
            LogHelperBC.error((Object)("Entity: " + this.entity));
            e.printStackTrace();
        }
    }
    
    public boolean isRotationLocked() {
        return this.rotationLocked;
    }
    
    public GuiEntityRenderer rotationLocked(final boolean rotationLocked) {
        this.rotationLocked = rotationLocked;
        return this;
    }
    
    public GuiEntityRenderer setLockedRotation(final float lockedRotation) {
        this.lockedRotation = lockedRotation;
        this.rotationLocked(true);
        return this;
    }
    
    public float getLockedRotation() {
        return this.lockedRotation;
    }
    
    public boolean isInvalidEntity() {
        return this.invalidEntity;
    }
    
    public GuiEntityRenderer setRotationSpeedMultiplier(final float rotationSpeed) {
        this.rotationSpeed = rotationSpeed;
        return this;
    }
    
    public GuiEntityRenderer setTrackMouse(final boolean trackMouse) {
        this.trackMouse = trackMouse;
        return this;
    }
    
    public GuiEntityRenderer setDrawName(final boolean drawName) {
        this.drawName = drawName;
        return this;
    }
    
    public float getRotationSpeedMultiplier() {
        return this.rotationSpeed;
    }
    
    public static void drawEntityOnScreen(final double posX, final double posY, final double scale, final Entity ent, final double rotation, final double zOffset) {
        GlStateManager.func_179142_g();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)(float)posX, (float)posY + ent.field_70131_O * scale, zOffset);
        GlStateManager.func_179152_a((float)(-scale), (float)scale, (float)scale);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        final float f1 = ent.field_70177_z;
        final float f2 = ent.field_70125_A;
        GlStateManager.func_179114_b(135.0f + (float)rotation, 0.0f, 1.0f, 0.0f);
        RenderHelper.func_74519_b();
        GlStateManager.func_179114_b(-135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, 0.0f, 0.0f);
        final RenderManager rendermanager = Minecraft.func_71410_x().func_175598_ae();
        rendermanager.func_178631_a(180.0f);
        rendermanager.func_178633_a(false);
        rendermanager.func_188391_a(ent, 0.0, 0.0, 0.0, 0.0f, 1.0f, false);
        rendermanager.func_178633_a(true);
        ent.field_70177_z = f1;
        ent.field_70125_A = f2;
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
    }
    
    public static void drawEntityOnScreen(final double posX, final double posY, final double scale, double mouseX, double mouseY, final EntityLivingBase ent, final boolean trackMouse, final double noTrackRotation, final boolean drawName, final double zOffset) {
        final float rotation = trackMouse ? 0.0f : ((float)noTrackRotation);
        if (!trackMouse) {
            mouseX = 0.0;
            mouseY = 0.0;
        }
        GlStateManager.func_179142_g();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)(float)posX, (float)posY + ent.field_70131_O * scale, zOffset);
        GlStateManager.func_179152_a((float)(-scale), (float)scale, (float)scale);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        final float f = ent.field_70761_aq;
        final float f2 = ent.field_70177_z;
        final float f3 = ent.field_70125_A;
        final float f4 = ent.field_70758_at;
        final float f5 = ent.field_70759_as;
        GlStateManager.func_179114_b(135.0f + rotation, 0.0f, 1.0f, 0.0f);
        RenderHelper.func_74519_b();
        GlStateManager.func_179114_b(-135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-(float)Math.atan(mouseY / 40.0) * 20.0f, 1.0f, 0.0f, 0.0f);
        ent.field_70761_aq = (float)Math.atan(mouseX / 40.0) * 20.0f;
        ent.field_70177_z = (float)Math.atan(mouseX / 40.0) * 40.0f;
        ent.field_70125_A = -(float)Math.atan(mouseY / 40.0) * 20.0f;
        ent.field_70759_as = ent.field_70177_z;
        ent.field_70758_at = ent.field_70177_z;
        GlStateManager.func_179109_b(0.0f, 0.0f, 0.0f);
        final RenderManager rendermanager = Minecraft.func_71410_x().func_175598_ae();
        rendermanager.func_178631_a(180.0f + rotation + (drawName ? 0 : 180));
        rendermanager.func_178633_a(false);
        rendermanager.func_188391_a((Entity)ent, 0.0, 0.0, 0.0, 0.0f, 1.0f, false);
        rendermanager.func_178633_a(true);
        ent.field_70761_aq = f;
        ent.field_70177_z = f2;
        ent.field_70125_A = f3;
        ent.field_70758_at = f4;
        ent.field_70759_as = f5;
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
    }
    
    public static EntityPlayer createRenderPlayer(final World world, final String username) {
        return (EntityPlayer)new EntityOtherPlayerMP(world, TileEntitySkull.func_174884_b(new GameProfile((UUID)null, username))) {
            public String func_175154_l() {
                return super.func_175154_l();
            }
            
            public ResourceLocation func_110306_p() {
                final Minecraft minecraft = Minecraft.func_71410_x();
                final Map<MinecraftProfileTexture.Type, MinecraftProfileTexture> map = minecraft.func_152342_ad().func_152788_a(this.func_146103_bH());
                ResourceLocation resourcelocation;
                if (map.containsKey(MinecraftProfileTexture.Type.SKIN)) {
                    resourcelocation = minecraft.func_152342_ad().func_152792_a((MinecraftProfileTexture)map.get(MinecraftProfileTexture.Type.SKIN), MinecraftProfileTexture.Type.SKIN);
                }
                else {
                    final UUID uuid = EntityPlayer.func_146094_a(this.func_146103_bH());
                    resourcelocation = DefaultPlayerSkin.func_177334_a(uuid);
                }
                return resourcelocation;
            }
            
            public boolean func_175148_a(final EnumPlayerModelParts part) {
                return true;
            }
        };
    }
    
    @Override
    public boolean onUpdate() {
        return super.onUpdate();
    }
    
    static {
        GuiEntityRenderer.entityCache = new HashMap<ResourceLocation, Entity>();
        GuiEntityRenderer.invalidEntities = new ArrayList<ResourceLocation>();
    }
}
