// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelTinyPotato extends ModelBase
{
    final ModelRenderer potato;
    
    public ModelTinyPotato() {
        this.field_78090_t = 16;
        this.field_78089_u = 16;
        (this.potato = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 4, 6, 4);
        this.potato.func_78793_a(-2.0f, 18.0f, -2.0f);
        this.potato.func_78787_b(64, 32);
    }
    
    public void render() {
        this.potato.func_78785_a(0.0625f);
    }
}
