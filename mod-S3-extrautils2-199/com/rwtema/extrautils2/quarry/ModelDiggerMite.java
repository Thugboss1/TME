// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelBase;

public class ModelDiggerMite extends ModelBase
{
    private final ResourceLocation location;
    private final ModelRenderer helmet;
    private final ModelRenderer helmetBrim;
    private final ModelRenderer mite;
    
    public ModelDiggerMite() {
        this.location = new ResourceLocation("extrautils2:textures/entity/miner.png");
        this.field_78090_t = 16;
        this.field_78089_u = 8;
        (this.helmet = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-1.0f, 0.0f, -1.0f, 2, 2, 2);
        (this.helmetBrim = new ModelRenderer((ModelBase)this, 8, 0)).func_78790_a(-1.0f, 0.0f, -1.0f, 2, 1, 2, 1.25f);
        (this.mite = new ModelRenderer((ModelBase)this, 0, 4)).func_78789_a(-1.0f, -2.0f, -1.0f, 2, 2, 2);
    }
    
    public void render(final float scale) {
        this.helmet.func_78785_a(scale);
        this.helmetBrim.func_78785_a(scale);
        this.mite.func_78785_a(scale);
    }
}
