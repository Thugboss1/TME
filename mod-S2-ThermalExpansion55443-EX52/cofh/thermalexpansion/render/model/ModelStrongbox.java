// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelStrongbox extends ModelBase
{
    public ModelRenderer boxLid;
    public ModelRenderer boxBase;
    public ModelRenderer publicKnob;
    public ModelRenderer friendsKnob;
    public ModelRenderer teamKnob;
    public ModelRenderer privateKnob;
    
    public ModelStrongbox() {
        (this.boxLid = new ModelRenderer((ModelBase)this, 0, 0).func_78787_b(64, 64)).func_78790_a(0.0f, -5.0f, -14.0f, 14, 5, 14, 0.0f);
        this.boxLid.field_78800_c = 1.0f;
        this.boxLid.field_78797_d = 7.0f;
        this.boxLid.field_78798_e = 15.0f;
        (this.boxBase = new ModelRenderer((ModelBase)this, 0, 19).func_78787_b(64, 64)).func_78790_a(0.0f, 0.0f, 0.0f, 14, 10, 14, 0.0f);
        this.boxBase.field_78800_c = 1.0f;
        this.boxBase.field_78797_d = 6.0f;
        this.boxBase.field_78798_e = 1.0f;
        (this.publicKnob = new ModelRenderer((ModelBase)this, 0, 0).func_78787_b(64, 64)).func_78790_a(-1.0f, -2.0f, -15.0f, 2, 4, 1, 0.0f);
        this.publicKnob.field_78800_c = 8.0f;
        this.publicKnob.field_78797_d = 7.0f;
        this.publicKnob.field_78798_e = 15.0f;
        (this.friendsKnob = new ModelRenderer((ModelBase)this, 6, 0).func_78787_b(64, 64)).func_78790_a(-1.0f, -2.0f, -15.0f, 2, 4, 1, 0.0f);
        this.friendsKnob.field_78800_c = 8.0f;
        this.friendsKnob.field_78797_d = 7.0f;
        this.friendsKnob.field_78798_e = 15.0f;
        (this.teamKnob = new ModelRenderer((ModelBase)this, 6, 5).func_78787_b(64, 64)).func_78790_a(-1.0f, -2.0f, -15.0f, 2, 4, 1, 0.0f);
        this.teamKnob.field_78800_c = 8.0f;
        this.teamKnob.field_78797_d = 7.0f;
        this.teamKnob.field_78798_e = 15.0f;
        (this.privateKnob = new ModelRenderer((ModelBase)this, 0, 5).func_78787_b(64, 64)).func_78790_a(-1.0f, -2.0f, -15.0f, 2, 4, 1, 0.0f);
        this.privateKnob.field_78800_c = 8.0f;
        this.privateKnob.field_78797_d = 7.0f;
        this.privateKnob.field_78798_e = 15.0f;
    }
    
    public void render(final int access) {
        this.boxLid.func_78785_a(0.0625f);
        this.boxBase.func_78785_a(0.0625f);
        if (access == 0) {
            this.publicKnob.field_78795_f = this.boxLid.field_78795_f;
            this.publicKnob.func_78785_a(0.0625f);
        }
        else if (access == 1) {
            this.friendsKnob.field_78795_f = this.boxLid.field_78795_f;
            this.friendsKnob.func_78785_a(0.0625f);
        }
        else if (access == 2) {
            this.teamKnob.field_78795_f = this.boxLid.field_78795_f;
            this.teamKnob.func_78785_a(0.0625f);
        }
        else if (access == 3) {
            this.privateKnob.field_78795_f = this.boxLid.field_78795_f;
            this.privateKnob.func_78785_a(0.0625f);
        }
    }
}
