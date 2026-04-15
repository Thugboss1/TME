// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.model;

import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.model.ModelRenderer;
import vazkii.botania.client.model.armor.ModelArmor;

public class ModelArmorGoblinSlayerNew extends ModelArmor
{
    private final ModelRenderer plates;
    private final ModelRenderer bang2;
    private final ModelRenderer bang1;
    private final ModelRenderer ear;
    private final ModelRenderer hair;
    private final ModelRenderer hair2;
    private final ModelRenderer bone;
    private final ModelRenderer bone3;
    private final ModelRenderer bone7;
    private final ModelRenderer bone2;
    private final ModelRenderer bone8;
    private final ModelRenderer bone5;
    private final ModelRenderer handL;
    private final ModelRenderer bone4;
    private final ModelRenderer handR;
    private final ModelRenderer head;
    private final ModelRenderer body;
    private final ModelRenderer leftArm;
    private final ModelRenderer rightArm;
    private final ModelRenderer rightLeg;
    private final ModelRenderer leftLeg;
    private final ModelRenderer bootL;
    private final ModelRenderer bootR;
    
    public ModelArmorGoblinSlayerNew(final EntityEquipmentSlot slot) {
        super(slot);
        this.field_78090_t = 128;
        this.field_78089_u = 128;
        final float s = 0.01f;
        (this.head = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.head.field_78804_l.add(new ModelBox(this.head, 0, 18, -2.0f, -1.0f, -5.0f, 4, 2, 2, 0.0f, false));
        this.head.field_78804_l.add(new ModelBox(this.head, 4, 23, -1.5f, -6.0f, -5.0f, 1, 5, 1, 0.0f, false));
        this.head.field_78804_l.add(new ModelBox(this.head, 8, 23, 0.5f, -6.0f, -5.0f, 1, 5, 1, 0.0f, false));
        this.head.field_78804_l.add(new ModelBox(this.head, 0, 0, -4.5f, -8.5f, -4.5f, 9, 9, 9, 0.0f, false));
        (this.plates = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, -8.5f, -2.0f);
        this.setRotationAngle(this.plates, 0.0f, 0.7854f, 0.0f);
        this.head.func_78792_a(this.plates);
        this.plates.field_78804_l.add(new ModelBox(this.plates, 0, 49, -3.0f, -0.5f, -3.0f, 6, 1, 6, 0.0f, false));
        this.plates.field_78804_l.add(new ModelBox(this.plates, 0, 56, -3.0f, -1.5f, -2.0f, 5, 1, 5, 0.0f, false));
        this.plates.field_78804_l.add(new ModelBox(this.plates, 0, 65, -1.0f, -2.5f, 1.0f, 2, 1, 3, 0.0f, false));
        this.plates.field_78804_l.add(new ModelBox(this.plates, 0, 74, -3.0f, -0.5f, 3.0f, 4, 1, 1, 0.0f, false));
        this.plates.field_78804_l.add(new ModelBox(this.plates, 0, 69, -4.0f, -0.5f, -1.0f, 1, 1, 4, 0.0f, false));
        this.plates.field_78804_l.add(new ModelBox(this.plates, 0, 62, -4.0f, -2.5f, -1.0f, 5, 1, 2, 0.0f, false));
        this.plates.field_78804_l.add(new ModelBox(this.plates, 0, 35, -2.0f, 1.5f, -4.0f, 6, 1, 6, 0.0f, false));
        this.plates.field_78804_l.add(new ModelBox(this.plates, 0, 29, -1.5f, 2.5f, -3.5f, 5, 1, 5, 0.0f, false));
        this.plates.field_78804_l.add(new ModelBox(this.plates, 0, 42, -2.5f, 0.5f, -3.5f, 6, 1, 6, 0.0f, false));
        (this.bang2 = new ModelRenderer((ModelBase)this)).func_78793_a(-2.0f, 0.0f, -5.0f);
        this.setRotationAngle(this.bang2, 0.0f, 0.0f, -0.1745f);
        this.head.func_78792_a(this.bang2);
        this.bang2.field_78804_l.add(new ModelBox(this.bang2, 0, 22, -0.75f, -6.25f, 0.0f, 1, 6, 1, 0.0f, false));
        (this.bang1 = new ModelRenderer((ModelBase)this)).func_78793_a(2.0f, 0.0f, -4.0f);
        this.setRotationAngle(this.bang1, 0.0f, 0.0f, 0.1745f);
        this.head.func_78792_a(this.bang1);
        this.bang1.field_78804_l.add(new ModelBox(this.bang1, 12, 22, -0.25f, -6.25f, -1.0f, 1, 6, 1, 0.0f, false));
        (this.ear = new ModelRenderer((ModelBase)this)).func_78793_a(5.5f, -4.0f, 0.0f);
        this.setRotationAngle(this.ear, 0.7854f, 0.0f, 0.0f);
        this.head.func_78792_a(this.ear);
        this.ear.field_78804_l.add(new ModelBox(this.ear, 16, 18, -1.0f, -1.0f, -2.0f, 1, 3, 3, 0.0f, false));
        this.ear.field_78804_l.add(new ModelBox(this.ear, 16, 24, -11.0f, -1.0f, -2.0f, 1, 3, 3, 0.0f, false));
        (this.hair = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, -9.5f, 2.0f);
        this.setRotationAngle(this.hair, 0.1745f, -0.3491f, 0.0f);
        this.head.func_78792_a(this.hair);
        this.hair.field_78804_l.add(new ModelBox(this.hair, 35, 0, -1.5f, -0.5f, 0.25f, 3, 0, 4, 0.0f, false));
        (this.hair2 = new ModelRenderer((ModelBase)this)).func_78793_a(-0.25f, -9.5f, 2.25f);
        this.setRotationAngle(this.hair2, -0.3491f, 0.2618f, 0.0f);
        this.head.func_78792_a(this.hair2);
        this.hair2.field_78804_l.add(new ModelBox(this.hair2, 34, 4, -1.25f, -0.5f, 0.0f, 3, 0, 5, 0.0f, false));
        (this.body = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.body.field_78804_l.add(new ModelBox(this.body, 100, 0, -4.5f, -0.5f, -2.5f, 9, 13, 5, 0.0f, false));
        this.body.field_78804_l.add(new ModelBox(this.body, 50, 8, -5.0f, 6.0f, -3.0f, 10, 1, 6, 0.0f, false));
        this.body.field_78804_l.add(new ModelBox(this.body, 68, 0, -5.0f, 11.0f, -3.0f, 10, 2, 6, 0.0f, false));
        this.body.field_78804_l.add(new ModelBox(this.body, 110, 18, -4.0f, 0.0f, 2.25f, 8, 6, 1, 0.0f, false));
        (this.bone = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 7.0f, -2.5f);
        this.setRotationAngle(this.bone, 0.0f, 0.0f, -0.7854f);
        this.body.func_78792_a(this.bone);
        this.bone.field_78804_l.add(new ModelBox(this.bone, 50, 0, 5.5f, -4.0f, -1.0f, 1, 4, 1, 0.0f, false));
        this.bone.field_78804_l.add(new ModelBox(this.bone, 82, 8, -1.5f, -2.5f, -1.0f, 4, 4, 1, 0.0f, false));
        this.bone.field_78804_l.add(new ModelBox(this.bone, 54, 0, -0.5f, -5.5f, -2.0f, 6, 6, 1, 0.0f, false));
        this.bone.field_78804_l.add(new ModelBox(this.bone, 96, 18, -3.5f, -2.5f, 5.0f, 6, 6, 1, 0.0f, false));
        this.bone.field_78804_l.add(new ModelBox(this.bone, 46, 9, 0.0f, -6.5f, -1.0f, 4, 1, 1, 0.0f, false));
        this.bone.field_78804_l.add(new ModelBox(this.bone, 50, 15, 0.5f, -4.5f, -3.0f, 4, 2, 1, 0.0f, false));
        this.bone.field_78804_l.add(new ModelBox(this.bone, 60, 15, 2.5f, -2.5f, -3.0f, 2, 2, 1, 0.0f, false));
        this.bone.field_78804_l.add(new ModelBox(this.bone, 92, 8, -5.5f, 2.5f, -2.5f, 3, 3, 1, 0.0f, false));
        (this.bone3 = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 12.0f, 0.0f);
        this.setRotationAngle(this.bone3, 0.0f, 0.0f, 0.2618f);
        this.body.func_78792_a(this.bone3);
        this.bone3.field_78804_l.add(new ModelBox(this.bone3, 66, 15, -5.0f, -1.0f, -4.0f, 5, 2, 1, 0.0f, false));
        this.bone3.field_78804_l.add(new ModelBox(this.bone3, 66, 15, -5.0f, -1.0f, 3.0f, 5, 2, 1, 0.0f, false));
        this.bone3.field_78804_l.add(new ModelBox(this.bone3, 66, 21, -6.0f, -1.0f, -3.0f, 1, 2, 6, 0.0f, false));
        (this.bone7 = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.setRotationAngle(this.bone7, 0.0f, 0.0f, -0.5236f);
        this.bone3.func_78792_a(this.bone7);
        this.bone7.field_78804_l.add(new ModelBox(this.bone7, 66, 18, -5.0f, -0.25f, -4.0f, 5, 2, 1, 0.0f, false));
        this.bone7.field_78804_l.add(new ModelBox(this.bone7, 66, 18, -5.0f, -0.25f, 3.0f, 5, 2, 1, 0.0f, false));
        this.bone7.field_78804_l.add(new ModelBox(this.bone7, 80, 21, -6.0f, -0.25f, -3.0f, 1, 2, 6, 0.0f, false));
        (this.bone2 = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 12.0f, 0.0f);
        this.setRotationAngle(this.bone2, 0.0f, 0.0f, -0.2618f);
        this.body.func_78792_a(this.bone2);
        this.bone2.field_78804_l.add(new ModelBox(this.bone2, 78, 15, 0.0f, -1.0f, -4.0f, 5, 2, 1, 0.0f, false));
        this.bone2.field_78804_l.add(new ModelBox(this.bone2, 78, 15, 0.0f, -1.0f, 3.0f, 5, 2, 1, 0.0f, false));
        this.bone2.field_78804_l.add(new ModelBox(this.bone2, 66, 21, 5.0f, -1.0f, -3.0f, 1, 2, 6, 0.0f, false));
        (this.bone8 = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.setRotationAngle(this.bone8, 0.0f, 0.0f, 0.5236f);
        this.bone2.func_78792_a(this.bone8);
        this.bone8.field_78804_l.add(new ModelBox(this.bone8, 78, 18, 0.0f, -0.25f, -4.0f, 5, 2, 1, 0.0f, false));
        this.bone8.field_78804_l.add(new ModelBox(this.bone8, 78, 18, 0.0f, -0.25f, 3.0f, 5, 2, 1, 0.0f, false));
        this.bone8.field_78804_l.add(new ModelBox(this.bone8, 80, 21, 5.0f, -0.25f, -3.0f, 1, 2, 6, 0.0f, false));
        (this.leftArm = new ModelRenderer((ModelBase)this)).func_78793_a(-5.0f, 2.0f, 0.0f);
        this.leftArm.field_78804_l.add(new ModelBox(this.leftArm, 108, 48, -3.75f, 2.5f, -2.5f, 5, 8, 5, 0.0f, false));
        this.leftArm.field_78804_l.add(new ModelBox(this.leftArm, 98, 48, -4.25f, 3.0f, -2.0f, 1, 6, 4, 0.0f, false));
        (this.bone5 = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.setRotationAngle(this.bone5, 0.0f, 0.0f, 0.3491f);
        this.leftArm.func_78792_a(this.bone5);
        this.bone5.field_78804_l.add(new ModelBox(this.bone5, 100, 25, -5.25f, -4.0f, -3.5f, 7, 5, 7, 0.0f, false));
        (this.handL = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.setRotationAngle(this.handL, 0.0f, 0.0f, 0.1745f);
        this.leftArm.func_78792_a(this.handL);
        this.handL.field_78804_l.add(new ModelBox(this.handL, 104, 37, -4.0f, 0.0f, -3.0f, 6, 4, 6, 0.0f, false));
        (this.rightArm = new ModelRenderer((ModelBase)this)).func_78793_a(5.0f, 2.0f, 0.0f);
        this.rightArm.field_78804_l.add(new ModelBox(this.rightArm, 108, 48, -1.25f, 2.5f, -2.5f, 5, 8, 5, 0.0f, true));
        this.rightArm.field_78804_l.add(new ModelBox(this.rightArm, 98, 48, 3.25f, 3.0f, -2.0f, 1, 6, 4, 0.0f, true));
        (this.bone4 = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.setRotationAngle(this.bone4, 0.0f, 0.0f, -0.3491f);
        this.rightArm.func_78792_a(this.bone4);
        this.bone4.field_78804_l.add(new ModelBox(this.bone4, 100, 25, -1.75f, -4.0f, -3.5f, 7, 5, 7, 0.0f, true));
        (this.handR = new ModelRenderer((ModelBase)this)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.setRotationAngle(this.handR, 0.0f, 0.0f, -0.1745f);
        this.rightArm.func_78792_a(this.handR);
        this.handR.field_78804_l.add(new ModelBox(this.handR, 104, 37, -2.0f, 0.0f, -3.0f, 6, 4, 6, 0.0f, true));
        (this.leftLeg = new ModelRenderer((ModelBase)this)).func_78793_a(-1.9f, 12.0f, 0.0f);
        this.leftLeg.field_78804_l.add(new ModelBox(this.leftLeg, 112, 112, -2.0f, 0.0f, -2.0f, 4, 12, 4, 0.0f, false));
        this.leftLeg.field_78804_l.add(new ModelBox(this.leftLeg, 108, 61, -2.5f, -0.5f, -2.5f, 5, 13, 5, 0.0f, false));
        this.leftLeg.field_78804_l.add(new ModelBox(this.leftLeg, 98, 61, -2.0f, 1.0f, -3.5f, 4, 5, 1, 0.0f, false));
        this.leftLeg.field_78804_l.add(new ModelBox(this.leftLeg, 84, 70, -3.0f, 2.0f, -3.0f, 6, 3, 6, 0.0f, false));
        (this.bootL = new ModelRenderer((ModelBase)this)).func_78793_a(-1.9f, 12.0f, 0.0f);
        this.bootL.field_78804_l.add(new ModelBox(this.bootL, 24, 31, -3.0f, 8.0f, -3.0f, 6, 5, 6, 0.0f, false));
        this.bootL.field_78804_l.add(new ModelBox(this.bootL, 24, 42, -3.0f, 6.0f, 2.0f, 6, 2, 1, 0.0f, false));
        this.bootL.field_78804_l.add(new ModelBox(this.bootL, 24, 45, 2.0f, 6.0f, -1.0f, 1, 2, 3, 0.0f, false));
        this.bootL.field_78804_l.add(new ModelBox(this.bootL, 24, 45, -3.0f, 6.0f, -1.0f, 1, 2, 3, 0.0f, false));
        this.bootL.field_78804_l.add(new ModelBox(this.bootL, 29, 45, 2.0f, 7.0f, -2.0f, 1, 1, 1, 0.0f, false));
        this.bootL.field_78804_l.add(new ModelBox(this.bootL, 29, 45, -3.0f, 7.0f, -2.0f, 1, 1, 1, 0.0f, false));
        this.bootL.field_78804_l.add(new ModelBox(this.bootL, 24, 27, -2.0f, 10.0f, -4.0f, 4, 3, 1, 0.0f, false));
        this.bootL.field_78804_l.add(new ModelBox(this.bootL, 21, 33, -1.0f, 9.0f, -4.0f, 2, 1, 1, 0.0f, false));
        (this.bootR = new ModelRenderer((ModelBase)this)).func_78793_a(1.9f, 12.0f, 0.0f);
        this.bootR.field_78804_l.add(new ModelBox(this.bootR, 24, 31, -3.0f, 8.0f, -3.0f, 6, 5, 6, 0.0f, true));
        this.bootR.field_78804_l.add(new ModelBox(this.bootR, 24, 42, -3.0f, 6.0f, 2.0f, 6, 2, 1, 0.0f, true));
        this.bootR.field_78804_l.add(new ModelBox(this.bootR, 24, 45, -3.0f, 6.0f, -1.0f, 1, 2, 3, 0.0f, true));
        this.bootR.field_78804_l.add(new ModelBox(this.bootR, 24, 45, 2.0f, 6.0f, -1.0f, 1, 2, 3, 0.0f, true));
        this.bootR.field_78804_l.add(new ModelBox(this.bootR, 29, 45, -3.0f, 7.0f, -2.0f, 1, 1, 1, 0.0f, true));
        this.bootR.field_78804_l.add(new ModelBox(this.bootR, 29, 45, 2.0f, 7.0f, -2.0f, 1, 1, 1, 0.0f, true));
        this.bootR.field_78804_l.add(new ModelBox(this.bootR, 24, 27, -2.0f, 10.0f, -4.0f, 4, 3, 1, 0.0f, true));
        this.bootR.field_78804_l.add(new ModelBox(this.bootR, 21, 33, -1.0f, 9.0f, -4.0f, 2, 1, 1, 0.0f, true));
        (this.rightLeg = new ModelRenderer((ModelBase)this)).func_78793_a(1.9f, 12.0f, 0.0f);
        this.rightLeg.field_78804_l.add(new ModelBox(this.rightLeg, 112, 112, -2.0f, 0.0f, -2.0f, 4, 12, 4, 0.0f, true));
        this.rightLeg.field_78804_l.add(new ModelBox(this.rightLeg, 108, 61, -2.5f, -0.5f, -2.5f, 5, 13, 5, 0.0f, true));
        this.rightLeg.field_78804_l.add(new ModelBox(this.rightLeg, 98, 61, -2.1f, 1.0f, -3.5f, 4, 5, 1, 0.0f, true));
        this.rightLeg.field_78804_l.add(new ModelBox(this.rightLeg, 84, 70, -3.1f, 2.0f, -3.0f, 6, 3, 6, 0.0f, true));
    }
    
    public void func_78088_a(@Nonnull final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor) {
        this.head.field_78806_j = (this.slot == EntityEquipmentSlot.HEAD);
        this.body.field_78806_j = (this.slot == EntityEquipmentSlot.CHEST);
        this.leftArm.field_78806_j = (this.slot == EntityEquipmentSlot.CHEST);
        this.rightArm.field_78806_j = (this.slot == EntityEquipmentSlot.CHEST);
        this.leftLeg.field_78806_j = (this.slot == EntityEquipmentSlot.LEGS);
        this.rightLeg.field_78806_j = (this.slot == EntityEquipmentSlot.LEGS);
        this.bootL.field_78806_j = (this.slot == EntityEquipmentSlot.FEET);
        this.bootR.field_78806_j = (this.slot == EntityEquipmentSlot.FEET);
        this.field_178720_f.field_78806_j = false;
        this.field_78116_c = this.head;
        this.field_78115_e = this.body;
        this.field_178723_h = this.leftArm;
        this.field_178724_i = this.rightArm;
        if (this.slot == EntityEquipmentSlot.LEGS) {
            this.field_178721_j = this.leftLeg;
            this.field_178722_k = this.rightLeg;
        }
        else {
            this.field_178721_j = this.bootL;
            this.field_178722_k = this.bootR;
        }
        super.func_78088_a(entityIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
    }
    
    public void setRotationAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
