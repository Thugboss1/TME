// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import com.brandon3055.draconicevolution.client.model.ModelRenderOBJ;
import net.minecraft.client.model.ModelBiped;

public class ModelChaoticArmor extends ModelBiped
{
    public ModelRenderOBJ head;
    public ModelRenderOBJ body;
    public ModelRenderOBJ rightArm;
    public ModelRenderOBJ leftArm;
    public ModelRenderOBJ belt;
    public ModelRenderOBJ rightLeg;
    public ModelRenderOBJ leftLeg;
    public ModelRenderOBJ rightBoot;
    public ModelRenderOBJ leftBoot;
    
    public ModelChaoticArmor(final float modelSize, final boolean isHelmet, final boolean isChestPiece, final boolean isLeggings, final boolean isBoots) {
        super(modelSize);
        this.head = new ModelRenderOBJ((ModelBase)this, ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_helmet.obj"), ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_helmet"));
        this.body = new ModelRenderOBJ((ModelBase)this, ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_body.obj"), ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_body"));
        this.rightArm = new ModelRenderOBJ((ModelBase)this, ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_right_arm.obj"), ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_right_arm"));
        this.leftArm = new ModelRenderOBJ((ModelBase)this, ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_left_arm.obj"), ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_left_arm"));
        this.belt = new ModelRenderOBJ((ModelBase)this, ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_belt.obj"), ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_belt"));
        this.rightLeg = new ModelRenderOBJ((ModelBase)this, ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_right_leg.obj"), ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_right_leg"));
        this.leftLeg = new ModelRenderOBJ((ModelBase)this, ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_left_leg.obj"), ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_left_leg"));
        this.rightBoot = new ModelRenderOBJ((ModelBase)this, ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_right_boot.obj"), ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_right_boot"));
        this.leftBoot = new ModelRenderOBJ((ModelBase)this, ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_left_boot.obj"), ResourceHelperDE.getResourceRAW("draconicadditions:models/armor/chaotic_left_boot"));
        this.field_78116_c.field_78804_l.clear();
        this.field_178720_f.field_78804_l.clear();
        this.field_78115_e.field_78804_l.clear();
        this.field_178723_h.field_78804_l.clear();
        this.field_178724_i.field_78804_l.clear();
        this.field_178722_k.field_78804_l.clear();
        this.field_178721_j.field_78804_l.clear();
        this.body.field_82908_p = 0.755f;
        this.rightArm.field_82908_p = 0.755f;
        this.leftArm.field_82908_p = 0.755f;
        this.head.field_82908_p = 0.0f;
        this.head.field_82906_o = -0.05f;
        this.head.field_82907_q = 0.05f;
        this.body.field_82908_p = 0.75f;
        this.body.field_82907_q = -0.06f;
        this.rightArm.field_82908_p = 0.8f;
        this.rightArm.field_82906_o = -0.2f;
        this.rightArm.field_82907_q = -0.04f;
        this.leftArm.field_82908_p = 0.8f;
        this.leftArm.field_82906_o = 0.2f;
        this.leftArm.field_82907_q = -0.04f;
        this.belt.field_82908_p = 0.756f;
        this.belt.field_82907_q = -0.04f;
        this.rightLeg.field_82908_p = 0.6f;
        this.rightLeg.field_82906_o = -0.085f;
        this.leftLeg.field_82908_p = 0.6f;
        this.leftLeg.field_82906_o = 0.085f;
        this.rightBoot.field_82908_p = 0.76f;
        this.rightBoot.field_82906_o = -0.03f;
        this.leftBoot.field_82908_p = 0.76f;
        this.leftBoot.field_82906_o = 0.03f;
        this.leftLeg.scale = 0.071428575f;
        this.rightLeg.scale = 0.071428575f;
        this.leftBoot.scale = 0.071428575f;
        this.rightBoot.scale = 0.071428575f;
        this.leftArm.scale = 0.072992705f;
        this.rightArm.scale = 0.072992705f;
        if (isHelmet) {
            this.field_78116_c.func_78792_a((ModelRenderer)this.head);
        }
        if (isChestPiece) {
            this.field_78115_e.func_78792_a((ModelRenderer)this.body);
            this.field_178724_i.func_78792_a((ModelRenderer)this.leftArm);
            this.field_178723_h.func_78792_a((ModelRenderer)this.rightArm);
        }
        if (isLeggings) {
            this.field_178722_k.func_78792_a((ModelRenderer)this.leftLeg);
            this.field_178721_j.func_78792_a((ModelRenderer)this.rightLeg);
            this.field_78115_e.func_78792_a((ModelRenderer)this.belt);
        }
        if (isBoots) {
            this.field_178722_k.func_78792_a((ModelRenderer)this.leftBoot);
            this.field_178721_j.func_78792_a((ModelRenderer)this.rightBoot);
        }
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        if (entity == null || entity instanceof EntityArmorStand) {
            this.field_78117_n = false;
            this.field_78093_q = false;
            this.field_78091_s = false;
            this.field_178723_h.field_78795_f = 0.0f;
            this.field_178723_h.field_78796_g = 0.0f;
            this.field_178723_h.field_78808_h = 0.0f;
            this.field_178724_i.field_78795_f = 0.0f;
            this.field_178724_i.field_78796_g = 0.0f;
            this.field_178724_i.field_78808_h = 0.0f;
            this.field_78115_e.field_78795_f = 0.0f;
            this.field_78115_e.field_78796_g = 0.0f;
            this.field_78115_e.field_78808_h = 0.0f;
            this.field_78116_c.field_78795_f = 0.0f;
            this.field_78116_c.field_78796_g = 0.0f;
            this.field_78116_c.field_78808_h = 0.0f;
            this.field_178722_k.field_78795_f = 0.0f;
            this.field_178722_k.field_78796_g = 0.0f;
            this.field_178722_k.field_78808_h = 0.0f;
            this.field_178721_j.field_78795_f = 0.0f;
            this.field_178721_j.field_78796_g = 0.0f;
            this.func_78087_a(this.field_178721_j.field_78808_h = 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null);
        }
        else {
            super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        }
        GlStateManager.func_179094_E();
        if (entity.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        this.field_78116_c.func_78785_a(0.1f);
        this.field_178723_h.func_78785_a(0.06666667f);
        this.field_178724_i.func_78785_a(0.06666667f);
        this.field_78115_e.func_78785_a(0.06666667f);
        this.field_178721_j.func_78785_a(0.0625f);
        this.field_178722_k.func_78785_a(0.0625f);
        GlStateManager.func_179121_F();
    }
    
    public void func_78087_a(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float scale, final Entity p_78087_7_) {
        this.field_178723_h.field_78808_h = 0.0f;
        this.field_178724_i.field_78808_h = 0.0f;
        this.field_178723_h.field_78798_e = 0.0f;
        this.field_178724_i.field_78798_e = 0.0f;
        this.field_178721_j.field_78796_g = 0.0f;
        this.field_178722_k.field_78796_g = 0.0f;
        this.field_178723_h.field_78796_g = 0.0f;
        this.field_178724_i.field_78796_g = 0.0f;
        this.field_78115_e.field_78795_f = 0.0f;
        this.field_178721_j.field_78798_e = 0.1f;
        this.field_178722_k.field_78798_e = 0.1f;
        this.field_178721_j.field_78797_d = 12.0f;
        this.field_178722_k.field_78797_d = 12.0f;
        this.field_78116_c.field_78797_d = 0.0f;
        this.field_178720_f.field_78797_d = 0.0f;
        this.leftLeg.field_78798_e = 0.0f;
        this.rightLeg.field_78798_e = 0.0f;
        this.field_178723_h.field_78808_h = 0.0f;
        this.field_178724_i.field_78808_h = 0.0f;
    }
}
