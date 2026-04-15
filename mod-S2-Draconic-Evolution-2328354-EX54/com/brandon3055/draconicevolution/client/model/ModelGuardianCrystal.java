// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelGuardianCrystal extends ModelBase
{
    public ModelRenderer base;
    public ModelRenderer glass;
    public ModelRenderer cube;
    public ModelRenderer ringBase1;
    public ModelRenderer RingSegment1;
    public ModelRenderer RingSegment2;
    public ModelRenderer RingSegment3;
    public ModelRenderer RingSegment4;
    public ModelRenderer ringBase2;
    public ModelRenderer RingSegment1_1;
    public ModelRenderer RingSegment2_1;
    public ModelRenderer RingSegment3_1;
    public ModelRenderer RingSegment4_1;
    
    public ModelGuardianCrystal(final boolean hasBase) {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.RingSegment3_1 = new ModelRenderer((ModelBase)this, 12, 38)).func_78793_a(0.0f, 0.0f, -10.0f);
        this.RingSegment3_1.func_78790_a(-1.0f, -1.0f, -2.0f, 2, 2, 4, 0.0f);
        this.setRotateAngle(this.RingSegment3_1, 0.0f, 1.5707964f, 0.0f);
        (this.RingSegment3 = new ModelRenderer((ModelBase)this, 12, 32)).func_78793_a(0.0f, 0.0f, -10.0f);
        this.RingSegment3.func_78790_a(-1.0f, -1.0f, -2.0f, 2, 2, 4, 0.0f);
        this.setRotateAngle(this.RingSegment3, 0.0f, 1.5707964f, 0.0f);
        (this.cube = new ModelRenderer((ModelBase)this, 32, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.cube.func_78790_a(-4.0f, -4.0f, -4.0f, 8, 8, 8, 0.0f);
        (this.RingSegment2_1 = new ModelRenderer((ModelBase)this, 24, 38)).func_78793_a(-10.0f, 0.0f, 0.0f);
        this.RingSegment2_1.func_78790_a(-1.0f, -1.0f, -2.0f, 2, 2, 4, 0.0f);
        (this.ringBase2 = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.ringBase2.func_78790_a(-0.5f, -0.5f, -0.5f, 1, 1, 1, 0.0f);
        this.setRotateAngle(this.ringBase2, 0.0f, 0.7853982f, 0.0f);
        (this.base = new ModelRenderer((ModelBase)this, 0, 16)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.base.func_78790_a(-6.0f, 0.0f, -6.0f, 12, 4, 12, 0.0f);
        (this.ringBase1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.ringBase1.func_78790_a(-0.5f, -0.5f, -0.5f, 1, 1, 1, 0.0f);
        (this.RingSegment1 = new ModelRenderer((ModelBase)this, 0, 32)).func_78793_a(10.0f, 0.0f, 0.0f);
        this.RingSegment1.func_78790_a(-1.0f, -1.0f, -2.0f, 2, 2, 4, 0.0f);
        (this.glass = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.glass.func_78790_a(-4.0f, -4.0f, -4.0f, 8, 8, 8, 0.0f);
        (this.RingSegment4_1 = new ModelRenderer((ModelBase)this, 36, 38)).func_78793_a(0.0f, 0.0f, 10.0f);
        this.RingSegment4_1.func_78790_a(-1.0f, -1.0f, -2.0f, 2, 2, 4, 0.0f);
        this.setRotateAngle(this.RingSegment4_1, 0.0f, 1.5707964f, 0.0f);
        (this.RingSegment4 = new ModelRenderer((ModelBase)this, 36, 32)).func_78793_a(0.0f, 0.0f, 10.0f);
        this.RingSegment4.func_78790_a(-1.0f, -1.0f, -2.0f, 2, 2, 4, 0.0f);
        this.setRotateAngle(this.RingSegment4, 0.0f, 1.5707964f, 0.0f);
        (this.RingSegment2 = new ModelRenderer((ModelBase)this, 24, 32)).func_78793_a(-10.0f, 0.0f, 0.0f);
        this.RingSegment2.func_78790_a(-1.0f, -1.0f, -2.0f, 2, 2, 4, 0.0f);
        (this.RingSegment1_1 = new ModelRenderer((ModelBase)this, 0, 38)).func_78793_a(10.0f, 0.0f, 0.0f);
        this.RingSegment1_1.func_78790_a(-1.0f, -1.0f, -2.0f, 2, 2, 4, 0.0f);
        this.ringBase2.func_78792_a(this.RingSegment3_1);
        this.ringBase1.func_78792_a(this.RingSegment3);
        this.ringBase2.func_78792_a(this.RingSegment2_1);
        this.ringBase1.func_78792_a(this.ringBase2);
        this.ringBase1.func_78792_a(this.RingSegment1);
        this.ringBase2.func_78792_a(this.RingSegment4_1);
        this.ringBase1.func_78792_a(this.RingSegment4);
        this.ringBase1.func_78792_a(this.RingSegment2);
        this.ringBase2.func_78792_a(this.RingSegment1_1);
    }
    
    public void func_78088_a(final Entity entity, final float f1, final float f2, final float f3, final float deathAnimation, final float health, final float scale) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
        GlStateManager.func_179109_b(0.0f, -0.5f, 0.0f);
        if (this.base != null) {
            this.base.func_78785_a(scale);
        }
        GlStateManager.func_179094_E();
        final float s = 1.1f + (float)Math.sin(f2 / 20.0f) * 0.1f;
        GlStateManager.func_179109_b(0.0f, 0.1f + deathAnimation * 0.9f, 0.0f);
        GlStateManager.func_179114_b(f2 * 2.0f, 0.0f, 1.0f, 0.1f);
        GlStateManager.func_179152_a(s, s, s);
        this.ringBase1.func_78785_a(scale);
        GlStateManager.func_179121_F();
        GlStateManager.func_179114_b(f2, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, 0.7f + deathAnimation * (0.1f + f3), 0.0f);
        GlStateManager.func_179114_b(60.0f, 0.7071f, 0.0f, 0.7071f);
        this.glass.func_78785_a(scale);
        final float f4 = 0.875f;
        GlStateManager.func_179152_a(f4, f4, f4);
        GlStateManager.func_179114_b(60.0f, 0.7071f, 0.0f, 0.7071f);
        GlStateManager.func_179114_b(f2, 0.0f, 1.0f, 0.0f);
        this.glass.func_78785_a(scale);
        GlStateManager.func_179152_a(f4, f4, f4);
        GlStateManager.func_179114_b(60.0f, 0.7071f, 0.0f, 0.7071f);
        GlStateManager.func_179114_b(f2, 0.0f, 1.0f, 0.0f);
        this.cube.func_78785_a(scale);
        GlStateManager.func_179121_F();
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
