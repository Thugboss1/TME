// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model;

import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelBase;

public class ModelSimple<T> extends ModelBase
{
    protected ResourceLocation texture;
    protected String textureURL;
    
    public ModelSimple(final int texWidth, final int texHeight, final ResourceLocation texture) {
        this.field_78090_t = texWidth;
        this.field_78089_u = texHeight;
        this.texture = texture;
    }
    
    public ModelSimple(final int texWidth, final int texHeight, final String textureURL) {
        this.field_78090_t = texWidth;
        this.field_78089_u = texHeight;
        this.textureURL = textureURL;
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
    
    public void setRotationAngles(final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78087_a(f, f1, f2, f3, f4, f5, (Entity)null);
    }
    
    public void bindTexture(final T o) {
        final String url = this.getTextureURL();
        if (url != null) {
            UtilsFX.bindTextureURL(url);
        }
        else {
            UtilsFX.bindTexture(this.getTexture(o));
        }
    }
    
    public ResourceLocation getTexture(final T o) {
        return this.texture;
    }
    
    public String getTextureURL() {
        return this.textureURL;
    }
}
