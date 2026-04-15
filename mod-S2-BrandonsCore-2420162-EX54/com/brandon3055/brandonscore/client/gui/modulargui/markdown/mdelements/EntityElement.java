// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements;

import com.brandon3055.brandonscore.lib.StackReference;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.client.resources.DefaultPlayerSkin;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.tileentity.TileEntitySkull;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.EntityList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.client.BCClientEventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.LayoutHelper;
import net.minecraft.entity.Entity;
import java.util.Map;

public class EntityElement extends MDElementBase<EntityElement>
{
    private static Map<String, Entity> renderEntityCache;
    public int xOffset;
    public int yOffset;
    public double rotateSpeed;
    public double rotation;
    public double drawScale;
    public boolean animate;
    public boolean trackMouse;
    public boolean drawName;
    public String mainHand;
    public String offHand;
    public String head;
    public String chest;
    public String legs;
    public String boots;
    private Entity renderEntity;
    private String entityName;
    private boolean errored;
    boolean animateBroken;
    int animTick;
    
    public EntityElement(final String entityName) {
        this.xOffset = 0;
        this.yOffset = 0;
        this.rotateSpeed = 0.0;
        this.rotation = 0.0;
        this.drawScale = 1.0;
        this.animate = false;
        this.trackMouse = false;
        this.drawName = false;
        this.mainHand = "";
        this.offHand = "";
        this.head = "";
        this.chest = "";
        this.legs = "";
        this.boots = "";
        this.renderEntity = null;
        this.errored = false;
        this.animateBroken = false;
        this.animTick = 0;
        this.entityName = entityName;
        this.size = 64;
    }
    
