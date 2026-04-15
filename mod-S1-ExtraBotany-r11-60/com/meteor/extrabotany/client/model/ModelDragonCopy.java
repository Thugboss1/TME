// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.model;

import net.minecraft.client.renderer.GlStateManager;
import com.meteor.extrabotany.common.entity.EntityMagicArrow;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelDragonCopy extends ModelBase
{
    private final ModelRenderer head;
    private final ModelRenderer jaw;
    
    public ModelDragonCopy(final float p_i46588_1_) {
        this.field_78090_t = 256;
        this.field_78089_u = 256;
        this.func_78085_a("body.body", 0, 0);
        this.func_78085_a("wing.skin", -56, 88);
        this.func_78085_a("wingtip.skin", -56, 144);
        this.func_78085_a("rearleg.main", 0, 0);
        this.func_78085_a("rearfoot.main", 112, 0);
        this.func_78085_a("rearlegtip.main", 196, 0);
        this.func_78085_a("head.upperhead", 112, 30);
        this.func_78085_a("wing.bone", 112, 88);
        this.func_78085_a("head.upperlip", 176, 44);
        this.func_78085_a("jaw.jaw", 176, 65);
        this.func_78085_a("frontleg.main", 112, 104);
        this.func_78085_a("wingtip.bone", 112, 136);
        this.func_78085_a("frontfoot.main", 144, 104);
        this.func_78085_a("neck.box", 192, 104);
        this.func_78085_a("frontlegtip.main", 226, 138);
        this.func_78085_a("body.scale", 220, 53);
        this.func_78085_a("head.scale", 0, 0);
        this.func_78085_a("neck.scale", 48, 0);
        this.func_78085_a("head.nostril", 112, 0);
        final float f = -16.0f;
        (this.head = new ModelRenderer((ModelBase)this, "head")).func_78786_a("upperlip", -6.0f, -1.0f, -24.0f, 12, 5, 16);
        this.head.func_78786_a("upperhead", -8.0f, -8.0f, -10.0f, 16, 16, 16);
        this.head.field_78809_i = true;
        this.head.func_78786_a("scale", -5.0f, -12.0f, -4.0f, 2, 4, 6);
        this.head.func_78786_a("nostril", -5.0f, -3.0f, -22.0f, 2, 2, 4);
        this.head.field_78809_i = false;
        this.head.func_78786_a("scale", 3.0f, -12.0f, -4.0f, 2, 4, 6);
        this.head.func_78786_a("nostril", 3.0f, -3.0f, -22.0f, 2, 2, 4);
        (this.jaw = new ModelRenderer((ModelBase)this, "jaw")).func_78793_a(0.0f, 4.0f, -8.0f);
        this.jaw.func_78786_a("jaw", -6.0f, 0.0f, -16.0f, 12, 4, 16);
        this.head.func_78792_a(this.jaw);
    }
    
    public void render(final EntityMagicArrow arrow, final float netHeadYaw, final float headPitch, final float scale) {
        this.jaw.field_78795_f = (float)(Math.sin(0.6283185482025146) + 1.0) * 0.2f;
        this.head.field_78796_g = (float)(360.0 * Math.random());
        this.head.field_78795_f = headPitch * 0.017453292f;
        GlStateManager.func_179109_b(0.0f, -0.374375f, 0.0f);
        GlStateManager.func_179152_a(0.75f, 0.75f, 0.75f);
        this.head.func_78785_a(scale);
    }
}
