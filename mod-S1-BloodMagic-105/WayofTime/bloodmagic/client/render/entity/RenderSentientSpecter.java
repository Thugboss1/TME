// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHandSide;
import net.minecraft.item.EnumAction;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerArrow;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.entity.mob.EntitySentientSpecter;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderSentientSpecter extends RenderBiped<EntitySentientSpecter>
{
    public static final ResourceLocation texture;
    
    public RenderSentientSpecter(final RenderManager renderManager) {
        super(renderManager, new ModelBiped(0.0f), 0.0f);
        this.func_177094_a((LayerRenderer)new LayerBipedArmor((RenderLivingBase)this));
        this.func_177094_a((LayerRenderer)new LayerHeldItem((RenderLivingBase)this));
        this.func_177094_a((LayerRenderer)new LayerArrow((RenderLivingBase)this));
        this.func_177094_a((LayerRenderer)new LayerCustomHead(this.getMainModel().field_78116_c));
    }
    
    public ModelBiped getMainModel() {
        return (ModelBiped)super.func_177087_b();
    }
    
    public void doRender(final EntitySentientSpecter entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        this.setModelVisibilities(entity);
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }
    
    private void setModelVisibilities(final EntitySentientSpecter clientPlayer) {
        final ModelBiped modelplayer = this.getMainModel();
        final ItemStack itemstack = clientPlayer.func_184614_ca();
        final ItemStack itemstack2 = clientPlayer.func_184592_cb();
        modelplayer.func_178719_a(false);
        modelplayer.field_78117_n = clientPlayer.func_70093_af();
        ModelBiped.ArmPose modelbiped$armpose = ModelBiped.ArmPose.EMPTY;
        ModelBiped.ArmPose modelbiped$armpose2 = ModelBiped.ArmPose.EMPTY;
        if (!itemstack.func_190926_b()) {
            modelbiped$armpose = ModelBiped.ArmPose.ITEM;
            if (clientPlayer.func_184605_cv() > 0) {
                final EnumAction enumaction = itemstack.func_77975_n();
                if (enumaction == EnumAction.BLOCK) {
                    modelbiped$armpose = ModelBiped.ArmPose.BLOCK;
                }
                else if (enumaction == EnumAction.BOW) {
                    modelbiped$armpose = ModelBiped.ArmPose.BOW_AND_ARROW;
                }
            }
        }
        if (!itemstack2.func_190926_b()) {
            modelbiped$armpose2 = ModelBiped.ArmPose.ITEM;
            if (clientPlayer.func_184605_cv() > 0) {
                final EnumAction enumaction2 = itemstack2.func_77975_n();
                if (enumaction2 == EnumAction.BLOCK) {
                    modelbiped$armpose2 = ModelBiped.ArmPose.BLOCK;
                }
            }
        }
        if (clientPlayer.func_184591_cq() == EnumHandSide.RIGHT) {
            modelplayer.field_187076_m = modelbiped$armpose;
            modelplayer.field_187075_l = modelbiped$armpose2;
        }
        else {
            modelplayer.field_187076_m = modelbiped$armpose2;
            modelplayer.field_187075_l = modelbiped$armpose;
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntitySentientSpecter entity) {
        return RenderSentientSpecter.texture;
    }
    
    public void func_82422_c() {
        GlStateManager.func_179109_b(0.0f, 0.1875f, 0.0f);
    }
    
    protected void preRenderCallback(final EntitySentientSpecter entitylivingbaseIn, final float partialTickTime) {
        final float f = 0.9375f;
        GlStateManager.func_179152_a(0.9375f, 0.9375f, 0.9375f);
    }
    
    static {
        texture = new ResourceLocation("bloodmagic", "textures/entities/specter.png");
    }
}
