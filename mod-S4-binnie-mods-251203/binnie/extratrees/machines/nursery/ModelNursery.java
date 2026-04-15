// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.nursery;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelNursery extends ModelBase
{
    private final ModelRenderer Shape1;
    private final ModelRenderer Shape2;
    private final ModelRenderer Shape3;
    private final ModelRenderer Shape4;
    private final ModelRenderer Shape5;
    private final ModelRenderer Shape6;
    private final ModelRenderer Shape7;
    private final ModelRenderer Shape8;
    private final ModelRenderer Shape9;
    private final ModelRenderer Shape10;
    private final ModelRenderer Shape11;
    private final ModelRenderer Shape12;
    private final ModelRenderer Shape13;
    
    public ModelNursery() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.Shape1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-5.0f, -5.0f, -5.0f, 10, 10, 10);
        this.Shape1.func_78793_a(0.0f, 16.0f, 0.0f);
        this.Shape1.func_78787_b(64, 64);
        this.Shape1.field_78809_i = true;
        this.setRotation(this.Shape1, 0.0f, 0.0f, 0.0f);
        (this.Shape2 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape2.func_78793_a(-5.0f, 16.0f, -5.0f);
        this.Shape2.func_78787_b(64, 64);
        this.Shape2.field_78809_i = true;
        this.setRotation(this.Shape2, 0.0f, 0.0f, 0.0f);
        (this.Shape3 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape3.func_78793_a(-5.0f, 16.0f, 5.0f);
        this.Shape3.func_78787_b(64, 64);
        this.Shape3.field_78809_i = true;
        this.setRotation(this.Shape3, 0.0f, 0.0f, 0.0f);
        (this.Shape4 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape4.func_78793_a(5.0f, 16.0f, -5.0f);
        this.Shape4.func_78787_b(64, 64);
        this.Shape4.field_78809_i = true;
        this.setRotation(this.Shape4, 0.0f, 0.0f, 0.0f);
        (this.Shape5 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape5.func_78793_a(5.0f, 16.0f, 5.0f);
        this.Shape5.func_78787_b(64, 64);
        this.Shape5.field_78809_i = true;
        this.setRotation(this.Shape5, 0.0f, 0.0f, 0.0f);
        (this.Shape6 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape6.func_78793_a(5.0f, 21.0f, 0.0f);
        this.Shape6.func_78787_b(64, 64);
        this.Shape6.field_78809_i = true;
        this.setRotation(this.Shape6, 1.570796f, 0.0f, 0.0f);
        (this.Shape7 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape7.func_78793_a(5.0f, 11.0f, 0.0f);
        this.Shape7.func_78787_b(64, 64);
        this.Shape7.field_78809_i = true;
        this.setRotation(this.Shape7, 1.570796f, 0.0f, 0.0f);
        (this.Shape8 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape8.func_78793_a(-5.0f, 21.0f, 0.0f);
        this.Shape8.func_78787_b(64, 64);
        this.Shape8.field_78809_i = true;
        this.setRotation(this.Shape8, 1.570796f, 0.0f, 0.0f);
        (this.Shape9 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape9.func_78793_a(-5.0f, 11.0f, 0.0f);
        this.Shape9.func_78787_b(64, 64);
        this.Shape9.field_78809_i = true;
        this.setRotation(this.Shape9, 1.570796f, 0.0f, 0.0f);
        (this.Shape10 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape10.func_78793_a(0.0f, 11.0f, 5.0f);
        this.Shape10.func_78787_b(64, 64);
        this.Shape10.field_78809_i = true;
        this.setRotation(this.Shape10, 0.0f, 0.0f, 1.570796f);
        (this.Shape11 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape11.func_78793_a(0.0f, 21.0f, -5.0f);
        this.Shape11.func_78787_b(64, 64);
        this.Shape11.field_78809_i = true;
        this.setRotation(this.Shape11, 0.0f, 0.0f, 1.570796f);
        (this.Shape12 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape12.func_78793_a(0.0f, 21.0f, 5.0f);
        this.Shape12.func_78787_b(64, 64);
        this.Shape12.field_78809_i = true;
        this.setRotation(this.Shape12, 0.0f, 0.0f, 1.570796f);
        (this.Shape13 = new ModelRenderer((ModelBase)this, 0, 20)).func_78789_a(-1.0f, -8.0f, -1.0f, 2, 16, 2);
        this.Shape13.func_78793_a(0.0f, 11.0f, -5.0f);
        this.Shape13.func_78787_b(64, 64);
        this.Shape13.field_78809_i = true;
        this.setRotation(this.Shape13, 0.0f, 0.0f, 1.570796f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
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
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
