// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelChester extends ModelBase
{
    public ModelRenderer chestLid;
    public ModelRenderer chestBelow;
    public ModelRenderer chestKnob;
    
    public ModelChester() {
        (this.chestLid = new ModelRenderer((ModelBase)this, 0, 0).func_78787_b(64, 64)).func_78790_a(0.0f, -5.0f, -14.0f, 14, 5, 14, 0.0f);
        this.chestLid.func_78793_a(1.0f, 7.0f, 15.0f);
        (this.chestKnob = new ModelRenderer((ModelBase)this, 0, 0).func_78787_b(64, 64)).func_78790_a(-1.0f, -2.0f, -15.0f, 2, 4, 1, 0.0f);
        this.chestKnob.func_78793_a(8.0f, 7.0f, 15.0f);
        (this.chestBelow = new ModelRenderer((ModelBase)this, 0, 19).func_78787_b(64, 64)).func_78790_a(0.0f, 0.0f, 0.0f, 14, 10, 14, 0.0f);
        this.chestBelow.func_78793_a(1.0f, 6.0f, 1.0f);
    }
    
    public void a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
    }
    
    public void render() {
        this.chestKnob.field_78795_f = this.chestLid.field_78795_f;
        this.chestLid.func_78785_a(0.0625f);
        this.chestKnob.func_78785_a(0.0625f);
        this.chestBelow.func_78785_a(0.0625f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.chestKnob.field_78795_f = this.chestLid.field_78795_f;
        this.chestLid.func_78785_a(0.0625f);
        this.chestKnob.func_78785_a(0.0625f);
        this.chestBelow.func_78785_a(0.0625f);
    }
}
