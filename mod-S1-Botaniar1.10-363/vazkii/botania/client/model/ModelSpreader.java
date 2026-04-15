// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelSpreader extends ModelBase
{
    final ModelRenderer top;
    final ModelRenderer sideL;
    final ModelRenderer sideR;
    final ModelRenderer bottom;
    final ModelRenderer back;
    final ModelRenderer holeT;
    final ModelRenderer holeL;
    final ModelRenderer holeR;
    final ModelRenderer holeB;
    final ModelRenderer inside;
    
    public ModelSpreader() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.top = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.top.func_78790_a(-7.0f, -7.0f, -7.0f, 14, 1, 14, 0.0f);
        (this.sideL = new ModelRenderer((ModelBase)this, 0, 30)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.sideL.func_78790_a(6.0f, -6.0f, -6.0f, 1, 12, 12, 0.0f);
        (this.sideR = new ModelRenderer((ModelBase)this, 0, 30)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.sideR.func_78790_a(-7.0f, -6.0f, -6.0f, 1, 12, 12, 0.0f);
        (this.back = new ModelRenderer((ModelBase)this, 0, 29)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.back.func_78790_a(-7.0f, -6.0f, -7.0f, 14, 12, 1, 0.0f);
        (this.bottom = new ModelRenderer((ModelBase)this, 0, 15)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.bottom.func_78790_a(-7.0f, 6.0f, -7.0f, 14, 1, 14, 0.0f);
        (this.holeT = new ModelRenderer((ModelBase)this, 0, 54)).func_78793_a(0.0f, 10.0f, 6.0f);
        this.holeT.func_78790_a(-7.0f, 0.0f, 0.0f, 14, 4, 1, 0.0f);
        (this.holeL = new ModelRenderer((ModelBase)this, 30, 54)).func_78793_a(2.0f, 10.0f, 6.0f);
        this.holeL.func_78790_a(0.0f, 4.0f, 0.0f, 5, 4, 1, 0.0f);
        (this.holeR = new ModelRenderer((ModelBase)this, 30, 59)).func_78793_a(0.0f, 10.0f, 6.0f);
        this.holeR.func_78790_a(-7.0f, 4.0f, 0.0f, 5, 4, 1, 0.0f);
        (this.holeB = new ModelRenderer((ModelBase)this, 0, 59)).func_78793_a(0.0f, 18.0f, 6.0f);
        this.holeB.func_78790_a(-7.0f, 0.0f, 0.0f, 14, 4, 1, 0.0f);
        (this.inside = new ModelRenderer((ModelBase)this, 30, 30)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.inside.func_78790_a(-3.0f, -3.0f, -3.0f, 6, 6, 6, 0.0f);
    }
    
    public void render() {
        final float f = 0.0625f;
        this.top.func_78785_a(f);
        this.sideL.func_78785_a(f);
        this.sideR.func_78785_a(f);
        this.back.func_78785_a(f);
        this.bottom.func_78785_a(f);
        this.holeT.func_78785_a(f);
        this.holeL.func_78785_a(f);
        this.holeR.func_78785_a(f);
        this.holeB.func_78785_a(f);
    }
    
    public void renderCube() {
        final float f = 0.0625f;
        this.inside.func_78785_a(f);
    }
}
