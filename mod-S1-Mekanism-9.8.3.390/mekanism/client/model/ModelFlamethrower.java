// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelFlamethrower extends ModelBase
{
    ModelRenderer RingButtom;
    ModelRenderer RingTop;
    ModelRenderer Ring;
    ModelRenderer Axle;
    ModelRenderer AxleBLeft;
    ModelRenderer AxleBRight;
    ModelRenderer AxleTRight;
    ModelRenderer AxleTLeft;
    ModelRenderer Grasp;
    ModelRenderer GraspRod;
    ModelRenderer SupportCentre;
    ModelRenderer SupportFront;
    ModelRenderer SupportRear;
    ModelRenderer LargeBarrel;
    ModelRenderer LargeBarrelDecor;
    ModelRenderer LargeBarrelDecor2;
    ModelRenderer Barrel;
    ModelRenderer BarrelRing;
    ModelRenderer BarrelRing2;
    ModelRenderer Flame;
    ModelRenderer FlameStrut;
    ModelRenderer HydrogenDecor;
    ModelRenderer Hydrogen;
    
    public ModelFlamethrower() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.RingButtom = new ModelRenderer((ModelBase)this, 19, 14)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 1, 3);
        this.RingButtom.func_78793_a(-2.0f, 19.5f, 1.5f);
        this.RingButtom.func_78787_b(64, 64);
        this.RingButtom.field_78809_i = true;
        this.setRotation(this.RingButtom, 0.0f, 0.0f, 0.0f);
        (this.RingTop = new ModelRenderer((ModelBase)this, 19, 14)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 1, 3);
        this.RingTop.func_78793_a(-2.0f, 13.5f, 1.466667f);
        this.RingTop.func_78787_b(64, 64);
        this.RingTop.field_78809_i = true;
        this.setRotation(this.RingTop, 0.0f, 0.0f, 0.0f);
        (this.Ring = new ModelRenderer((ModelBase)this, 0, 14)).func_78789_a(0.0f, 0.0f, 0.0f, 5, 6, 4);
        this.Ring.func_78793_a(-3.0f, 14.0f, 1.0f);
        this.Ring.func_78787_b(64, 64);
        this.Ring.field_78809_i = true;
        this.setRotation(this.Ring, 0.0f, 0.0f, 0.0f);
        (this.Axle = new ModelRenderer((ModelBase)this, 32, 12)).func_78789_a(0.0f, 0.0f, 0.0f, 4, 4, 7);
        this.Axle.func_78793_a(-2.5f, 15.0f, -6.5f);
        this.Axle.func_78787_b(64, 64);
        this.Axle.field_78809_i = true;
        this.setRotation(this.Axle, 0.0f, 0.0f, 0.0f);
        (this.AxleBLeft = new ModelRenderer((ModelBase)this, 0, 25)).func_78789_a(-0.5f, -0.5f, 0.0f, 1, 1, 8);
        this.AxleBLeft.func_78793_a(-2.0f, 19.0f, -7.0f);
        this.AxleBLeft.func_78787_b(64, 64);
        this.AxleBLeft.field_78809_i = true;
        this.setRotation(this.AxleBLeft, 0.0f, 0.0f, 0.2094395f);
        (this.AxleBRight = new ModelRenderer((ModelBase)this, 0, 25)).func_78789_a(-0.5f, -0.5f, 0.0f, 1, 1, 8);
        this.AxleBRight.func_78793_a(1.0f, 19.0f, -7.0f);
        this.AxleBRight.func_78787_b(64, 64);
        this.AxleBRight.field_78809_i = true;
        this.setRotation(this.AxleBRight, 0.0174533f, 0.0f, -0.2094395f);
        (this.AxleTRight = new ModelRenderer((ModelBase)this, 0, 25)).func_78789_a(-0.5f, -0.5f, 0.0f, 1, 1, 8);
        this.AxleTRight.func_78793_a(1.0f, 15.0f, -7.0f);
        this.AxleTRight.func_78787_b(64, 64);
        this.AxleTRight.field_78809_i = true;
        this.setRotation(this.AxleTRight, 0.0f, 0.0f, 0.2094395f);
        (this.AxleTLeft = new ModelRenderer((ModelBase)this, 0, 25)).func_78789_a(-0.5f, -0.5f, 0.0f, 1, 1, 8);
        this.AxleTLeft.func_78793_a(-2.0f, 15.0f, -7.0f);
        this.AxleTLeft.func_78787_b(64, 64);
        this.AxleTLeft.field_78809_i = true;
        this.setRotation(this.AxleTLeft, 0.0f, 0.0f, -0.2094395f);
        (this.Grasp = new ModelRenderer((ModelBase)this, 24, 19)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 1, 1);
        this.Grasp.func_78793_a(-1.5f, 13.0f, -1.1f);
        this.Grasp.func_78787_b(64, 64);
        this.Grasp.field_78809_i = true;
        this.setRotation(this.Grasp, 0.7807508f, 0.0f, 0.0f);
        this.Grasp.field_78809_i = false;
        (this.GraspRod = new ModelRenderer((ModelBase)this, 19, 19)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.GraspRod.func_78793_a(-1.0f, 13.0f, -1.0f);
        this.GraspRod.func_78787_b(64, 64);
        this.GraspRod.field_78809_i = true;
        this.setRotation(this.GraspRod, 0.2230717f, 0.0f, 0.0f);
        (this.SupportCentre = new ModelRenderer((ModelBase)this, 0, 40)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 1, 6);
        this.SupportCentre.func_78793_a(-1.5f, 12.4f, 6.6f);
        this.SupportCentre.func_78787_b(64, 64);
        this.SupportCentre.field_78809_i = true;
        this.setRotation(this.SupportCentre, -0.1115358f, 0.0f, 0.0f);
        (this.SupportFront = new ModelRenderer((ModelBase)this, 19, 24)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 4);
        this.SupportFront.func_78793_a(-1.0f, 13.1f, 12.5f);
        this.SupportFront.func_78787_b(64, 64);
        this.SupportFront.field_78809_i = true;
        this.setRotation(this.SupportFront, -1.226894f, 0.0f, 0.0f);
        (this.SupportRear = new ModelRenderer((ModelBase)this, 0, 35)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 1, 3);
        this.SupportRear.func_78793_a(-2.0f, 14.0f, 4.0f);
        this.SupportRear.func_78787_b(64, 64);
        this.SupportRear.field_78809_i = true;
        this.setRotation(this.SupportRear, 0.5424979f, 0.0f, 0.0f);
        (this.LargeBarrel = new ModelRenderer((ModelBase)this, 19, 48)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 3, 7);
        this.LargeBarrel.func_78793_a(-1.5f, 16.0f, 4.0f);
        this.LargeBarrel.func_78787_b(64, 64);
        this.LargeBarrel.field_78809_i = true;
        this.setRotation(this.LargeBarrel, 0.0f, 0.0f, 0.0f);
        (this.LargeBarrelDecor = new ModelRenderer((ModelBase)this, 0, 48)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 3, 6);
        this.LargeBarrelDecor.func_78793_a(-2.0f, 15.0f, 4.0f);
        this.LargeBarrelDecor.func_78787_b(64, 64);
        this.LargeBarrelDecor.field_78809_i = true;
        this.setRotation(this.LargeBarrelDecor, -0.1115358f, 0.0f, 0.0f);
        (this.LargeBarrelDecor2 = new ModelRenderer((ModelBase)this, 17, 41)).func_78789_a(0.0f, 0.0f, 0.0f, 4, 2, 4);
        this.LargeBarrelDecor2.func_78793_a(-2.5f, 16.0f, 4.0f);
        this.LargeBarrelDecor2.func_78787_b(64, 64);
        this.LargeBarrelDecor2.field_78809_i = true;
        this.setRotation(this.LargeBarrelDecor2, 0.0f, 0.0f, 0.0f);
        (this.Barrel = new ModelRenderer((ModelBase)this, 19, 30)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 2, 8);
        this.Barrel.func_78793_a(-1.5f, 16.5f, 11.0f);
        this.Barrel.func_78787_b(64, 64);
        this.Barrel.field_78809_i = true;
        this.setRotation(this.Barrel, 0.0f, 0.0f, 0.0f);
        (this.BarrelRing = new ModelRenderer((ModelBase)this, 30, 25)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 3, 1);
        this.BarrelRing.func_78793_a(-2.0f, 16.0f, 13.0f);
        this.BarrelRing.func_78787_b(64, 64);
        this.BarrelRing.field_78809_i = true;
        this.setRotation(this.BarrelRing, 0.0f, 0.0f, 0.0f);
        (this.BarrelRing2 = new ModelRenderer((ModelBase)this, 30, 25)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 3, 1);
        this.BarrelRing2.func_78793_a(-2.0f, 16.0f, 17.0f);
        this.BarrelRing2.func_78787_b(64, 64);
        this.BarrelRing2.field_78809_i = true;
        this.setRotation(this.BarrelRing2, 0.0f, 0.0f, 0.0f);
        (this.Flame = new ModelRenderer((ModelBase)this, 38, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 2);
        this.Flame.func_78793_a(-1.0f, 19.5f, 19.0f);
        this.Flame.func_78787_b(64, 64);
        this.Flame.field_78809_i = true;
        this.setRotation(this.Flame, 0.7063936f, 0.0f, 0.0f);
        (this.FlameStrut = new ModelRenderer((ModelBase)this, 27, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 1, 3);
        this.FlameStrut.func_78793_a(-1.466667f, 18.5f, 17.0f);
        this.FlameStrut.func_78787_b(64, 64);
        this.FlameStrut.field_78809_i = true;
        this.setRotation(this.FlameStrut, -0.2602503f, 0.0f, 0.0f);
        (this.HydrogenDecor = new ModelRenderer((ModelBase)this, 27, 5)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 1, 5);
        this.HydrogenDecor.func_78793_a(1.5f, 15.66667f, -4.933333f);
        this.HydrogenDecor.func_78787_b(64, 64);
        this.HydrogenDecor.field_78809_i = true;
        this.setRotation(this.HydrogenDecor, 0.0f, 0.0f, 0.4438713f);
        (this.Hydrogen = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 3, 10);
        this.Hydrogen.func_78793_a(1.5f, 16.0f, -5.5f);
        this.Hydrogen.func_78787_b(64, 64);
        this.Hydrogen.field_78809_i = true;
        this.setRotation(this.Hydrogen, 0.0f, 0.0f, 0.4438713f);
    }
    
    public void render(final float size) {
        this.RingButtom.func_78785_a(size);
        this.RingTop.func_78785_a(size);
        this.Ring.func_78785_a(size);
        this.Axle.func_78785_a(size);
        this.AxleBLeft.func_78785_a(size);
        this.AxleBRight.func_78785_a(size);
        this.AxleTRight.func_78785_a(size);
        this.AxleTLeft.func_78785_a(size);
        this.Grasp.func_78785_a(size);
        this.GraspRod.func_78785_a(size);
        this.SupportCentre.func_78785_a(size);
        this.SupportFront.func_78785_a(size);
        this.SupportRear.func_78785_a(size);
        this.LargeBarrel.func_78785_a(size);
        this.LargeBarrelDecor.func_78785_a(size);
        this.LargeBarrelDecor2.func_78785_a(size);
        this.Barrel.func_78785_a(size);
        this.BarrelRing.func_78785_a(size);
        this.BarrelRing2.func_78785_a(size);
        this.Flame.func_78785_a(size);
        this.FlameStrut.func_78785_a(size);
        this.HydrogenDecor.func_78785_a(size);
        this.Hydrogen.func_78785_a(size);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
