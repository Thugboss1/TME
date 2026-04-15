// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.item;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHandSide;
import net.minecraft.item.EnumAction;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;

@SideOnly(Side.CLIENT)
public abstract class ModelModArmor extends ModelBiped
{
    public abstract void setModelParts();
    
    public void func_78088_a(@Nonnull final Entity entity, final float f, final float f1, final float f2, float f3, final float f4, final float f5) {
        this.setModelParts();
        GlStateManager.func_179094_E();
        if (entity instanceof EntityArmorStand) {
            f3 = 0.0f;
            GlStateManager.func_179109_b(0.0f, 0.15f, 0.0f);
        }
        this.prepareForRender(entity, f5);
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        GlStateManager.func_179121_F();
    }
    
    public void prepareForRender(final Entity entity, final float pticks) {
        final EntityLivingBase living = (EntityLivingBase)entity;
        this.field_78117_n = (living != null && living.func_70093_af());
        this.field_78091_s = (living != null && living.func_70631_g_());
        if (living instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)living;
            this.field_78095_p = player.func_70678_g(pticks);
            ModelBiped.ArmPose modelbiped$armpose = ModelBiped.ArmPose.EMPTY;
            ModelBiped.ArmPose modelbiped$armpose2 = ModelBiped.ArmPose.EMPTY;
            final ItemStack itemstack = player.func_184614_ca();
            final ItemStack itemstack2 = player.func_184592_cb();
            if (!itemstack.func_190926_b()) {
                modelbiped$armpose = ModelBiped.ArmPose.ITEM;
                if (player.func_184605_cv() > 0) {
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
                if (player.func_184605_cv() > 0) {
                    final EnumAction enumaction2 = itemstack2.func_77975_n();
                    if (enumaction2 == EnumAction.BLOCK) {
                        modelbiped$armpose2 = ModelBiped.ArmPose.BLOCK;
                    }
                }
            }
            if (player.func_184591_cq() == EnumHandSide.RIGHT) {
                this.field_187076_m = modelbiped$armpose;
                this.field_187075_l = modelbiped$armpose2;
            }
            else {
                this.field_187076_m = modelbiped$armpose2;
                this.field_187075_l = modelbiped$armpose;
            }
        }
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
