// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.blocks;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelMailboxUS extends ModelBase
{
    ModelRenderer Shape1;
    ModelRenderer Shape2;
    ModelRenderer Shape3;
    ModelRenderer Shape4;
    ModelRenderer Shape5;
    ModelRenderer Shape6;
    ModelRenderer Shape7;
    ModelRenderer Shape8;
    ModelRenderer Shape9;
    ModelRenderer Shape10;
    ModelRenderer Shape11;
    ModelRenderer Shape12;
    ModelRenderer Shape13;
    
    public ModelMailboxUS() {
        this.field_78090_t = 64;
        this.field_78089_u = 128;
        (this.Shape1 = new ModelRenderer((ModelBase)this, 0, 48)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 14, 16);
        this.Shape1.func_78793_a(-8.0f, 8.0f, -8.0f);
        (this.Shape2 = new ModelRenderer((ModelBase)this, 0, 79)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 2, 1);
        this.Shape2.func_78793_a(-8.0f, 22.0f, -8.0f);
        (this.Shape3 = new ModelRenderer((ModelBase)this, 5, 79)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 2, 1);
        this.Shape3.func_78793_a(-8.0f, 22.0f, 7.0f);
        (this.Shape4 = new ModelRenderer((ModelBase)this, 10, 79)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 2, 1);
        this.Shape4.func_78793_a(7.0f, 22.0f, -8.0f);
        (this.Shape5 = new ModelRenderer((ModelBase)this, 15, 79)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 2, 1);
        this.Shape5.func_78793_a(7.0f, 22.0f, 7.0f);
        (this.Shape6 = new ModelRenderer((ModelBase)this, 0, 14)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 3, 7);
        this.Shape6.func_78793_a(-8.0f, 5.0f, 0.0f);
        (this.Shape7 = new ModelRenderer((ModelBase)this, 0, 6)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 2, 6);
        this.Shape7.func_78793_a(-8.0f, 3.0f, 0.0f);
        (this.Shape8 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 1, 5);
        this.Shape8.func_78793_a(-8.0f, 2.0f, 0.0f);
        (this.Shape9 = new ModelRenderer((ModelBase)this, 0, 37)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 7);
        this.Shape9.func_78793_a(-8.0f, 5.0f, -7.0f);
        (this.Shape10 = new ModelRenderer((ModelBase)this, 16, 37)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 7);
        this.Shape10.func_78793_a(7.0f, 5.0f, -7.0f);
        (this.Shape11 = new ModelRenderer((ModelBase)this, 0, 29)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 2, 6);
        this.Shape11.func_78793_a(-8.0f, 3.0f, -6.0f);
        (this.Shape12 = new ModelRenderer((ModelBase)this, 14, 29)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 2, 6);
        this.Shape12.func_78793_a(7.0f, 3.0f, -6.0f);
        (this.Shape13 = new ModelRenderer((ModelBase)this, 0, 25)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 1, 3);
        this.Shape13.func_78793_a(-8.0f, 2.0f, -3.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.Shape1.func_78785_a(f5);
        this.Shape2.func_78785_a(f5);
        this.Shape3.func_78785_a(f5);
        this.Shape4.func_78785_a(f5);
        this.Shape5.func_78785_a(f5);
        this.Shape6.func_78785_a(f5);
        this.Shape7.func_78785_a(f5);
        this.Shape8.func_78785_a(f5);
        this.Shape9.func_78785_a(f5);
        this.Shape10.func_78785_a(f5);
        this.Shape11.func_78785_a(f5);
        this.Shape12.func_78785_a(f5);
        this.Shape13.func_78785_a(f5);
    }
}
