// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.entities;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelWasp extends ModelBase
{
    ModelRenderer Head;
    ModelRenderer Right_Antenna;
    ModelRenderer Left_Antenna;
    ModelRenderer Nose;
    ModelRenderer Left_Wing;
    ModelRenderer Right_Wing;
    ModelRenderer Thorax;
    ModelRenderer Left_Leg_Back;
    ModelRenderer Left_Leg_Middle;
    ModelRenderer Left_Leg_Front;
    ModelRenderer Right_Leg_Back;
    ModelRenderer Right_Leg_Middle;
    ModelRenderer Right_Leg_Front;
    ModelRenderer Abdomen;
    ModelRenderer Stinger;
    
    public ModelWasp() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.Head = new ModelRenderer((ModelBase)this, 46, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 5, 5, 4);
        this.Head.func_78793_a(0.0f, -2.0f, 8.0f);
        this.Head.func_78787_b(64, 32);
        (this.Right_Antenna = new ModelRenderer((ModelBase)this, 54, 27)).func_78789_a(0.0f, 2.0f, -8.0f, 1, 1, 4);
        this.Right_Antenna.func_78793_a(3.0f, -3.0f, 10.0f);
        this.Right_Antenna.func_78787_b(64, 32);
        this.Right_Antenna.field_78809_i = true;
        this.Head.func_78792_a(this.Right_Antenna);
        (this.Left_Antenna = new ModelRenderer((ModelBase)this, 54, 27)).func_78789_a(0.0f, 2.0f, -8.0f, 1, 1, 4);
        this.Left_Antenna.func_78793_a(1.0f, -3.0f, 10.0f);
        this.Left_Antenna.func_78787_b(64, 32);
        this.Left_Antenna.field_78809_i = true;
        this.Head.func_78792_a(this.Left_Antenna);
        (this.Nose = new ModelRenderer((ModelBase)this, 54, 9)).func_78789_a(0.0f, 2.0f, -8.0f, 3, 4, 2);
        this.Nose.func_78793_a(1.0f, 0.0f, 11.0f);
        this.Nose.func_78787_b(64, 32);
        this.Nose.field_78809_i = true;
        this.Head.func_78792_a(this.Nose);
        (this.Left_Wing = new ModelRenderer((ModelBase)this, 24, 26)).func_78789_a(-7.0f, 0.0f, 0.0f, 8, 1, 5);
        this.Left_Wing.func_78793_a(0.0f, -1.0f, 2.0f);
        this.Left_Wing.func_78787_b(64, 32);
        (this.Right_Wing = new ModelRenderer((ModelBase)this, 24, 20)).func_78789_a(0.0f, 0.0f, 0.0f, 8, 1, 5);
        this.Right_Wing.func_78793_a(4.0f, -1.0f, 2.0f);
        this.Right_Wing.func_78787_b(64, 32);
        (this.Thorax = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 5, 5, 8);
        this.Thorax.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Thorax.func_78787_b(64, 32);
        (this.Left_Leg_Back = new ModelRenderer((ModelBase)this, 13, 23)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 4, 1);
        this.Left_Leg_Back.func_78793_a(-1.0f, 4.0f, 1.0f);
        this.Left_Leg_Back.func_78787_b(64, 32);
        this.Thorax.func_78792_a(this.Left_Leg_Back);
        (this.Left_Leg_Middle = new ModelRenderer((ModelBase)this, 13, 23)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.Left_Leg_Middle.func_78793_a(-1.0f, 4.0f, 4.0f);
        this.Left_Leg_Middle.func_78787_b(64, 32);
        this.Thorax.func_78792_a(this.Left_Leg_Middle);
        (this.Left_Leg_Front = new ModelRenderer((ModelBase)this, 13, 23)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 4, 1);
        this.Left_Leg_Front.func_78793_a(-1.0f, 4.0f, 6.0f);
        this.Left_Leg_Front.func_78787_b(64, 32);
        this.Thorax.func_78792_a(this.Left_Leg_Front);
        (this.Right_Leg_Back = new ModelRenderer((ModelBase)this, 13, 23)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 4, 1);
        this.Right_Leg_Back.func_78793_a(5.0f, 4.0f, 1.0f);
        this.Right_Leg_Back.func_78787_b(64, 32);
        this.Thorax.func_78792_a(this.Right_Leg_Back);
        (this.Right_Leg_Middle = new ModelRenderer((ModelBase)this, 13, 23)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.Right_Leg_Middle.func_78793_a(5.0f, 4.0f, 4.0f);
        this.Right_Leg_Middle.func_78787_b(64, 32);
        this.Thorax.func_78792_a(this.Right_Leg_Middle);
        (this.Right_Leg_Front = new ModelRenderer((ModelBase)this, 13, 23)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 4, 1);
        this.Right_Leg_Front.func_78793_a(5.0f, 4.0f, 6.0f);
        this.Right_Leg_Front.func_78787_b(64, 32);
        this.Thorax.func_78792_a(this.Right_Leg_Front);
        (this.Abdomen = new ModelRenderer((ModelBase)this, 0, 13)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 3, 2);
        this.Abdomen.func_78793_a(1.0f, 2.0f, -2.0f);
        this.Abdomen.func_78787_b(64, 32);
        (this.Stinger = new ModelRenderer((ModelBase)this, 0, 18)).func_78789_a(-1.0f, -3.0f, 2.0f, 1, 1, 3);
        this.Stinger.func_78793_a(2.0f, 4.0f, -5.0f);
        this.Stinger.func_78787_b(64, 32);
        this.Abdomen.func_78792_a(this.Stinger);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.Head.func_78785_a(f5);
        this.Left_Wing.func_78785_a(f5);
        this.Right_Wing.func_78785_a(f5);
        this.Thorax.func_78785_a(f5);
        this.Abdomen.func_78785_a(f5);
    }
    
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        final float headspeed = 0.1f * (entity.field_70173_aa % 10);
        this.Head.field_78795_f = MathHelper.func_76126_a(f2 * headspeed) * 2.5f * 3.1415927f / 180.0f;
        this.Head.field_78808_h = MathHelper.func_76134_b(f2 * headspeed) * 1.5f * 3.1415927f / 180.0f;
        final float thoraxspeed = 0.075f * (entity.field_70173_aa % 10);
        this.Thorax.field_78795_f = MathHelper.func_76126_a(f2 * thoraxspeed) * 2.5f * 3.1415927f / 180.0f;
        this.Thorax.field_78808_h = MathHelper.func_76134_b(f2 * thoraxspeed) * 1.5f * 3.1415927f / 180.0f;
        this.Right_Wing.field_78796_g = MathHelper.func_76134_b(f2 * 1.7f) * 3.1415927f * 0.25f;
        this.Left_Wing.field_78796_g = -this.Right_Wing.field_78796_g;
        this.Right_Wing.field_78808_h = this.Right_Wing.field_78796_g;
        this.Left_Wing.field_78808_h = -this.Right_Wing.field_78796_g;
        final float abdomenspeed = 0.6f * (entity.field_70173_aa % 10);
        this.Abdomen.field_78795_f = MathHelper.func_76126_a(f2 * abdomenspeed) * 2.5f * 3.1415927f / 180.0f;
        this.Abdomen.field_78808_h = MathHelper.func_76134_b(f2 * abdomenspeed) * 1.5f * 3.1415927f / 180.0f;
    }
}
