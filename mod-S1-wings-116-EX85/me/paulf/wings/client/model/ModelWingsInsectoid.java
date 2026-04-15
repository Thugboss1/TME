// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.model;

import me.paulf.wings.client.flight.Animator;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import me.paulf.wings.client.flight.AnimatorInsectoid;

public final class ModelWingsInsectoid extends ModelWings<AnimatorInsectoid>
{
    private final ModelRenderer root;
    private final ModelRenderer wingLeft;
    private final ModelRenderer wingRight;
    
    public ModelWingsInsectoid() {
        final int n = 64;
        this.field_78089_u = n;
        this.field_78090_t = n;
        this.root = new ModelRenderer((ModelBase)this, 0, 0);
        (this.wingLeft = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 2.0f, 3.5f);
        this.wingLeft.func_78790_a(0.0f, -8.0f, 0.0f, 19, 24, 0, 0.0f);
        (this.wingRight = new ModelRenderer((ModelBase)this, 0, 24)).func_78793_a(0.0f, 2.0f, 3.5f);
        this.wingRight.func_78790_a(-19.0f, -8.0f, 0.0f, 19, 24, 0, 0.0f);
        this.root.func_78792_a(this.wingLeft);
        this.root.func_78792_a(this.wingRight);
    }
    
    @Override
    public void render(final AnimatorInsectoid animator, final float delta, final float scale) {
        ModelWings.setAngles(this.wingLeft, this.wingRight, animator.getRotation(delta));
        this.root.func_78785_a(scale);
    }
}
