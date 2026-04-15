// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelEarmuffs extends ModelIEArmorBase
{
    public ModelRenderer[] modelParts;
    public ModelRenderer[] colouredParts;
    static ModelEarmuffs modelInstance;
    
    public ModelEarmuffs(final float modelSize, final float p_i1149_2_, final int textureWidthIn, final int textureHeightIn) {
        super(modelSize, p_i1149_2_, textureWidthIn, textureHeightIn);
        this.modelParts = new ModelRenderer[8];
        this.colouredParts = new ModelRenderer[4];
        (this.modelParts[0] = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-4.5f, -8.5f, 0.0f, 9, 1, 1, modelSize);
        this.field_78116_c.func_78792_a(this.modelParts[0]);
        (this.modelParts[1] = new ModelRenderer((ModelBase)this, 0, 18)).func_78790_a(-4.5f, -7.5f, 0.0f, 1, 4, 1, modelSize);
        this.modelParts[0].func_78792_a(this.modelParts[1]);
        (this.modelParts[2] = new ModelRenderer((ModelBase)this, 0, 18)).func_78790_a(3.5f, -7.5f, 0.0f, 1, 4, 1, modelSize);
        this.modelParts[0].func_78792_a(this.modelParts[2]);
        (this.modelParts[3] = new ModelRenderer((ModelBase)this, 0, 16)).func_78790_a(-4.5f, -8.5f, -1.5f, 9, 1, 1, modelSize);
        this.field_78116_c.func_78792_a(this.modelParts[3]);
        (this.modelParts[4] = new ModelRenderer((ModelBase)this, 0, 18)).func_78790_a(-4.5f, -7.5f, -1.5f, 1, 4, 1, modelSize);
        this.modelParts[3].func_78792_a(this.modelParts[4]);
        (this.modelParts[5] = new ModelRenderer((ModelBase)this, 0, 18)).func_78790_a(3.5f, -7.5f, -1.5f, 1, 4, 1, modelSize);
        this.modelParts[3].func_78792_a(this.modelParts[5]);
        (this.modelParts[6] = new ModelRenderer((ModelBase)this, 20, 24)).func_78790_a(-4.375f, -5.5f, -1.75f, 1, 4, 3, modelSize + 0.125f);
        this.field_78116_c.func_78792_a(this.modelParts[6]);
        (this.colouredParts[0] = new ModelRenderer((ModelBase)this, 20, 16)).func_78790_a(-4.875f, -6.5f, -1.75f, 1, 5, 3, modelSize);
        this.field_78116_c.func_78792_a(this.colouredParts[0]);
        (this.colouredParts[1] = new ModelRenderer((ModelBase)this, 28, 16)).func_78790_a(-5.25f, -5.0f, -1.25f, 1, 3, 2, modelSize + 0.125f);
        this.colouredParts[0].func_78792_a(this.colouredParts[1]);
        (this.modelParts[7] = new ModelRenderer((ModelBase)this, 20, 24)).func_78790_a(3.375f, -5.5f, -1.75f, 1, 4, 3, modelSize + 0.125f);
        this.field_78116_c.func_78792_a(this.modelParts[7]);
        (this.colouredParts[2] = new ModelRenderer((ModelBase)this, 20, 16)).func_78790_a(3.875f, -6.5f, -1.75f, 1, 5, 3, modelSize);
        this.field_78116_c.func_78792_a(this.colouredParts[2]);
        (this.colouredParts[3] = new ModelRenderer((ModelBase)this, 28, 16)).func_78790_a(4.25f, -5.0f, -1.25f, 1, 3, 2, modelSize + 0.125f);
        this.colouredParts[2].func_78792_a(this.colouredParts[3]);
        this.field_178720_f.field_78807_k = true;
        this.field_78115_e.field_78807_k = true;
        this.field_178722_k.field_78807_k = true;
        this.field_178721_j.field_78807_k = true;
    }
    
    public static ModelEarmuffs getModel() {
        if (ModelEarmuffs.modelInstance == null) {
            ModelEarmuffs.modelInstance = new ModelEarmuffs(0.0625f, 0.0f, 64, 32);
        }
        return ModelEarmuffs.modelInstance;
    }
}
