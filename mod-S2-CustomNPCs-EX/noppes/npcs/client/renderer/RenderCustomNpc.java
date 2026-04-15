// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.renderer;

import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.NPCRendererHelper;
import noppes.npcs.controllers.PixelmonHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.item.EnumAction;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.entity.Render;
import noppes.npcs.client.layer.LayerPreRender;
import net.minecraft.entity.Entity;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import noppes.npcs.client.model.ModelBipedAlt;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import noppes.npcs.client.layer.LayerNpcCloak;
import noppes.npcs.client.layer.LayerBody;
import noppes.npcs.client.layer.LayerLegs;
import noppes.npcs.client.layer.LayerArms;
import noppes.npcs.client.layer.LayerHead;
import noppes.npcs.client.layer.LayerHeadwear;
import net.minecraft.client.renderer.entity.RenderLiving;
import noppes.npcs.client.layer.LayerEyes;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityCustomNpc;

public class RenderCustomNpc<T extends EntityCustomNpc> extends RenderNPCInterface<T>
{
    private float partialTicks;
    private EntityLivingBase entity;
    private RenderLivingBase renderEntity;
    public ModelBiped npcmodel;
    
    public RenderCustomNpc(final ModelBiped model) {
        super((ModelBase)model, 0.5f);
        this.npcmodel = (ModelBiped)this.field_77045_g;
        this.field_177097_h.add(new LayerEyes(this));
        this.field_177097_h.add(new LayerHeadwear(this));
        this.field_177097_h.add(new LayerHead(this));
        this.field_177097_h.add(new LayerArms(this));
        this.field_177097_h.add(new LayerLegs(this));
        this.field_177097_h.add(new LayerBody(this));
        this.field_177097_h.add(new LayerNpcCloak(this));
        this.func_177094_a((LayerRenderer)new LayerHeldItem((RenderLivingBase)this));
        this.func_177094_a((LayerRenderer)new LayerCustomHead(this.npcmodel.field_78116_c));
        final LayerBipedArmor armor = new LayerBipedArmor((RenderLivingBase)this);
        this.func_177094_a((LayerRenderer)armor);
        ObfuscationReflectionHelper.setPrivateValue((Class)LayerArmorBase.class, (Object)armor, (Object)new ModelBipedAlt(0.5f), 1);
        ObfuscationReflectionHelper.setPrivateValue((Class)LayerArmorBase.class, (Object)armor, (Object)new ModelBipedAlt(1.0f), 2);
    }
    
    @Override
    public void doRender(final T npc, final double d, final double d1, final double d2, final float f, final float partialTicks) {
        this.partialTicks = partialTicks;
        this.entity = npc.modelData.getEntity(npc);
        if (this.entity != null) {
            final Render render = this.field_76990_c.func_78713_a((Entity)this.entity);
            if (render instanceof RenderLivingBase) {
                this.renderEntity = (RenderLivingBase)render;
            }
            else {
                this.renderEntity = null;
                this.entity = null;
            }
        }
        else {
            this.renderEntity = null;
            final List<LayerRenderer<T>> list = this.field_177097_h;
            for (final LayerRenderer layer : list) {
                if (layer instanceof LayerPreRender) {
                    ((LayerPreRender)layer).preRender(npc);
                }
            }
        }
        this.npcmodel.field_187076_m = this.getPose(npc, npc.func_184614_ca());
        this.npcmodel.field_187075_l = this.getPose(npc, npc.func_184592_cb());
        super.doRender(npc, d, d1, d2, f, partialTicks);
    }
    
    public ModelBiped.ArmPose getPose(final T npc, final ItemStack item) {
        if (NoppesUtilServer.IsItemStackNull(item)) {
            return ModelBiped.ArmPose.EMPTY;
        }
        if (npc.func_184605_cv() > 0) {
            final EnumAction enumaction = item.func_77975_n();
            if (enumaction == EnumAction.BLOCK) {
                return ModelBiped.ArmPose.BLOCK;
            }
            if (enumaction == EnumAction.BOW) {
                return ModelBiped.ArmPose.BOW_AND_ARROW;
            }
        }
        return ModelBiped.ArmPose.ITEM;
    }
    
