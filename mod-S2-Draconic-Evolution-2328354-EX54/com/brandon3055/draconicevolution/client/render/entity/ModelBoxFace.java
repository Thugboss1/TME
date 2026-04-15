// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBox;

public class ModelBoxFace extends ModelBox
{
    public final int face;
    
    public ModelBoxFace(final ModelRenderer renderer, final int textureOffsetX, final int textureOffsetY, final float offX, final float offY, final float offZ, final int width, final int height, final int depth, final int face) {
        super(renderer, textureOffsetX, textureOffsetY, offX, offY, offZ, width, height, depth, 0.0f);
        this.face = face;
    }
    
    public void func_178780_a(final BufferBuilder renderer, final float scale) {
        this.field_78254_i[this.face].func_178765_a(renderer, scale);
    }
}
