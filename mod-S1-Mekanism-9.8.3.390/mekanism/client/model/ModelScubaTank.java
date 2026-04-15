// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelScubaTank extends ModelBase
{
    ModelRenderer tankL;
    ModelRenderer tankR;
    ModelRenderer tankdock;
    ModelRenderer capL;
    ModelRenderer capR;
    ModelRenderer tankbridge;
    ModelRenderer tankpipelower;
    ModelRenderer tankpipeupper;
    ModelRenderer tankbackbrace;
    
    public ModelScubaTank() {
        this.field_78090_t = 128;
        this.field_78089_u = 64;
        (this.tankL = new ModelRenderer((ModelBase)this, 23, 54)).func_78789_a(-1.0f, 2.0f, 4.0f, 3, 7, 3);
        this.tankL.func_78793_a(0.0f, 0.0f, 0.0f);
        this.tankL.func_78787_b(128, 64);
        this.tankL.field_78809_i = true;
        this.setRotation(this.tankL, -0.2443461f, 0.5235988f, 0.0f);
        (this.tankR = new ModelRenderer((ModelBase)this, 23, 54)).func_78789_a(-2.0f, 2.0f, 4.0f, 3, 7, 3);
        this.tankR.func_78793_a(0.0f, 0.0f, 0.0f);
        this.tankR.func_78787_b(128, 64);
        this.tankR.field_78809_i = true;
        this.setRotation(this.tankR, -0.2443461f, -0.5235988f, 0.0f);
        this.tankR.field_78809_i = false;
        (this.tankdock = new ModelRenderer((ModelBase)this, 0, 55)).func_78789_a(-2.0f, 5.0f, 1.0f, 4, 4, 5);
        this.tankdock.func_78793_a(0.0f, 0.0f, 0.0f);
        this.tankdock.func_78787_b(128, 64);
        this.tankdock.field_78809_i = true;
        this.setRotation(this.tankdock, 0.0f, 0.0f, 0.0f);
        (this.capL = new ModelRenderer((ModelBase)this, 23, 51)).func_78789_a(-0.5f, 1.0f, 4.5f, 2, 1, 2);
        this.capL.func_78793_a(0.0f, 0.0f, 0.0f);
        this.capL.func_78787_b(128, 64);
        this.capL.field_78809_i = true;
        this.setRotation(this.capL, -0.2443461f, 0.5235988f, 0.0f);
        (this.capR = new ModelRenderer((ModelBase)this, 23, 51)).func_78789_a(-1.5f, 1.0f, 4.5f, 2, 1, 2);
        this.capR.func_78793_a(0.0f, 0.0f, 0.0f);
        this.capR.func_78787_b(128, 64);
        this.capR.field_78809_i = true;
        this.setRotation(this.capR, -0.2443461f, -0.5235988f, 0.0f);
        (this.tankbridge = new ModelRenderer((ModelBase)this, 0, 47)).func_78789_a(-1.0f, 3.0f, -1.5f, 2, 5, 3);
        this.tankbridge.func_78793_a(0.0f, 0.0f, 0.0f);
        this.tankbridge.func_78787_b(128, 64);
        this.tankbridge.field_78809_i = true;
        this.setRotation(this.tankbridge, 0.5934119f, 0.0f, 0.0f);
        (this.tankpipelower = new ModelRenderer((ModelBase)this, 0, 37)).func_78789_a(-0.5f, 2.0f, 3.0f, 1, 4, 1);
        this.tankpipelower.func_78793_a(0.0f, 0.0f, 0.0f);
        this.tankpipelower.func_78787_b(128, 64);
        this.tankpipelower.field_78809_i = true;
        this.setRotation(this.tankpipelower, 0.2094395f, 0.0f, 0.0f);
        (this.tankpipeupper = new ModelRenderer((ModelBase)this, 4, 38)).func_78789_a(-0.5f, 1.0f, 1.5f, 1, 1, 3);
        this.tankpipeupper.func_78793_a(0.0f, 0.0f, 0.0f);
        this.tankpipeupper.func_78787_b(128, 64);
        this.tankpipeupper.field_78809_i = true;
        this.setRotation(this.tankpipeupper, 0.0f, 0.0f, 0.0f);
        (this.tankbackbrace = new ModelRenderer((ModelBase)this, 0, 42)).func_78789_a(-3.0f, 2.0f, 0.5f, 6, 3, 2);
        this.tankbackbrace.func_78793_a(0.0f, 0.0f, 0.0f);
        this.tankbackbrace.func_78787_b(128, 64);
        this.tankbackbrace.field_78809_i = true;
        this.setRotation(this.tankbackbrace, 0.2443461f, 0.0f, 0.0f);
    }
    
    public void render(final float size) {
        this.tankL.func_78785_a(size);
        this.tankR.func_78785_a(size);
        this.tankdock.func_78785_a(size);
        this.capL.func_78785_a(size);
        this.capR.func_78785_a(size);
        this.tankbridge.func_78785_a(size);
        this.tankpipelower.func_78785_a(size);
        this.tankpipeupper.func_78785_a(size);
        this.tankbackbrace.func_78785_a(size);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
