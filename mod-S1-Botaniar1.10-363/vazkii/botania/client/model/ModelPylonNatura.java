// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelPylonNatura extends ModelBase implements IPylonModel
{
    private final ModelRenderer platef;
    private final ModelRenderer plateb;
    private final ModelRenderer platel;
    private final ModelRenderer plater;
    private final ModelRenderer shardlbt;
    private final ModelRenderer shardrbt;
    private final ModelRenderer shardlft;
    private final ModelRenderer shardrft;
    private final ModelRenderer shardlbb;
    private final ModelRenderer shardrbb;
    private final ModelRenderer shardlfb;
    private final ModelRenderer shardrfb;
    
    public ModelPylonNatura() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.platef = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.platef.func_78790_a(-4.0f, -4.0f, -8.0f, 8, 8, 2, 0.0f);
        (this.plateb = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.plateb.func_78790_a(-4.0f, -4.0f, -8.0f, 8, 8, 2, 0.0f);
        this.setRotation(this.plateb, 0.0f, 3.1415927f, 0.0f);
        (this.platel = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.platel.func_78790_a(-4.0f, -4.0f, -8.0f, 8, 8, 2, 0.0f);
        this.setRotation(this.platel, 0.0f, 1.5707964f, 0.0f);
        (this.plater = new ModelRenderer((ModelBase)this, 36, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.plater.func_78790_a(-4.0f, -4.0f, -8.0f, 8, 8, 2, 0.0f);
        this.setRotation(this.plater, 0.0f, -1.5707964f, 0.0f);
        (this.shardrft = new ModelRenderer((ModelBase)this, 16, 32)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardrft.func_78790_a(2.0f, -13.0f, -5.0f, 3, 7, 3, 0.0f);
        (this.shardlbt = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardlbt.func_78790_a(-5.0f, -11.0f, 0.0f, 6, 9, 5, 0.0f);
        (this.shardrbt = new ModelRenderer((ModelBase)this, 22, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardrbt.func_78790_a(3.0f, -12.0f, 0.0f, 2, 8, 5, 0.0f);
        (this.shardlft = new ModelRenderer((ModelBase)this, 0, 32)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardlft.func_78790_a(-5.0f, -10.0f, -5.0f, 5, 10, 3, 0.0f);
        (this.shardrfb = new ModelRenderer((ModelBase)this, 16, 42)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardrfb.func_78790_a(2.0f, -4.0f, -5.0f, 3, 9, 3, 0.0f);
        (this.shardlbb = new ModelRenderer((ModelBase)this, 0, 14)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardlbb.func_78790_a(-5.0f, 0.0f, 0.0f, 6, 7, 5, 0.0f);
        (this.shardrbb = new ModelRenderer((ModelBase)this, 22, 13)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardrbb.func_78790_a(3.0f, -2.0f, 0.0f, 2, 8, 5, 0.0f);
        (this.shardlfb = new ModelRenderer((ModelBase)this, 0, 45)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.shardlfb.func_78790_a(-5.0f, 2.0f, -5.0f, 5, 6, 3, 0.0f);
    }
    
    public void renderCrystal() {
        final float f = 0.0625f;
        this.shardrft.func_78785_a(f);
        this.shardlbt.func_78785_a(f);
        this.shardrbt.func_78785_a(f);
        this.shardlft.func_78785_a(f);
        this.shardrfb.func_78785_a(f);
        this.shardlbb.func_78785_a(f);
        this.shardrbb.func_78785_a(f);
        this.shardlfb.func_78785_a(f);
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
