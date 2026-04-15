// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar;

import net.minecraft.client.model.ModelRenderer;

public class ModelPartRenderDetectionInfo
{
    public ModelRenderer modelPart;
    public float red;
    public float green;
    public float blue;
    public float alpha;
    
    public ModelPartRenderDetectionInfo(final ModelRenderer modelPart, final float red, final float green, final float blue, final float alpha) {
        this.modelPart = modelPart;
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = alpha;
    }
}
