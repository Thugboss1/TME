// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model.armor;

import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.model.ModelRenderer;

public class ModelArmorManasteel extends ModelArmor
{
    private final ModelRenderer helmAnchor;
    private final ModelRenderer helm;
    private final ModelRenderer helmTop;
    private final ModelRenderer helmCrystal;
    private final ModelRenderer bodyAnchor;
    private final ModelRenderer bodyTop;
    private final ModelRenderer bodyBottom;
    private final ModelRenderer armLAnchor;
    private final ModelRenderer armL;
    private final ModelRenderer armLpauldron;
    private final ModelRenderer armLcrystal;
    private final ModelRenderer armRAnchor;
    private final ModelRenderer armR;
    private final ModelRenderer armRpauldron;
    private final ModelRenderer armRcrystal;
    private final ModelRenderer pantsAnchor;
    private final ModelRenderer belt;
    private final ModelRenderer legL;
    private final ModelRenderer legR;
    private final ModelRenderer bootL;
    private final ModelRenderer bootLcrystal;
    private final ModelRenderer bootR;
    private final ModelRenderer bootRcrystal;
    
    public ModelArmorManasteel(final EntityEquipmentSlot slot) {
        super(slot);
        this.field_78090_t = 64;
        this.field_78089_u = 128;
        final float s = 0.01f;
        (this.helmAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.helmAnchor.func_78790_a(-1.0f, -2.0f, 0.0f, 2, 2, 2, s);
        (this.helm = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.helm.func_78790_a(-4.5f, -8.5f, -4.5f, 9, 9, 9, s);
        (this.helmTop = new ModelRenderer((ModelBase)this, 36, 6)).func_78793_a(0.0f, -8.5f, 3.5f);
        this.helmTop.func_78790_a(-1.5f, 0.0f, -7.0f, 3, 3, 7, s);
        this.setRotateAngle(this.helmTop, -0.2617994f, 0.0f, 0.0f);
        (this.helmCrystal = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(0.0f, -7.5f, -4.5f);
        this.helmCrystal.func_78790_a(-1.5f, -4.0f, -1.0f, 3, 5, 1, s);
        this.setRotateAngle(this.helmCrystal, 0.08726646f, 0.0f, 0.0f);
        (this.bodyAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.bodyAnchor.func_78790_a(-1.0f, 0.0f, -1.0f, 2, 2, 2, s);
        (this.bodyTop = new ModelRenderer((ModelBase)this, 0, 18)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.bodyTop.func_78790_a(-4.5f, -0.5f, -3.0f, 9, 6, 6, s);
        this.setRotateAngle(this.bodyTop, 0.0f, 0.0f, 0.0f);
        (this.bodyBottom = new ModelRenderer((ModelBase)this, 0, 30)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.bodyBottom.func_78790_a(-2.5f, 5.5f, -2.5f, 5, 3, 5, 0.0f);
        this.armLAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        this.armLAnchor.field_78809_i = true;
        this.armLAnchor.func_78793_a(4.0f, 2.0f, 0.0f);
        this.armLAnchor.func_78790_a(0.0f, -1.0f, -1.0f, 2, 2, 2, s);
        this.armL = new ModelRenderer((ModelBase)this, 22, 40);
        this.armL.field_78809_i = true;
        this.armL.func_78793_a(0.0f, 0.0f, 0.0f);
        this.armL.func_78790_a(1.5f, 2.0f, -2.49f, 2, 6, 5, s);
        this.armLpauldron = new ModelRenderer((ModelBase)this, 0, 40);
        this.armLpauldron.field_78809_i = true;
        this.armLpauldron.func_78793_a(0.0f, 0.0f, 0.0f);
        this.armLpauldron.func_78790_a(-0.5f, -3.0f, -3.0f, 5, 4, 6, s);
        this.armLcrystal = new ModelRenderer((ModelBase)this, 36, 40);
        this.armLcrystal.field_78809_i = true;
        this.armLcrystal.func_78793_a(2.0f, -2.5f, 0.0f);
        this.armLcrystal.func_78790_a(-0.5f, -2.5f, -1.5f, 2, 3, 3, s);
        this.setRotateAngle(this.armLcrystal, 0.0f, 0.0f, -0.08726646f);
        this.armRAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        this.armRAnchor.field_78809_i = true;
        this.armRAnchor.func_78793_a(-4.0f, 2.0f, 0.0f);
        this.armRAnchor.func_78790_a(-2.0f, -1.0f, -1.0f, 2, 2, 2, s);
        (this.armR = new ModelRenderer((ModelBase)this, 22, 40)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.armR.func_78790_a(-3.5f, 2.0f, -2.51f, 2, 6, 5, s);
        (this.armRpauldron = new ModelRenderer((ModelBase)this, 0, 40)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.armRpauldron.func_78790_a(-4.5f, -3.0f, -3.0f, 5, 4, 6, s);
        (this.armRcrystal = new ModelRenderer((ModelBase)this, 36, 40)).func_78793_a(-2.0f, -2.5f, 0.0f);
        this.armRcrystal.func_78790_a(-1.5f, -2.5f, -1.5f, 2, 3, 3, s);
        this.setRotateAngle(this.armRcrystal, 0.0f, 0.0f, 0.08726646f);
        (this.pantsAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.pantsAnchor.func_78790_a(-1.0f, 0.0f, -1.0f, 2, 2, 2, s);
        (this.belt = new ModelRenderer((ModelBase)this, 0, 51)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.belt.func_78790_a(-4.5f, 9.0f, -3.0f, 9, 3, 6, s);
        this.legL = new ModelRenderer((ModelBase)this, 0, 60);
        this.legL.field_78809_i = true;
        this.legL.func_78793_a(1.9f, 12.0f, 0.0f);
        this.legL.func_78790_a(-0.39f, 0.0f, -2.49f, 3, 6, 5, s);
        (this.legR = new ModelRenderer((ModelBase)this, 0, 60)).func_78793_a(-1.9f, 12.0f, 0.0f);
        this.legR.func_78790_a(-2.61f, 0.0f, -2.51f, 3, 6, 5, s);
        this.bootL = new ModelRenderer((ModelBase)this, 0, 71);
        this.bootL.field_78809_i = true;
        this.bootL.func_78793_a(1.9f, 12.0f, 0.0f);
        this.bootL.func_78790_a(-2.39f, 8.5f, -2.49f, 5, 4, 5, s);
        this.bootLcrystal = new ModelRenderer((ModelBase)this, 36, 46);
        this.bootLcrystal.field_78809_i = true;
        this.bootLcrystal.func_78793_a(2.5f, 9.0f, 2.0f);
        this.bootLcrystal.func_78790_a(-1.0f, -2.0f, -1.5f, 2, 3, 3, s);
        this.setRotateAngle(this.bootLcrystal, 0.0f, 0.0f, 0.08726646f);
        (this.bootR = new ModelRenderer((ModelBase)this, 0, 71)).func_78793_a(-2.0f, 12.0f, 0.0f);
        this.bootR.func_78790_a(-2.5f, 8.5f, -2.51f, 5, 4, 5, s);
        (this.bootRcrystal = new ModelRenderer((ModelBase)this, 36, 46)).func_78793_a(-2.5f, 9.0f, 2.0f);
        this.bootRcrystal.func_78790_a(-1.0f, -2.0f, -1.5f, 2, 3, 3, s);
        this.setRotateAngle(this.bootRcrystal, 0.0f, 0.0f, -0.08726646f);
        this.helmAnchor.func_78792_a(this.helm);
        this.helm.func_78792_a(this.helmTop);
        this.helm.func_78792_a(this.helmCrystal);
        this.bodyAnchor.func_78792_a(this.bodyTop);
        this.bodyTop.func_78792_a(this.bodyBottom);
        this.armLAnchor.func_78792_a(this.armL);
        this.armL.func_78792_a(this.armLpauldron);
        this.armLpauldron.func_78792_a(this.armLcrystal);
        this.armRAnchor.func_78792_a(this.armR);
        this.armR.func_78792_a(this.armRpauldron);
        this.armRpauldron.func_78792_a(this.armRcrystal);
        this.pantsAnchor.func_78792_a(this.belt);
        this.belt.func_78792_a(this.legL);
        this.belt.func_78792_a(this.legR);
        this.bootL.func_78792_a(this.bootLcrystal);
        this.bootR.func_78792_a(this.bootRcrystal);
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
