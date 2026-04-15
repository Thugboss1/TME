// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelPylonMana extends ModelBase implements IPylonModel
{
    private final ModelRenderer platef;
    private final ModelRenderer plateb;
    private final ModelRenderer platel;
    private final ModelRenderer plater;
    private final ModelRenderer shardlf;
    private final ModelRenderer shardrf;
    private final ModelRenderer shardlb;
    private final ModelRenderer shardrb;
    
    public ModelPylonMana() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.platef = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.platef.func_78790_a(-3.0f, -4.0f, -8.0f, 6, 8, 2, 0.0f);
        (this.plateb = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.plateb.func_78790_a(-3.0f, -4.0f, -8.0f, 6, 8, 2, 0.0f);
        this.setRotation(this.plateb, 0.0f, 3.1415927f, 0.0f);
        (this.platel = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.platel.func_78790_a(-3.0f, -4.0f, -8.0f, 6, 8, 2, 0.0f);
        this.setRotation(this.platel, 0.0f, 1.5707964f, 0.0f);
        (this.plater = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.plater.func_78790_a(-3.0f, -4.0f, -8.0f, 6, 8, 2, 0.0f);
        this.setRotation(this.plater, 0.0f, -1.5707964f, 0.0f);
        (this.shardlf = new ModelRenderer((ModelBase)this, 0, 21)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardlf.func_78790_a(-5.0f, -9.0f, -5.0f, 5, 16, 3, 0.0f);
        (this.shardrf = new ModelRenderer((ModelBase)this, 16, 21)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardrf.func_78790_a(2.0f, -12.0f, -5.0f, 3, 16, 3, 0.0f);
        (this.shardlb = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardlb.func_78790_a(-5.0f, -10.0f, 0.0f, 6, 16, 5, 0.0f);
        (this.shardrb = new ModelRenderer((ModelBase)this, 22, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardrb.func_78790_a(3.0f, -11.0f, 0.0f, 2, 16, 5, 0.0f);
    }
    
    public void renderCrystal() {
        final float f = 0.0625f;
        this.shardlf.func_78785_a(f);
        this.shardrf.func_78785_a(f);
        this.shardlb.func_78785_a(f);
        this.shardrb.func_78785_a(f);
    }
    
    public void renderRing() {
        final float f = 0.0625f;
        this.platef.func_78785_a(f);
        this.plateb.func_78785_a(f);
        this.platel.func_78785_a(f);
        this.plater.func_78785_a(f);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
