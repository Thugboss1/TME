// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.models;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.client.model.ModelRenderer;

public class ModelConstructsArmor extends ModelArmorBase
{
    public ModelRenderer pantsAnchor;
    public ModelRenderer belt;
    public ModelRenderer skirtLeft;
    public ModelRenderer skirtRight;
    public ModelRenderer skirtFront;
    public ModelRenderer skirtBack;
    public ModelRenderer legLeftAnchor;
    public ModelRenderer legRightAnchor;
    public ModelRenderer legLeft;
    public ModelRenderer legRight;
    public ModelRenderer bootLeftAnchor;
    public ModelRenderer bootRightAnchor;
    public ModelRenderer bootLeft;
    public ModelRenderer bootRight;
    public ModelRenderer bootPlateLeft;
    public ModelRenderer bootPlateRight;
    public ModelRenderer chestAnchor;
    public ModelRenderer chestBottom;
    public ModelRenderer chestTop;
    public ModelRenderer chestFront;
    public ModelRenderer chestBack;
    public ModelRenderer armLeftAnchor;
    public ModelRenderer armRightAnchor;
    public ModelRenderer shoulderLeft;
    public ModelRenderer shoulderLeftEx;
    public ModelRenderer gauntletLeft;
    public ModelRenderer shoulderRight;
    public ModelRenderer shoulderRightEx;
    public ModelRenderer gauntletRight;
    public ModelRenderer headAnchor;
    public ModelRenderer helmet;
    public ModelRenderer face;
    
