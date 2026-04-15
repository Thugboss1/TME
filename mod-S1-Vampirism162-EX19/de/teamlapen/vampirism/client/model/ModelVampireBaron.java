// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModelVampireBaron extends ModelBipedCloaked
{
    private ModelRenderer rightwing1;
    private ModelRenderer rightwing2;
    private ModelRenderer leftwing1;
    private ModelRenderer leftwing2;
    
    public ModelVampireBaron() {
        super(0.0f, 0.0f, 64, 64, 38, 34);
        final int wingx = 0;
        final int wingy = 49;
        (this.rightwing1 = new ModelRenderer((ModelBase)this, wingx, wingy)).func_78789_a(-8.0f, -1.5f, -1.5f, 8, 3, 3);
        this.rightwing1.func_78793_a(-6.0f, 2.0f, 1.0f);
        this.rightwing1.func_78787_b(64, 64);
        this.rightwing1.field_78809_i = true;
        this.setRotation(this.rightwing1, 0.0f, 0.0f, 0.7853982f);
        (this.rightwing2 = new ModelRenderer((ModelBase)this, wingx, wingy)).func_78789_a(-11.5f, -6.5f, -1.5f, 7, 3, 3);
        this.rightwing2.func_78793_a(-6.0f, 2.0f, 1.0f);
        this.rightwing2.func_78787_b(64, 64);
        this.rightwing2.field_78809_i = true;
        this.setRotation(this.rightwing2, 0.0f, 0.0f, 0.0f);
        (this.leftwing1 = new ModelRenderer((ModelBase)this, wingx, wingy)).func_78789_a(0.0f, -1.5f, -1.5f, 8, 3, 3);
        this.leftwing1.func_78793_a(6.0f, 2.0f, 1.0f);
        this.leftwing1.func_78787_b(64, 64);
        this.leftwing1.field_78809_i = true;
        this.setRotation(this.leftwing1, 0.0f, 0.0f, -0.7853982f);
        (this.leftwing2 = new ModelRenderer((ModelBase)this, wingx, wingy)).func_78789_a(4.5f, -6.5f, -1.5f, 7, 3, 3);
        this.leftwing2.func_78793_a(6.0f, 2.0f, 1.0f);
        this.leftwing2.func_78787_b(64, 64);
        this.leftwing2.field_78809_i = true;
        this.setRotation(this.leftwing2, 0.0f, 0.0f, 0.0f);
    }
    
    @Override
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.rightwing1.func_78785_a(f5);
        this.rightwing2.func_78785_a(f5);
        this.leftwing1.func_78785_a(f5);
        this.leftwing2.func_78785_a(f5);
    }
    
    @Override
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
