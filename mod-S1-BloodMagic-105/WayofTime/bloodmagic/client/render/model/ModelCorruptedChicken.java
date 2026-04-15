// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.model;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelCorruptedChicken extends ModelBase
{
    public ModelRenderer head;
    public ModelRenderer body;
    public ModelRenderer rightLeg;
    public ModelRenderer leftLeg;
    public ModelRenderer rightWing;
    public ModelRenderer leftWing;
    public ModelRenderer bill;
    public ModelRenderer chin;
    
    public ModelCorruptedChicken(final float scale) {
        (this.head = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-2.0f, -6.0f, -2.0f, 4, 6, 3, scale);
        this.head.func_78793_a(0.0f, 15.0f, -4.0f);
        (this.bill = new ModelRenderer((ModelBase)this, 14, 0)).func_78790_a(-2.0f, -4.0f, -4.0f, 4, 2, 2, scale);
        this.bill.func_78793_a(0.0f, 15.0f, -4.0f);
        (this.chin = new ModelRenderer((ModelBase)this, 14, 4)).func_78790_a(-1.0f, -2.0f, -3.0f, 2, 2, 2, scale);
        this.chin.func_78793_a(0.0f, 15.0f, -4.0f);
        (this.body = new ModelRenderer((ModelBase)this, 0, 9)).func_78790_a(-3.0f, -4.0f, -3.0f, 6, 8, 6, scale);
        this.body.func_78793_a(0.0f, 16.0f, 0.0f);
        (this.rightLeg = new ModelRenderer((ModelBase)this, 26, 0)).func_78790_a(-1.0f, 0.0f, -3.0f, 3, 5, 3, scale);
        this.rightLeg.func_78793_a(-2.0f, 19.0f, 1.0f);
        (this.leftLeg = new ModelRenderer((ModelBase)this, 26, 0)).func_78790_a(-1.0f, 0.0f, -3.0f, 3, 5, 3, scale);
        this.leftLeg.func_78793_a(1.0f, 19.0f, 1.0f);
        (this.rightWing = new ModelRenderer((ModelBase)this, 24, 13)).func_78790_a(0.0f, 0.0f, -3.0f, 1, 4, 6, scale);
        this.rightWing.func_78793_a(-4.0f, 13.0f, 0.0f);
        (this.leftWing = new ModelRenderer((ModelBase)this, 24, 13)).func_78790_a(-1.0f, 0.0f, -3.0f, 1, 4, 6, scale);
        this.leftWing.func_78793_a(4.0f, 13.0f, 0.0f);
    }
    
    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entityIn);
        if (this.field_78091_s) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 5.0f * scale, 2.0f * scale);
            this.head.func_78785_a(scale);
            this.bill.func_78785_a(scale);
            this.chin.func_78785_a(scale);
            GlStateManager.func_179121_F();
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179109_b(0.0f, 24.0f * scale, 0.0f);
            this.body.func_78785_a(scale);
            this.rightLeg.func_78785_a(scale);
            this.leftLeg.func_78785_a(scale);
            this.rightWing.func_78785_a(scale);
            this.leftWing.func_78785_a(scale);
            GlStateManager.func_179121_F();
        }
        else {
            this.head.func_78785_a(scale);
            this.bill.func_78785_a(scale);
            this.chin.func_78785_a(scale);
            this.body.func_78785_a(scale);
            this.rightLeg.func_78785_a(scale);
            this.leftLeg.func_78785_a(scale);
            this.rightWing.func_78785_a(scale);
            this.leftWing.func_78785_a(scale);
        }
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entityIn) {
        this.head.field_78795_f = headPitch * 0.017453292f;
        this.head.field_78796_g = netHeadYaw * 0.017453292f;
        this.bill.field_78795_f = this.head.field_78795_f;
        this.bill.field_78796_g = this.head.field_78796_g;
        this.chin.field_78795_f = this.head.field_78795_f;
        this.chin.field_78796_g = this.head.field_78796_g;
        this.body.field_78795_f = 1.5707964f;
        this.rightLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662f) * 1.4f * limbSwingAmount;
        this.leftLeg.field_78795_f = MathHelper.func_76134_b(limbSwing * 0.6662f + 3.1415927f) * 1.4f * limbSwingAmount;
        this.rightWing.field_78808_h = ageInTicks;
        this.leftWing.field_78808_h = -ageInTicks;
    }
}
