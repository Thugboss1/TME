// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model.armor;

import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.model.ModelRenderer;

public class ModelArmorElementium extends ModelArmor
{
    private final ModelRenderer helmAnchor;
    private final ModelRenderer helm;
    private final ModelRenderer helmFairy;
    private final ModelRenderer helmWing1r;
    private final ModelRenderer helmWing2l;
    private final ModelRenderer helmWing1l;
    private final ModelRenderer helmWing2r;
    private final ModelRenderer bodyAnchor;
    private final ModelRenderer bodyTop;
    private final ModelRenderer bodyBottom;
    private final ModelRenderer armLAnchor;
    private final ModelRenderer armL;
    private final ModelRenderer armLpauldron;
    private final ModelRenderer armLwing1;
    private final ModelRenderer armLwing2;
    private final ModelRenderer armRAnchor;
    private final ModelRenderer armR;
    private final ModelRenderer armRpauldron;
    private final ModelRenderer armRwing1;
    private final ModelRenderer armRwing2;
    private final ModelRenderer pantsAnchor;
    private final ModelRenderer belt;
    private final ModelRenderer legL;
    private final ModelRenderer legR;
    private final ModelRenderer bootL;
    private final ModelRenderer bootLwing1;
    private final ModelRenderer bootLwing2;
    private final ModelRenderer bootR;
    private final ModelRenderer bootRwing1;
    private final ModelRenderer bootRwing2;
    
