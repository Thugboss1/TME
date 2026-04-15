// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelTransporterBox extends ModelBase
{
    ModelRenderer box;
    
    public ModelTransporterBox() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.box = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 7, 7, 7);
        this.box.func_78793_a(-3.5f, 0.0f, -3.5f);
        this.box.func_78787_b(64, 64);
        this.box.field_78809_i = true;
        this.setRotation(this.box, 0.0f, 0.0f, 0.0f);
    }
    
    public void render(final float size) {
        this.box.func_78785_a(size);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