    @Override
    protected void renderModel(final T npc, final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
        if (this.renderEntity != null) {
            final boolean flag = !npc.func_82150_aj();
            final boolean flag2 = !flag && !npc.func_98034_c((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
            if (!flag && !flag2) {
                return;
            }
            if (flag2) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.15f);
                GlStateManager.func_179132_a(false);
                GlStateManager.func_179147_l();
                GlStateManager.func_179112_b(770, 771);
                GlStateManager.func_179092_a(516, 0.003921569f);
            }
            ModelBase model = this.renderEntity.field_77045_g;
            if (PixelmonHelper.isPixelmon((Entity)this.entity)) {
                final ModelBase pixModel = (ModelBase)PixelmonHelper.getModel(this.entity);
                if (pixModel != null) {
                    model = pixModel;
                    PixelmonHelper.setupModel(this.entity, pixModel);
                }
            }
            model.field_78095_p = this.field_77045_g.field_78095_p;
            model.field_78093_q = (this.entity.func_184218_aH() && this.entity.func_184187_bx() != null && this.entity.func_184187_bx().shouldRiderSit());
            model.func_78086_a(this.entity, par2, par3, this.partialTicks);
            model.func_78087_a(par2, par3, par4, par5, par6, par7, (Entity)this.entity);
            model.field_78091_s = this.entity.func_70631_g_();
            NPCRendererHelper.renderModel(this.entity, par2, par3, par4, par5, par6, par7, this.renderEntity, model, this.getEntityTexture(npc));
            if (!npc.display.getOverlayTexture().isEmpty()) {
                GlStateManager.func_179143_c(515);
                if (npc.textureGlowLocation == null) {
                    npc.textureGlowLocation = new ResourceLocation(npc.display.getOverlayTexture());
                }
                final float f1 = 1.0f;
                GlStateManager.func_179147_l();
                GlStateManager.func_179112_b(1, 1);
                GlStateManager.func_179140_f();
                if (npc.func_82150_aj()) {
                    GlStateManager.func_179132_a(false);
                }
                else {
                    GlStateManager.func_179132_a(true);
                }
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179094_E();
                GlStateManager.func_179152_a(1.001f, 1.001f, 1.001f);
                NPCRendererHelper.renderModel(this.entity, par2, par3, par4, par5, par6, par7, this.renderEntity, model, npc.textureGlowLocation);
                GlStateManager.func_179121_F();
                GlStateManager.func_179145_e();
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, f1);
                GlStateManager.func_179143_c(515);
                GlStateManager.func_179084_k();
            }
            if (flag2) {
                GlStateManager.func_179084_k();
                GlStateManager.func_179092_a(516, 0.1f);
                GlStateManager.func_179121_F();
                GlStateManager.func_179132_a(true);
            }
        }
        else {
            super.renderModel(npc, par2, par3, par4, par5, par6, par7);
        }
    }
    
    protected void renderLayers(final T entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleIn) {
        if (this.entity != null && this.renderEntity != null) {
            NPCRendererHelper.drawLayers(this.entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scaleIn, this.renderEntity);
        }
        else {
            super.func_177093_a((EntityLivingBase)entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scaleIn);
        }
    }
    
    @Override
    protected void preRenderCallback(final T npc, final float f) {
        if (this.renderEntity != null) {
            this.renderColor(npc);
            final int size = npc.display.getSize();
            if (this.entity instanceof EntityNPCInterface) {
                ((EntityNPCInterface)this.entity).display.setSize(5);
            }
            NPCRendererHelper.preRenderCallback(this.entity, f, this.renderEntity);
            npc.display.setSize(size);
            GlStateManager.func_179152_a(0.2f * npc.display.getSize(), 0.2f * npc.display.getSize(), 0.2f * npc.display.getSize());
        }
        else {
            super.preRenderCallback(npc, f);
        }
    }
    
    @Override
    protected float handleRotationFloat(final T par1EntityLivingBase, final float par2) {
        if (this.renderEntity != null) {
            return NPCRendererHelper.handleRotationFloat(this.entity, par2, this.renderEntity);
        }
        return super.handleRotationFloat(par1EntityLivingBase, par2);
    }
}
