// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.model;

import me.paulf.wings.util.Mth;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import me.paulf.wings.client.flight.Animator;

public abstract class ModelWings<A extends Animator> extends ModelBase
{
    @Deprecated
    public final void func_78088_a(final Entity entity, final float limbSwing, final float limbSwingAmount, final float age, final float yawHead, final float pitch, final float scale) {
    }
    
    @Deprecated
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float age, final float yawHead, final float pitch, final float scale, final Entity entity) {
    }
    
    @Deprecated
    public final void func_78086_a(final EntityLivingBase entity, final float limbSwing, final float limbSwingAmount, final float delta) {
    }
    
    public abstract void render(final A p0, final float p1, final float p2);
    
    static void setAngles(final ModelRenderer left, final ModelRenderer right, final Vec3d angles) {
        final float radians = Mth.toRadians((float)angles.field_72450_a);
        left.field_78795_f = radians;
        right.field_78795_f = radians;
        final float radians2 = Mth.toRadians((float)angles.field_72448_b);
        left.field_78796_g = radians2;
        right.field_78796_g = -radians2;
        final float radians3 = Mth.toRadians((float)angles.field_72449_c);
        left.field_78808_h = radians3;
        right.field_78808_h = -radians3;
    }
}