    public ModelArmorElementium(final EntityEquipmentSlot slot) {
        super(slot);
        this.field_78090_t = 64;
        this.field_78089_u = 128;
        final float s = 0.01f;
        (this.helmAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.helmAnchor.func_78790_a(-1.0f, -2.0f, 0.0f, 2, 2, 2, s);
        (this.helm = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.helm.func_78790_a(-4.5f, -9.0f, -4.5f, 9, 9, 9, s);
        (this.helmFairy = new ModelRenderer((ModelBase)this, 36, 11)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.helmFairy.func_78790_a(-2.5f, -10.0f, -5.5f, 5, 5, 5, s);
        this.helmWing1l = new ModelRenderer((ModelBase)this, 36, 0);
        this.helmWing1l.field_78809_i = true;
        this.helmWing1l.func_78793_a(4.5f, -6.0f, -0.5f);
        this.helmWing1l.func_78790_a(-1.0f, -5.0f, 0.0f, 1, 5, 6, s);
        this.setRotateAngle(this.helmWing1l, 0.2617994f, 0.5235988f, 0.2617994f);
        (this.helmWing2l = new ModelRenderer((ModelBase)this, 50, 0)).func_78793_a(4.5f, -6.0f, -0.5f);
        this.helmWing2l.func_78790_a(-1.0f, 0.0f, 0.0f, 1, 3, 4, s);
        this.setRotateAngle(this.helmWing2l, -0.2617994f, 0.2617994f, -0.2617994f);
        (this.helmWing1r = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(-4.5f, -6.0f, -0.5f);
        this.helmWing1r.func_78790_a(0.0f, -5.0f, 0.0f, 1, 5, 6, s);
        this.setRotateAngle(this.helmWing1r, 0.2617994f, -0.5235988f, -0.2617994f);
        this.helmWing2r = new ModelRenderer((ModelBase)this, 50, 0);
        this.helmWing2r.field_78809_i = true;
        this.helmWing2r.func_78793_a(-4.5f, -6.0f, -0.5f);
        this.helmWing2r.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 4, s);
        this.setRotateAngle(this.helmWing2r, -0.2617994f, -0.2617994f, 0.2617994f);
        (this.bodyAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.bodyAnchor.func_78790_a(-1.0f, 0.0f, -1.0f, 2, 2, 2, s);
        (this.bodyTop = new ModelRenderer((ModelBase)this, 0, 19)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.bodyTop.func_78790_a(-4.5f, 0.0f, -3.0f, 9, 6, 6, s);
        (this.bodyBottom = new ModelRenderer((ModelBase)this, 0, 31)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.bodyBottom.func_78790_a(-3.5f, 5.0f, -2.5f, 7, 3, 5, s);
        this.armLAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        this.armLAnchor.field_78809_i = true;
        this.armLAnchor.func_78793_a(4.0f, 2.0f, 0.0f);
        this.armLAnchor.func_78790_a(0.0f, -1.0f, -1.0f, 2, 2, 2, s);
        this.armL = new ModelRenderer((ModelBase)this, 24, 40);
        this.armL.field_78809_i = true;
        this.armL.func_78793_a(0.0f, 0.0f, -0.0f);
        this.armL.func_78790_a(0.5f, 4.5f, -2.49f, 3, 6, 5, s);
        this.armLpauldron = new ModelRenderer((ModelBase)this, 0, 40);
        this.armLpauldron.field_78809_i = true;
        this.armLpauldron.func_78793_a(0.0f, 0.0f, 0.0f);
        this.armLpauldron.func_78790_a(-0.5f, -3.0f, -3.0f, 6, 7, 6, s);
        (this.armLwing1 = new ModelRenderer((ModelBase)this, 40, 35)).func_78793_a(6.0f, -1.0f, 0.0f);
        this.armLwing1.func_78790_a(0.0f, -4.0f, 0.0f, 0, 4, 5, s);
        this.setRotateAngle(this.armLwing1, 0.2617994f, 0.5235988f, 0.2617994f);
        (this.armLwing2 = new ModelRenderer((ModelBase)this, 40, 40)).func_78793_a(6.0f, -1.0f, 0.0f);
        this.armLwing2.func_78790_a(0.0f, 0.0f, 0.0f, 0, 3, 4, s);
        this.setRotateAngle(this.armLwing2, -0.2617994f, 0.2617994f, -0.2617994f);
        this.armRAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        this.armRAnchor.field_78809_i = true;
        this.armRAnchor.func_78793_a(-4.0f, 2.0f, 0.0f);
        this.armRAnchor.func_78790_a(-2.0f, -1.0f, -1.0f, 2, 2, 2, s);
        (this.armR = new ModelRenderer((ModelBase)this, 24, 40)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.armR.func_78790_a(-3.5f, 4.5f, -2.51f, 3, 6, 5, s);
        (this.armRpauldron = new ModelRenderer((ModelBase)this, 0, 40)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.armRpauldron.func_78790_a(-5.5f, -3.0f, -3.0f, 6, 7, 6, s);
        this.setRotateAngle(this.armRpauldron, 0.0f, 0.0f, 0.0017453292f);
        this.armRwing1 = new ModelRenderer((ModelBase)this, 40, 35);
        this.armRwing1.field_78809_i = true;
        this.armRwing1.func_78793_a(-6.5f, -1.0f, 0.0f);
        this.armRwing1.func_78790_a(0.0f, -4.0f, 0.0f, 0, 4, 5, s);
        this.setRotateAngle(this.armRwing1, 0.2617994f, -0.5235988f, -0.2617994f);
        this.armRwing2 = new ModelRenderer((ModelBase)this, 40, 40);
        this.armRwing2.field_78809_i = true;
        this.armRwing2.func_78793_a(-6.5f, -1.0f, 0.0f);
        this.armRwing2.func_78790_a(0.0f, 0.0f, 0.0f, 0, 3, 4, s);
        this.setRotateAngle(this.armRwing2, -0.2617994f, -0.2617994f, 0.2617994f);
        (this.pantsAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.pantsAnchor.func_78790_a(-1.0f, 0.0f, -1.0f, 2, 2, 2, s);
        (this.belt = new ModelRenderer((ModelBase)this, 0, 53)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.belt.func_78790_a(-4.5f, 8.0f, -3.0f, 9, 5, 6, s);
        this.legL = new ModelRenderer((ModelBase)this, 0, 64);
        this.legL.field_78809_i = true;
        this.legL.func_78793_a(1.9f, 12.0f, 0.0f);
        this.legL.func_78790_a(-2.39f, 0.0f, -2.49f, 5, 6, 5, s);
        (this.legR = new ModelRenderer((ModelBase)this, 0, 64)).func_78793_a(-1.9f, 12.0f, 0.0f);
        this.legR.func_78790_a(-2.61f, 0.0f, -2.51f, 5, 6, 5, s);
        this.bootL = new ModelRenderer((ModelBase)this, 0, 75);
        this.bootL.field_78809_i = true;
        this.bootL.func_78793_a(1.9f, 12.0f, 0.0f);
        this.bootL.func_78790_a(-2.39f, 8.5f, -2.49f, 5, 5, 5, s);
        (this.bootLwing1 = new ModelRenderer((ModelBase)this, 40, 40)).func_78793_a(2.5f, 8.5f, 0.0f);
        this.bootLwing1.func_78790_a(0.0f, -3.0f, 0.0f, 0, 3, 4, s);
        this.setRotateAngle(this.bootLwing1, 0.2617994f, 0.5235988f, 0.2617994f);
        (this.bootLwing2 = new ModelRenderer((ModelBase)this, 40, 44)).func_78793_a(2.5f, 8.5f, 0.0f);
        this.bootLwing2.func_78790_a(0.0f, 0.0f, 0.0f, 0, 2, 3, s);
        this.setRotateAngle(this.bootLwing2, -0.2617994f, 0.2617994f, -0.2617994f);
        (this.bootR = new ModelRenderer((ModelBase)this, 0, 75)).func_78793_a(-1.9f, 12.0f, 0.0f);
        this.bootR.func_78790_a(-2.61f, 8.5f, -2.51f, 5, 5, 5, s);
        this.bootRwing1 = new ModelRenderer((ModelBase)this, 40, 40);
        this.bootRwing1.field_78809_i = true;
        this.bootRwing1.func_78793_a(-2.6f, 8.5f, 0.0f);
        this.bootRwing1.func_78790_a(0.0f, -3.0f, 0.0f, 0, 3, 4, s);
        this.setRotateAngle(this.bootRwing1, 0.2617994f, -0.5235988f, -0.2617994f);
        this.bootRwing2 = new ModelRenderer((ModelBase)this, 40, 44);
        this.bootRwing2.field_78809_i = true;
        this.bootRwing2.func_78793_a(-2.5f, 8.5f, 0.0f);
        this.bootRwing2.func_78790_a(0.0f, 0.0f, 0.0f, 0, 2, 3, s);
        this.setRotateAngle(this.bootRwing2, -0.2617994f, -0.2617994f, 0.2617994f);
        this.helmAnchor.func_78792_a(this.helm);
        this.helm.func_78792_a(this.helmFairy);
        this.helm.func_78792_a(this.helmWing1l);
        this.helm.func_78792_a(this.helmWing2l);
        this.helm.func_78792_a(this.helmWing1r);
        this.helm.func_78792_a(this.helmWing2r);
        this.bodyAnchor.func_78792_a(this.bodyTop);
        this.bodyTop.func_78792_a(this.bodyBottom);
        this.armLAnchor.func_78792_a(this.armL);
        this.armL.func_78792_a(this.armLpauldron);
        this.armLpauldron.func_78792_a(this.armLwing1);
        this.armLpauldron.func_78792_a(this.armLwing2);
        this.armRAnchor.func_78792_a(this.armR);
        this.armR.func_78792_a(this.armRpauldron);
        this.armRpauldron.func_78792_a(this.armRwing1);
        this.armRpauldron.func_78792_a(this.armRwing2);
        this.pantsAnchor.func_78792_a(this.belt);
        this.belt.func_78792_a(this.legL);
        this.belt.func_78792_a(this.legR);
        this.bootL.func_78792_a(this.bootLwing1);
        this.bootL.func_78792_a(this.bootLwing2);
        this.bootR.func_78792_a(this.bootRwing1);
        this.bootR.func_78792_a(this.bootRwing2);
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
