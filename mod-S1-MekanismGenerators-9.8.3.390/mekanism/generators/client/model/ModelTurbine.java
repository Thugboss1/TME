// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelTurbine extends ModelBase
{
    private static float BLADE_ROTATE;
    public ModelRenderer rod;
    public ModelRenderer extension_north;
    public ModelRenderer blade_north;
    public ModelRenderer extension_south;
    public ModelRenderer extension_west;
    public ModelRenderer extension_east;
    public ModelRenderer blade_south;
    public ModelRenderer blade_east;
    public ModelRenderer blade_west;
    
    public ModelTurbine() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.extension_south = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 20.0f, 0.0f);
        this.extension_south.func_78790_a(-1.0f, 0.0f, 1.0f, 2, 1, 3, 0.0f);
        this.setRotateAngle(this.extension_south, 0.0f, 0.0f, -ModelTurbine.BLADE_ROTATE);
        (this.extension_west = new ModelRenderer((ModelBase)this, 0, 4)).func_78793_a(0.0f, 20.0f, 0.0f);
        this.extension_west.func_78790_a(-4.0f, 0.0f, -1.0f, 3, 1, 2, 0.0f);
        this.setRotateAngle(this.extension_west, ModelTurbine.BLADE_ROTATE, 0.0f, 0.0f);
        (this.blade_east = new ModelRenderer((ModelBase)this, 10, 5)).func_78793_a(0.0f, 20.0f, 0.0f);
        this.blade_east.func_78790_a(4.0f, 0.0f, -1.5f, 4, 1, 3, 0.0f);
        this.setRotateAngle(this.blade_east, -ModelTurbine.BLADE_ROTATE, 0.0f, 0.0f);
        (this.blade_north = new ModelRenderer((ModelBase)this, 10, 0)).func_78793_a(0.0f, 20.0f, 0.0f);
        this.blade_north.func_78790_a(-1.5f, 0.0f, -8.0f, 3, 1, 4, 0.0f);
        this.setRotateAngle(this.blade_north, 0.0f, 0.0f, ModelTurbine.BLADE_ROTATE);
        (this.extension_east = new ModelRenderer((ModelBase)this, 0, 4)).func_78793_a(0.0f, 20.0f, 0.0f);
        this.extension_east.func_78790_a(1.0f, 0.0f, -1.0f, 3, 1, 2, 0.0f);
        this.setRotateAngle(this.extension_east, -ModelTurbine.BLADE_ROTATE, 0.0f, 0.0f);
        (this.rod = new ModelRenderer((ModelBase)this, 0, 44)).func_78793_a(-2.0f, 8.0f, -2.0f);
        this.rod.func_78790_a(0.0f, 0.0f, 0.0f, 4, 16, 4, 0.0f);
        (this.blade_south = new ModelRenderer((ModelBase)this, 10, 0)).func_78793_a(0.0f, 20.0f, 0.0f);
        this.blade_south.func_78790_a(-1.5f, 0.0f, 4.0f, 3, 1, 4, 0.0f);
        this.setRotateAngle(this.blade_south, 0.0f, 0.0f, -ModelTurbine.BLADE_ROTATE);
        (this.extension_north = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 20.0f, 0.0f);
        this.extension_north.func_78790_a(-1.0f, 0.0f, -4.0f, 2, 1, 3, 0.0f);
        this.setRotateAngle(this.extension_north, 0.0f, 0.0f, ModelTurbine.BLADE_ROTATE);
        (this.blade_west = new ModelRenderer((ModelBase)this, 10, 5)).func_78793_a(0.0f, 20.0f, 0.0f);
        this.blade_west.func_78790_a(-8.0f, 0.0f, -1.5f, 4, 1, 3, 0.0f);
        this.setRotateAngle(this.blade_west, ModelTurbine.BLADE_ROTATE, 0.0f, 0.0f);
    }
    
    public void render(final float size, final int index) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b((float)(index * 5), 0.0f, 1.0f, 0.0f);
        this.extension_south.func_78785_a(size);
        this.extension_west.func_78785_a(size);
        this.extension_east.func_78785_a(size);
        this.extension_north.func_78785_a(size);
        final float scale = index * 0.5f;
        final float widthDiv = 16.0f;
        this.renderBlade(this.blade_west, size, scale, scale / widthDiv, -0.25f, 0.0f);
        this.renderBlade(this.blade_east, size, scale, scale / widthDiv, 0.25f, 0.0f);
        this.renderBlade(this.blade_north, size, scale / widthDiv, scale, 0.0f, -0.25f);
        this.renderBlade(this.blade_south, size, scale / widthDiv, scale, 0.0f, 0.25f);
        GlStateManager.func_179121_F();
    }
    
    private void renderBlade(final ModelRenderer blade, final float size, final float scaleX, final float scaleZ, final float transX, final float transZ) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(transX, 0.0f, transZ);
        GlStateManager.func_179152_a(1.0f + scaleX, 1.0f, 1.0f + scaleZ);
        GlStateManager.func_179109_b(-transX, 0.0f, -transZ);
        blade.func_78785_a(size);
        GlStateManager.func_179121_F();
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
    
    static {
        ModelTurbine.BLADE_ROTATE = 0.418879f;
    }
}
