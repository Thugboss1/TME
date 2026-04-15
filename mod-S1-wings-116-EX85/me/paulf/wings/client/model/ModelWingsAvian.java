// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.model;

import me.paulf.wings.client.flight.Animator;
import net.minecraft.client.model.ModelBase;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.model.ModelRenderer;
import me.paulf.wings.client.flight.AnimatorAvian;

public final class ModelWingsAvian extends ModelWings<AnimatorAvian>
{
    private final ModelRenderer root;
    private final ImmutableList<ModelRenderer> bonesLeft;
    private final ImmutableList<ModelRenderer> bonesRight;
    private final ImmutableList<ModelRenderer> feathersLeft;
    private final ImmutableList<ModelRenderer> feathersRight;
    
    public ModelWingsAvian() {
        final int n = 64;
        this.field_78089_u = n;
        this.field_78090_t = n;
        this.root = new ModelRenderer((ModelBase)this, 0, 0);
        final ModelRenderer coracoidLeft = new ModelRenderer((ModelBase)this, 0, 28);
        coracoidLeft.func_78793_a(1.5f, 5.5f, 2.5f);
        coracoidLeft.func_78790_a(0.0f, -1.5f, -1.5f, 5, 3, 3, 0.0f);
        final ModelRenderer coracoidRight = new ModelRenderer((ModelBase)this, 0, 34);
        coracoidRight.func_78793_a(-1.5f, 5.5f, 2.5f);
        coracoidRight.func_78790_a(-5.0f, -1.5f, -1.5f, 5, 3, 3, 0.0f);
        final ModelRenderer humerusLeft = new ModelRenderer((ModelBase)this, 0, 0);
        humerusLeft.func_78793_a(4.7f, -0.6f, 0.1f);
        humerusLeft.func_78790_a(-0.1f, -1.1f, -2.0f, 7, 3, 4, 0.0f);
        final ModelRenderer humerusRight = new ModelRenderer((ModelBase)this, 0, 7);
        humerusRight.func_78793_a(-4.7f, -0.6f, 0.1f);
        humerusRight.func_78790_a(-6.9f, -1.1f, -2.0f, 7, 3, 4, 0.0f);
        final ModelRenderer ulnaLeft = new ModelRenderer((ModelBase)this, 22, 0);
        ulnaLeft.func_78793_a(6.5f, 0.2f, 0.1f);
        ulnaLeft.func_78790_a(0.0f, -1.5f, -1.5f, 9, 3, 3, 0.0f);
        final ModelRenderer ulnaRight = new ModelRenderer((ModelBase)this, 22, 6);
        ulnaRight.func_78793_a(-6.5f, 0.2f, 0.1f);
        ulnaRight.func_78790_a(-9.0f, -1.5f, -1.5f, 9, 3, 3, 0.0f);
        final ModelRenderer carpalsLeft = new ModelRenderer((ModelBase)this, 46, 0);
        carpalsLeft.func_78793_a(8.5f, 0.0f, 0.0f);
        carpalsLeft.func_78790_a(0.0f, -1.0f, -1.0f, 5, 2, 2, 0.0f);
        final ModelRenderer carpalsRight = new ModelRenderer((ModelBase)this, 46, 4);
        carpalsRight.func_78793_a(-8.5f, 0.0f, 0.0f);
        carpalsRight.func_78790_a(-5.0f, -1.0f, -1.0f, 5, 2, 2, 0.0f);
        final ModelRenderer feathersCoracoidLeft = new ModelRenderer((ModelBase)this);
        feathersCoracoidLeft.func_78793_a(0.4f, 0.0f, 1.0f);
        add3DTexture(feathersCoracoidLeft, 6, 40, 0.0f, 0.0f, -1.0f, 6, 8);
        final ModelRenderer feathersCoracoidRight = new ModelRenderer((ModelBase)this);
        feathersCoracoidRight.func_78793_a(-0.4f, 0.0f, 1.0f);
        add3DTexture(feathersCoracoidRight, 0, 40, -6.0f, 0.0f, -1.0f, 6, 8);
        final ModelRenderer feathersTertiaryLeft = new ModelRenderer((ModelBase)this);
        feathersTertiaryLeft.func_78793_a(0.0f, 1.5f, 1.0f);
        add3DTexture(feathersTertiaryLeft, 10, 14, 0.0f, 0.0f, -0.5f, 10, 14);
        final ModelRenderer feathersTertiaryRight = new ModelRenderer((ModelBase)this);
        feathersTertiaryRight.func_78793_a(0.0f, 1.5f, 1.0f);
        add3DTexture(feathersTertiaryRight, 0, 14, -10.0f, 0.0f, -0.5f, 10, 14);
        final ModelRenderer feathersSecondaryLeft = new ModelRenderer((ModelBase)this, 22, 12);
        feathersSecondaryLeft.func_78793_a(0.0f, 1.0f, 0.0f);
        add3DTexture(feathersSecondaryLeft, 31, 14, -2.0f, 0.0f, -0.5f, 11, 12);
        final ModelRenderer feathersSecondaryRight = new ModelRenderer((ModelBase)this);
        feathersSecondaryRight.func_78793_a(0.0f, 1.0f, 0.0f);
        add3DTexture(feathersSecondaryRight, 20, 14, -9.0f, 0.0f, -0.5f, 11, 12);
        final ModelRenderer feathersPrimaryLeft = new ModelRenderer((ModelBase)this);
        feathersPrimaryLeft.func_78793_a(0.0f, 0.0f, 0.0f);
        add3DTexture(feathersPrimaryLeft, 53, 14, 0.0f, -2.1f, -0.5f, 11, 11);
        final ModelRenderer feathersPrimaryRight = new ModelRenderer((ModelBase)this);
        feathersPrimaryRight.func_78793_a(0.0f, 0.0f, 0.0f);
        add3DTexture(feathersPrimaryRight, 42, 14, -11.0f, -2.1f, -0.5f, 11, 11);
        ulnaLeft.func_78792_a(carpalsLeft);
        ulnaLeft.func_78792_a(feathersSecondaryLeft);
        ulnaRight.func_78792_a(carpalsRight);
        ulnaRight.func_78792_a(feathersSecondaryRight);
        carpalsLeft.func_78792_a(feathersPrimaryLeft);
        carpalsRight.func_78792_a(feathersPrimaryRight);
        humerusLeft.func_78792_a(ulnaLeft);
        humerusLeft.func_78792_a(feathersTertiaryLeft);
        humerusRight.func_78792_a(ulnaRight);
        humerusRight.func_78792_a(feathersTertiaryRight);
        coracoidLeft.func_78792_a(humerusLeft);
        coracoidLeft.func_78792_a(feathersCoracoidLeft);
        coracoidRight.func_78792_a(humerusRight);
        coracoidRight.func_78792_a(feathersCoracoidRight);
        this.root.func_78792_a(coracoidLeft);
        this.root.func_78792_a(coracoidRight);
        this.bonesLeft = (ImmutableList<ModelRenderer>)ImmutableList.of((Object)coracoidLeft, (Object)humerusLeft, (Object)ulnaLeft, (Object)carpalsLeft);
        this.bonesRight = (ImmutableList<ModelRenderer>)ImmutableList.of((Object)coracoidRight, (Object)humerusRight, (Object)ulnaRight, (Object)carpalsRight);
        this.feathersLeft = (ImmutableList<ModelRenderer>)ImmutableList.of((Object)feathersCoracoidLeft, (Object)feathersTertiaryLeft, (Object)feathersSecondaryLeft, (Object)feathersPrimaryLeft);
        this.feathersRight = (ImmutableList<ModelRenderer>)ImmutableList.of((Object)feathersCoracoidRight, (Object)feathersTertiaryRight, (Object)feathersSecondaryRight, (Object)feathersPrimaryRight);
    }
    
    @Override
    public void render(final AnimatorAvian animator, final float delta, final float scale) {
        for (int i = 0; i < this.bonesLeft.size(); ++i) {
            final ModelRenderer left = (ModelRenderer)this.bonesLeft.get(i);
            final ModelRenderer right = (ModelRenderer)this.bonesRight.get(i);
            ModelWings.setAngles(left, right, animator.getWingRotation(i, delta));
        }
        for (int i = 0; i < this.feathersLeft.size(); ++i) {
            final ModelRenderer left = (ModelRenderer)this.feathersLeft.get(i);
            final ModelRenderer right = (ModelRenderer)this.feathersRight.get(i);
            ModelWings.setAngles(left, right, animator.getFeatherRotation(i, delta));
        }
        this.root.func_78785_a(scale);
    }
    
    private static void add3DTexture(final ModelRenderer model, final int u, final int v, final float offX, final float offY, final float offZ, final int width, final int height) {
        model.field_78804_l.add(Model3DTexture.create(model, offX, offY, offZ, width, height, u, v));
    }
}