    @Override
    public void layoutElement(final LayoutHelper layout, final List<MDElementBase> lineElement) {
        this.setSize(this.size, this.size);
        try {
            this.renderEntity = this.getRenderEntity((World)this.mc.field_71441_e, this.entityName, EquipmentHelper.create(this));
        }
        catch (final IllegalArgumentException e) {
            this.error("[Broken Entity. " + e.getMessage() + "]");
        }
        if (this.trackMouse && !(this.renderEntity instanceof EntityLivingBase)) {
            this.error("[Broken Entity. track_mouse is only supported with living entities]");
        }
        if (this.drawName && !(this.renderEntity instanceof EntityPlayer)) {
            this.error("[Broken Entity. draw_name is only supported by player's]");
        }
        super.layoutElement(layout, (List<MDElementBase<EntityElement>>)lineElement);
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.errored) {
            return;
        }
        final int xPos = this.xPos() + this.xOffset;
        final int yPos = this.yPos() + this.yOffset;
        try {
            final int scale = (int)(this.size / Math.max(this.renderEntity.field_70131_O, this.renderEntity.field_70130_N) * this.drawScale);
            final double posX = xPos + this.size / 2.0;
            final double entityRotation = this.rotation + (BCClientEventHandler.elapsedTicks + partialTicks) * this.rotateSpeed;
            this.renderEntity.field_70173_aa = BCClientEventHandler.elapsedTicks;
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(0.0, 0.0, 25.0 + this.getRenderZLevel() + scale);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final int eyeOffset = (int)((this.renderEntity.field_70131_O - this.renderEntity.func_70047_e()) * scale);
            if (this.renderEntity instanceof EntityLivingBase) {
                drawEntityOnScreen((int)posX, yPos + this.ySize(), scale, (float)((int)posX - mouseX), (float)(this.yPos() - mouseY + eyeOffset), (EntityLivingBase)this.renderEntity, this.trackMouse, entityRotation, this.drawName);
            }
            else {
                drawEntityOnScreen((int)posX, yPos + this.ySize(), scale, this.renderEntity, entityRotation);
            }
            GlStateManager.func_179121_F();
        }
        catch (final Throwable e) {
            LogHelperBC.error((Object)"Something went wrong while attempting to render an entity on the screen!");
            LogHelperBC.error((Object)("Entity: " + this.renderEntity));
            e.printStackTrace();
            this.errored = true;
        }
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.tooltip.isEmpty() && !this.errored && this.renderEntity != null) {
            final double ar = this.renderEntity.field_70131_O / this.renderEntity.field_70130_N;
            double width = this.size * this.drawScale;
            double height = this.size * this.drawScale;
            if (ar > 1.0) {
                width *= this.renderEntity.field_70130_N / this.renderEntity.field_70131_O;
            }
            else {
                height *= ar;
            }
            final int x = (int)(this.xPos() + this.xOffset + (this.xSize() - width) / 2.0);
            final int y = (int)(this.yPos() + (this.ySize() - height) + this.yOffset);
            if (GuiHelper.isInRect(x, y, (int)width, (int)height, mouseX, mouseY)) {
                this.drawHoveringText(this.tooltip, mouseX, mouseY, this.fontRenderer, this.screenWidth, this.screenHeight);
                return true;
            }
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public static void drawEntityOnScreen(final int posX, final int posY, final int scale, final Entity ent, final double rotation) {
        GlStateManager.func_179142_g();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)posX, (float)posY, 50.0f);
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
    
    public static void drawEntityOnScreen(final int posX, final int posY, final int scale, float mouseX, float mouseY, final EntityLivingBase ent, final boolean trackMouse, final double noTrackRotation, final boolean drawName) {
        final float rotation = trackMouse ? 0.0f : ((float)noTrackRotation);
        if (!trackMouse) {
            mouseX = 0.0f;
            mouseY = 0.0f;
        }
        if (ent instanceof EntityDragon && trackMouse) {
            mouseY += scale * 16;
        }
        GlStateManager.func_179142_g();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)posX, (float)posY, 50.0f);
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
        GlStateManager.func_179114_b(-(float)Math.atan(mouseY / 40.0f) * 20.0f, 1.0f, 0.0f, 0.0f);
        ent.field_70761_aq = (float)Math.atan(mouseX / 40.0f) * 20.0f;
        ent.field_70177_z = (float)Math.atan(mouseX / 40.0f) * 40.0f;
        ent.field_70125_A = -(float)Math.atan(mouseY / 40.0f) * 20.0f;
        ent.field_70759_as = ent.field_70177_z;
        ent.field_70758_at = ent.field_70177_z;
        if (ent instanceof EntityDragon) {
            GlStateManager.func_179114_b(ent.field_70125_A, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(-ent.field_70759_as + 180.0f, 0.0f, 1.0f, 0.0f);
        }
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
    
    public Entity getRenderEntity(final World world, final String entityString, final EquipmentHelper helper) {
        final String ident = String.format("%s|mh:%s|oh:%s|h:%s|ch:%s|le:%s|bo:%s", entityString, this.mainHand, this.offHand, this.head, this.chest, this.legs, this.boots);
        if (EntityElement.renderEntityCache.containsKey(ident) && !this.animate) {
            return EntityElement.renderEntityCache.get(ident);
        }
        if (!entityString.contains(":")) {
            throw new IllegalArgumentException("Invalid entity string! Must be ether modid:entityName or player:username");
        }
        Entity entity;
        if (entityString.startsWith("player:")) {
            entity = (Entity)createRenderPlayer(world, entityString.replaceFirst("player:", ""));
        }
        else {
            entity = EntityList.func_188429_b(new ResourceLocation(entityString), world);
        }
        if (entity == null) {
            throw new IllegalArgumentException("No matching entity found for string: " + entityString);
        }
        if (entity instanceof EntityLivingBase && helper.hasEquipment) {
            helper.apply((EntityLivingBase)entity);
        }
        else if (helper.hasEquipment) {
            throw new IllegalArgumentException("The specified entity does not allow equipment!");
        }
        if (!this.animate) {
            EntityElement.renderEntityCache.put(ident, entity);
        }
        return entity;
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
        if (this.animate && this.renderEntity != null && !this.errored && !this.animateBroken && this.animTick != BCClientEventHandler.elapsedTicks) {
            try {
                this.renderEntity.field_70173_aa = this.animTick;
                this.animTick = BCClientEventHandler.elapsedTicks;
                this.renderEntity.func_70071_h_();
            }
            catch (final Throwable e) {
                this.animateBroken = true;
            }
        }
        return super.onUpdate();
    }
    
    static {
        EntityElement.renderEntityCache = new HashMap<String, Entity>();
    }
    
    static class EquipmentHelper
    {
        private ItemStack mainHand;
        private ItemStack offHand;
        private ItemStack head;
        private ItemStack chest;
        private ItemStack legs;
        private ItemStack boots;
        public boolean hasEquipment;
        
        EquipmentHelper() {
            this.mainHand = ItemStack.field_190927_a;
            this.offHand = ItemStack.field_190927_a;
            this.head = ItemStack.field_190927_a;
            this.chest = ItemStack.field_190927_a;
            this.legs = ItemStack.field_190927_a;
            this.boots = ItemStack.field_190927_a;
            this.hasEquipment = false;
        }
        
        public void apply(final EntityLivingBase entity) {
            if (!this.mainHand.func_190926_b()) {
                entity.func_184611_a(EnumHand.MAIN_HAND, this.mainHand);
            }
            if (!this.offHand.func_190926_b()) {
                entity.func_184611_a(EnumHand.OFF_HAND, this.offHand);
            }
            if (!this.head.func_190926_b()) {
                entity.func_184201_a(EntityEquipmentSlot.HEAD, this.head);
            }
            if (!this.chest.func_190926_b()) {
                entity.func_184201_a(EntityEquipmentSlot.CHEST, this.chest);
            }
            if (!this.legs.func_190926_b()) {
                entity.func_184201_a(EntityEquipmentSlot.LEGS, this.legs);
            }
            if (!this.boots.func_190926_b()) {
                entity.func_184201_a(EntityEquipmentSlot.FEET, this.boots);
            }
        }
        
        public static EquipmentHelper create(final EntityElement element) {
            final EquipmentHelper helper = new EquipmentHelper();
            if (!element.mainHand.isEmpty()) {
                final StackReference stackRef = StackReference.fromString(element.mainHand);
                if (stackRef == null || (helper.mainHand = stackRef.createStack()) == null) {
                    LogHelperBC.warn((Object)("[MarkdownParser]: No matching item found for stack string: " + element.mainHand));
                }
                else {
                    helper.hasEquipment = true;
                }
            }
            if (!element.offHand.isEmpty()) {
                final StackReference stackRef = StackReference.fromString(element.offHand);
                if (stackRef == null || (helper.offHand = stackRef.createStack()) == null) {
                    LogHelperBC.warn((Object)("[MarkdownParser]: No matching item found for stack string: " + element.offHand));
                }
                else {
                    helper.hasEquipment = true;
                }
            }
            if (!element.head.isEmpty()) {
                final StackReference stackRef = StackReference.fromString(element.head);
                if (stackRef == null || (helper.head = stackRef.createStack()) == null) {
                    LogHelperBC.warn((Object)("[MarkdownParser]: No matching item found for stack string: " + element.head));
                }
                else {
                    helper.hasEquipment = true;
                }
            }
            if (!element.chest.isEmpty()) {
                final StackReference stackRef = StackReference.fromString(element.chest);
                if (stackRef == null || (helper.chest = stackRef.createStack()) == null) {
                    LogHelperBC.warn((Object)("[MarkdownParser]: No matching item found for stack string: " + element.chest));
                }
                else {
                    helper.hasEquipment = true;
                }
            }
            if (!element.legs.isEmpty()) {
                final StackReference stackRef = StackReference.fromString(element.legs);
                if (stackRef == null || (helper.legs = stackRef.createStack()) == null) {
                    LogHelperBC.warn((Object)("[MarkdownParser]: No matching item found for stack string: " + element.legs));
                }
                else {
                    helper.hasEquipment = true;
                }
            }
            if (!element.boots.isEmpty()) {
                final StackReference stackRef = StackReference.fromString(element.boots);
                if (stackRef == null || (helper.boots = stackRef.createStack()) == null) {
                    LogHelperBC.warn((Object)("[MarkdownParser]: No matching item found for stack string: " + element.boots));
                }
                else {
                    helper.hasEquipment = true;
                }
            }
            return helper;
        }
    }
}