    public ModelConstructsArmor(final EntityEquipmentSlot slotIn) {
        super(slotIn);
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        final float scale = 0.6f;
        this.headAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        (this.face = new ModelRenderer((ModelBase)this, 3, 10)).func_78793_a(0.0f, 0.0f, -1.5f);
        this.face.func_78790_a(-4.0f, -8.0f, -2.5f, 8, 8, 5, scale + 0.7f);
        (this.helmet = new ModelRenderer((ModelBase)this, 32, 48)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.helmet.func_78790_a(-4.0f, -8.0f, -4.0f, 8, 8, 8, scale + 0.4f);
        this.chestAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        (this.chestBack = new ModelRenderer((ModelBase)this, 50, 13)).func_78793_a(0.0f, 6.1f, 2.3f);
        this.chestBack.func_78790_a(-3.0f, 0.0f, -0.5f, 6, 3, 1, scale + 0.1f);
        (this.chestTop = new ModelRenderer((ModelBase)this, 0, 23)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.chestTop.func_78790_a(-5.0f, 0.0f, -3.0f, 10, 6, 6, scale + 0.1f);
        (this.chestFront = new ModelRenderer((ModelBase)this, 50, 13)).func_78793_a(0.0f, 6.1f, -2.3f);
        this.chestFront.func_78790_a(-3.0f, 0.0f, -0.5f, 6, 3, 1, scale + 0.1f);
        (this.chestBottom = new ModelRenderer((ModelBase)this, 0, 55)).func_78793_a(0.0f, 5.0f, 0.0f);
        this.chestBottom.func_78790_a(-4.0f, 0.0f, -2.0f, 8, 5, 4, scale + 0.1f);
        (this.armLeftAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(5.0f, 2.0f, 0.0f);
        (this.armRightAnchor = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(5.0f, 2.0f, 0.0f);
        (this.gauntletLeft = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(0.0f, 7.5f, 0.0f);
        this.gauntletLeft.func_78790_a(-1.0f, -2.0f, -2.5f, 4, 5, 5, scale + 0.2f);
        this.gauntletRight = new ModelRenderer((ModelBase)this, 36, 0);
        this.gauntletRight.field_78809_i = true;
        this.gauntletRight.func_78793_a(0.0f, 7.5f, 0.0f);
        this.gauntletRight.func_78790_a(-3.0f, -2.0f, -2.5f, 4, 5, 5, scale + 0.2f);
        (this.shoulderLeft = new ModelRenderer((ModelBase)this, 44, 28)).func_78793_a(0.0f, -2.0f, 0.0f);
        this.shoulderLeft.func_78790_a(-1.0f, -2.0f, -2.5f, 5, 4, 5, scale + 0.2f);
        this.setRotateAngle(this.shoulderLeft, 0.0f, 0.0f, -0.17453292f);
        this.shoulderRight = new ModelRenderer((ModelBase)this, 44, 28);
        this.shoulderRight.field_78809_i = true;
        this.shoulderRight.func_78793_a(0.0f, -2.0f, 0.0f);
        this.shoulderRight.func_78790_a(-4.0f, -2.0f, -2.5f, 5, 4, 5, scale + 0.2f);
        this.setRotateAngle(this.shoulderRight, 0.0f, 0.0f, 0.17453292f);
        this.shoulderRightEx = new ModelRenderer((ModelBase)this, 52, 20);
        this.shoulderRightEx.field_78809_i = true;
        this.shoulderRightEx.func_78793_a(-2.6f, -1.5f, 0.0f);
        this.shoulderRightEx.func_78790_a(-1.0f, 0.0f, -2.0f, 2, 4, 4, scale + 0.2f);
        this.setRotateAngle(this.shoulderRightEx, 0.0f, 0.0f, 0.08726646f);
        (this.shoulderLeftEx = new ModelRenderer((ModelBase)this, 52, 20)).func_78793_a(2.6f, -1.5f, 0.0f);
        this.shoulderLeftEx.func_78790_a(-1.0f, 0.0f, -2.0f, 2, 4, 4, scale + 0.2f);
        this.setRotateAngle(this.shoulderLeftEx, 0.0f, 0.0f, -0.08726646f);
        this.pantsAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        (this.belt = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 9.5f, 0.0f);
        this.belt.func_78790_a(-4.5f, 0.0f, -2.5f, 9, 2, 5, scale - 0.2f);
        (this.skirtFront = new ModelRenderer((ModelBase)this, 54, 7)).func_78793_a(0.0f, 11.5f, -2.5f);
        this.skirtFront.func_78790_a(-2.0f, 0.0f, -0.5f, 4, 5, 1, scale + 0.0f);
        this.setRotateAngle(this.skirtFront, -0.08726646f, 0.0f, 0.0f);
        this.skirtRight = new ModelRenderer((ModelBase)this, 36, 10);
        this.skirtRight.field_78809_i = true;
        this.skirtRight.func_78793_a(-4.5f, 11.5f, 0.0f);
        this.skirtRight.func_78790_a(-0.5f, 0.0f, -2.5f, 2, 6, 5, scale + 0.0f);
        this.setRotateAngle(this.skirtRight, 0.0f, 0.0f, 0.20943952f);
        (this.skirtLeft = new ModelRenderer((ModelBase)this, 36, 10)).func_78793_a(4.5f, 11.5f, 0.0f);
        this.skirtLeft.func_78790_a(-1.5f, 0.0f, -2.5f, 2, 6, 5, scale + 0.0f);
        this.setRotateAngle(this.skirtLeft, 0.0f, 0.0f, -0.20943952f);
        (this.skirtBack = new ModelRenderer((ModelBase)this, 54, 0)).func_78793_a(0.0f, 11.5f, 2.5f);
        this.skirtBack.func_78790_a(-2.0f, 0.0f, -0.5f, 4, 6, 1, scale + 0.0f);
        this.setRotateAngle(this.skirtBack, 0.08726646f, 0.0f, 0.0f);
        this.legLeftAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        this.legRightAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        this.legRight = new ModelRenderer((ModelBase)this, 0, 40);
        this.legRight.field_78809_i = true;
        this.legRight.func_78793_a(-1.9f, 0.0f, 0.0f);
        this.legRight.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 9, 4, scale + 0.1f);
        (this.legLeft = new ModelRenderer((ModelBase)this, 0, 40)).func_78793_a(1.9f, 0.0f, 0.0f);
        this.legLeft.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 9, 4, scale + 0.1f);
        this.bootLeftAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        this.bootRightAnchor = new ModelRenderer((ModelBase)this, 0, 0);
        this.bootPlateRight = new ModelRenderer((ModelBase)this, 38, 21);
        this.bootPlateRight.field_78809_i = true;
        this.bootPlateRight.func_78793_a(-2.0f, 5.1f, -2.0f);
        this.bootPlateRight.func_78790_a(-2.5f, 0.0f, -1.0f, 5, 5, 2, scale + 0.0f);
        (this.bootPlateLeft = new ModelRenderer((ModelBase)this, 38, 21)).func_78793_a(2.0f, 5.1f, -2.0f);
        this.bootPlateLeft.func_78790_a(-2.5f, 0.0f, -1.0f, 5, 5, 2, scale + 0.0f);
        (this.bootLeft = new ModelRenderer((ModelBase)this, 16, 43)).func_78793_a(1.9f, 6.0f, 0.0f);
        this.bootLeft.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 6, 4, scale + 0.4f);
        this.bootRight = new ModelRenderer((ModelBase)this, 16, 43);
        this.bootRight.field_78809_i = true;
        this.bootRight.func_78793_a(-1.9f, 6.0f, 0.0f);
        this.bootRight.func_78790_a(-2.0f, 0.0f, -2.0f, 4, 6, 4, scale + 0.4f);
        this.headAnchor.func_78792_a(this.helmet);
        this.headAnchor.func_78792_a(this.face);
        this.chestAnchor.func_78792_a(this.chestTop);
        this.chestTop.func_78792_a(this.chestBack);
        this.chestTop.func_78792_a(this.chestBottom);
        this.chestTop.func_78792_a(this.chestFront);
        this.armLeftAnchor.func_78792_a(this.shoulderLeft);
        this.armLeftAnchor.func_78792_a(this.shoulderLeftEx);
        this.armLeftAnchor.func_78792_a(this.gauntletLeft);
        this.armRightAnchor.func_78792_a(this.shoulderRight);
        this.armRightAnchor.func_78792_a(this.shoulderRightEx);
        this.armRightAnchor.func_78792_a(this.gauntletRight);
        this.pantsAnchor.func_78792_a(this.belt);
        this.pantsAnchor.func_78792_a(this.skirtBack);
        this.pantsAnchor.func_78792_a(this.skirtFront);
        this.pantsAnchor.func_78792_a(this.skirtLeft);
        this.pantsAnchor.func_78792_a(this.skirtRight);
        this.legLeftAnchor.func_78792_a(this.legLeft);
        this.legRightAnchor.func_78792_a(this.legRight);
        this.bootLeftAnchor.func_78792_a(this.bootPlateLeft);
        this.bootLeftAnchor.func_78792_a(this.bootLeft);
        this.bootRightAnchor.func_78792_a(this.bootPlateRight);
        this.bootRightAnchor.func_78792_a(this.bootRight);
    }
    
    public void func_78088_a(@Nullable final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.headAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.HEAD);
        this.chestAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.CHEST);
        this.armRightAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.CHEST);
        this.armLeftAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.CHEST);
        this.pantsAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.LEGS);
        this.legLeftAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.LEGS);
        this.legRightAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.LEGS);
        this.bootLeftAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.FEET);
        this.bootRightAnchor.field_78806_j = (this.slot == EntityEquipmentSlot.FEET);
        this.field_178720_f.field_78806_j = false;
        this.field_78116_c = this.headAnchor;
        this.field_78115_e = this.chestAnchor;
        this.field_178723_h = this.armRightAnchor;
        this.field_178724_i = this.armLeftAnchor;
        if (this.slot == EntityEquipmentSlot.LEGS) {
            this.field_78115_e = this.pantsAnchor;
            this.field_178722_k = this.legLeftAnchor;
            this.field_178721_j = this.legRightAnchor;
        }
        else {
            this.field_178722_k = this.bootLeftAnchor;
            this.field_178721_j = this.bootRightAnchor;
        }
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
