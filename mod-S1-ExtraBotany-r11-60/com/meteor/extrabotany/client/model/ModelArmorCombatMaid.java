// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.model;

import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.model.ModelRenderer;
import vazkii.botania.client.model.armor.ModelArmor;

public class ModelArmorCombatMaid extends ModelArmor
{
    private final ModelRenderer helmAnchor;
    private final ModelRenderer ear1;
    private final ModelRenderer ear2;
    private final ModelRenderer hat;
    private final ModelRenderer bodyAnchor;
    private final ModelRenderer body;
    private final ModelRenderer oupai;
    private final ModelRenderer left;
    private final ModelRenderer right;
    private final ModelRenderer armLAnchor;
    private final ModelRenderer armRAnchor;
    private final ModelRenderer pantsAnchor;
    private final ModelRenderer a1;
    private final ModelRenderer a2;
    private final ModelRenderer a3;
    private final ModelRenderer a4;
    private final ModelRenderer b1;
    private final ModelRenderer b2;
    private final ModelRenderer legL;
    private final ModelRenderer legR;
    private final ModelRenderer legLeft;
    private final ModelRenderer legRight;
    private final ModelRenderer bootL;
    private final ModelRenderer bootR;
    
    public ModelArmorCombatMaid(final EntityEquipmentSlot slot) {
        super(slot);
        this.field_78090_t = 128;
        this.field_78089_u = 128;
        final float s = 0.01f;
        (this.helmAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.helmAnchor.func_78790_a(-1.0f, -2.0f, 0.0f, 2, 2, 2, s);
        (this.ear1 = new ModelRenderer((ModelBase)this, 1, 55)).func_78790_a(0.0f, 0.0f, 0.0f, 3, 3, 2, s);
        this.ear1.func_78793_a(-5.0f, -8.5f, -3.0f);
        this.ear1.func_78787_b(64, 32);
        this.ear1.field_78809_i = true;
        this.setRotateAngle(this.ear1, 0.0f, 0.0f, -0.9075712f);
        (this.ear2 = new ModelRenderer((ModelBase)this, 12, 55)).func_78790_a(0.0f, 0.0f, 0.0f, 3, 3, 2, s);
        this.ear2.func_78793_a(3.0f, -10.8f, -3.0f);
        this.ear2.func_78787_b(64, 32);
        this.ear2.field_78809_i = true;
        this.setRotateAngle(this.ear2, 0.0f, 0.0f, 0.9075712f);
        (this.hat = new ModelRenderer((ModelBase)this, 1, 61)).func_78789_a(0.0f, 0.0f, 0.0f, 10, 4, 1);
        this.hat.func_78793_a(-5.0f, -9.0f, -2.0f);
        this.hat.func_78787_b(64, 32);
        this.hat.field_78809_i = true;
        this.setRotateAngle(this.hat, 0.0f, 0.0f, 0.0f);
        (this.bodyAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.bodyAnchor.func_78790_a(-1.0f, 0.0f, -1.0f, 2, 2, 2, s);
        (this.body = new ModelRenderer((ModelBase)this, 16, 16)).func_78789_a(-4.0f, 0.0f, -2.0f, 8, 12, 4);
        this.body.func_78793_a(0.0f, 0.0f, 0.0f);
        this.body.func_78787_b(64, 32);
        this.body.field_78809_i = true;
        this.setRotateAngle(this.body, 0.0f, 0.0f, 0.0f);
        (this.oupai = new ModelRenderer((ModelBase)this, 1, 67)).func_78789_a(0.0f, 0.0f, 0.0f, 6, 4, 3);
        this.oupai.func_78793_a(-3.0f, 1.0f, -4.0f);
        this.oupai.func_78787_b(64, 32);
        this.oupai.field_78809_i = true;
        this.setRotateAngle(this.oupai, 0.1745329f, 0.0f, 0.0f);
        (this.left = new ModelRenderer((ModelBase)this, 1, 75)).func_78790_a(0.0f, 0.0f, 0.0f, 5, 4, 6, s);
        this.left.func_78793_a(-1.0f, -2.0f, -3.0f);
        this.left.func_78787_b(64, 32);
        this.left.field_78809_i = true;
        this.setRotateAngle(this.left, 0.0f, 0.0f, 0.0f);
        (this.right = new ModelRenderer((ModelBase)this, 24, 75)).func_78790_a(0.0f, 0.0f, 0.0f, 5, 4, 6, s);
        this.right.func_78793_a(-4.0f, -2.0f, -3.0f);
        this.right.func_78787_b(64, 32);
        this.right.field_78809_i = true;
        this.setRotateAngle(this.right, 0.0f, 0.0f, 0.0f);
        this.armLAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        this.armLAnchor.field_78809_i = true;
        this.armLAnchor.func_78793_a(4.0f, 2.0f, 0.0f);
        this.armLAnchor.func_78790_a(0.0f, -1.0f, -1.0f, 2, 2, 2, s);
        this.armRAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        this.armRAnchor.field_78809_i = true;
        this.armRAnchor.func_78793_a(-4.0f, 2.0f, 0.0f);
        this.armRAnchor.func_78790_a(-2.0f, -1.0f, -1.0f, 2, 2, 2, s);
        (this.pantsAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.pantsAnchor.func_78790_a(-1.0f, 0.0f, -1.0f, 2, 2, 2, s);
        (this.legR = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-2.0f, 0.0f, -2.0f, 0, 0, 0, s);
        this.legR.func_78793_a(-2.0f, 12.0f, 0.0f);
        this.legR.func_78787_b(64, 32);
        this.legR.field_78809_i = true;
        this.setRotateAngle(this.legR, 0.0f, 0.0f, 0.0f);
        (this.legL = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-2.0f, 0.0f, -2.0f, 0, 0, 0, s);
        this.legL.func_78793_a(2.0f, 12.0f, 0.0f);
        this.legL.func_78787_b(64, 32);
        this.legL.field_78809_i = true;
        this.setRotateAngle(this.legL, 0.0f, 0.0f, 0.0f);
        (this.b2 = new ModelRenderer((ModelBase)this, 1, 32)).func_78789_a(0.0f, 0.0f, 0.0f, 6, 4, 1);
        this.b2.func_78793_a(-3.0f, 9.0f, -2.0f);
        this.b2.func_78787_b(64, 32);
        this.b2.field_78809_i = true;
        this.setRotateAngle(this.b2, -0.5235988f, 0.0f, 0.0f);
        (this.b1 = new ModelRenderer((ModelBase)this, 16, 32)).func_78789_a(0.0f, 0.0f, 0.0f, 6, 4, 1);
        this.b1.func_78793_a(-3.0f, 9.0f, 1.0f);
        this.b1.func_78787_b(64, 32);
        this.b1.field_78809_i = true;
        this.setRotateAngle(this.b1, 0.5235988f, 0.0f, 0.0f);
        (this.a4 = new ModelRenderer((ModelBase)this, 1, 38)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 5, 4);
        this.a4.func_78793_a(3.0f, 9.0f, -2.0f);
        this.a4.func_78787_b(64, 32);
        this.a4.field_78809_i = true;
        this.setRotateAngle(this.a4, 0.0f, 0.0f, -0.3490659f);
        (this.a3 = new ModelRenderer((ModelBase)this, 1, 48)).func_78789_a(0.0f, 0.0f, 0.0f, 8, 5, 1);
        this.a3.func_78793_a(-4.0f, 9.0f, -2.0f);
        this.a3.func_78787_b(64, 32);
        this.a3.field_78809_i = true;
        this.setRotateAngle(this.a3, -0.3490659f, 0.0f, 0.0f);
        (this.a2 = new ModelRenderer((ModelBase)this, 12, 38)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 5, 4);
        this.a2.func_78793_a(-4.0f, 9.0f, -2.0f);
        this.a2.func_78787_b(64, 32);
        this.a2.field_78809_i = true;
        this.setRotateAngle(this.a2, 0.0f, 0.0f, 0.3490659f);
        (this.a1 = new ModelRenderer((ModelBase)this, 20, 48)).func_78789_a(0.0f, 0.0f, 0.0f, 8, 5, 1);
        this.a1.func_78793_a(-4.0f, 9.0f, 1.0f);
        this.a1.func_78787_b(64, 32);
        this.a1.field_78809_i = true;
        this.setRotateAngle(this.a1, 0.3490659f, 0.0f, 0.0f);
        (this.legRight = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-2.0f, 0.0f, -2.0f, 4, 12, 4, s);
        this.legRight.func_78793_a(0.0f, 0.0f, 0.0f);
        this.legRight.func_78787_b(64, 32);
        this.legRight.field_78809_i = true;
        this.setRotateAngle(this.legRight, 0.0f, 0.0f, 0.0f);
        (this.legLeft = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-2.0f, 0.0f, -2.0f, 4, 12, 4, s);
        this.legLeft.func_78793_a(0.0f, 0.0f, 0.0f);
        this.legLeft.func_78787_b(64, 32);
        this.legLeft.field_78809_i = true;
        this.setRotateAngle(this.legLeft, 0.0f, 0.0f, 0.0f);
        this.bootL = new ModelRenderer((ModelBase)this, 0, 0);
        this.bootL.field_78809_i = true;
        this.bootL.func_78793_a(1.9f, 12.0f, 0.0f);
        this.bootL.func_78790_a(-2.39f, 8.5f, -2.49f, 2, 2, 2, s);
        (this.bootR = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(-2.0f, 12.0f, 0.0f);
        this.bootR.func_78790_a(-2.5f, 8.5f, -2.51f, 2, 2, 2, s);
        this.helmAnchor.func_78792_a(this.hat);
        this.helmAnchor.func_78792_a(this.ear1);
        this.helmAnchor.func_78792_a(this.ear2);
        this.bodyAnchor.func_78792_a(this.body);
        this.body.func_78792_a(this.oupai);
        this.armLAnchor.func_78792_a(this.left);
        this.armRAnchor.func_78792_a(this.right);
        this.pantsAnchor.func_78792_a(this.a1);
        this.pantsAnchor.func_78792_a(this.a2);
        this.pantsAnchor.func_78792_a(this.a3);
        this.pantsAnchor.func_78792_a(this.a4);
        this.pantsAnchor.func_78792_a(this.b1);
        this.pantsAnchor.func_78792_a(this.b2);
        this.bootL.func_78792_a(this.legLeft);
        this.bootR.func_78792_a(this.legRight);
    }
    
    public void func_78088_a(@Nonnull final Entity entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.helmAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.HEAD);
        this.bodyAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.CHEST);
        this.armRAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.CHEST);
        this.armLAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.CHEST);
        this.legR.field_78806_j = (this.slot == EntityEquipmentSlot.LEGS);
        this.legL.field_78806_j = (this.slot == EntityEquipmentSlot.LEGS);
        this.bootL.field_78806_j = (this.slot == EntityEquipmentSlot.FEET);
        this.bootR.field_78806_j = (this.slot == EntityEquipmentSlot.FEET);
        this.field_178720_f.field_78806_j = false;
        this.field_78116_c = this.helmAnchor;
        this.field_78115_e = this.bodyAnchor;
        this.field_178723_h = this.armRAnchor;
        this.field_178724_i = this.armLAnchor;
        if (this.slot == EntityEquipmentSlot.LEGS) {
            this.field_78115_e = this.pantsAnchor;
            this.field_178721_j = this.legR;
            this.field_178722_k = this.legL;
        }
        else {
            this.field_178721_j = this.bootR;
            this.field_178722_k = this.bootL;
        }
        super.func_78088_a(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
    }
}
