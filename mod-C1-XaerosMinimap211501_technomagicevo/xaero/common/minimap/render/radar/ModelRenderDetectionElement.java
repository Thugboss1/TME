// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar;

import java.util.Iterator;
import java.util.Set;
import net.minecraft.client.model.ModelRenderer;
import java.util.HashMap;
import net.minecraft.client.model.ModelBase;

public class ModelRenderDetectionElement
{
    public ModelBase model;
    public int renderTexture;
    public int blendSrcFactor;
    public int blendDestFactor;
    public int blendAlphaSrcFactor;
    public int blendAlphaDestFactor;
    public boolean depthTest;
    public int depthFunc;
    public boolean depthMask;
    public boolean colorMaskR;
    public boolean colorMaskG;
    public boolean colorMaskB;
    public boolean colorMaskA;
    public float red;
    public float green;
    public float blue;
    public float alpha;
    public boolean cullFace;
    public int cullMode;
    public boolean allVisible;
    private HashMap<ModelRenderer, ModelPartRenderDetectionInfo> visibleParts;
    
    public ModelRenderDetectionElement(final ModelBase model, final int renderTexture, final int blendSrcFactor, final int blendDestFactor, final int blendAlphaSrcFactor, final int blendAlphaDestFactor, final boolean depthTest, final int depthFunc, final boolean depthMask, final boolean colorMaskR, final boolean colorMaskG, final boolean colorMaskB, final boolean colorMaskA, final float red, final float green, final float blue, final float alpha, final boolean cullFace, final int cullMode) {
        this.model = model;
        this.renderTexture = renderTexture;
        this.blendSrcFactor = blendSrcFactor;
        this.blendDestFactor = blendDestFactor;
        this.blendAlphaSrcFactor = blendAlphaSrcFactor;
        this.blendAlphaDestFactor = blendAlphaDestFactor;
        this.depthTest = depthTest;
        this.depthFunc = depthFunc;
        this.depthMask = depthMask;
        this.colorMaskR = colorMaskR;
        this.colorMaskG = colorMaskG;
        this.colorMaskB = colorMaskB;
        this.colorMaskA = colorMaskA;
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = alpha;
        this.cullFace = cullFace;
        this.cullMode = cullMode;
    }
    
    @Override
    public String toString() {
        return this.model + " " + this.renderTexture;
    }
    
    public void addVisibleModelPart(final ModelRenderer part, final float red, final float green, final float blue, final float alpha) {
        if (this.visibleParts == null) {
            this.visibleParts = new HashMap<ModelRenderer, ModelPartRenderDetectionInfo>();
        }
        this.visibleParts.put(part, new ModelPartRenderDetectionInfo(part, red, green, blue, alpha));
    }
    
    public ModelPartRenderDetectionInfo getModelPartRenderInfo(final ModelRenderer part) {
        ModelPartRenderDetectionInfo mprdi = (this.visibleParts == null) ? null : this.visibleParts.get(part);
        if (mprdi == null && this.allVisible) {
            mprdi = new ModelPartRenderDetectionInfo(part, this.red, this.green, this.blue, this.alpha);
        }
        return mprdi;
    }
    
    public boolean isEmpty() {
        return !this.allVisible && (this.visibleParts == null || this.visibleParts.isEmpty());
    }
    
    public boolean sameVisibility(final ModelRenderDetectionElement other) {
        final HashMap<ModelRenderer, ModelPartRenderDetectionInfo> otherVisibleParts = other.visibleParts;
        if (this.visibleParts == null != (otherVisibleParts == null)) {
            return false;
        }
        if (this.visibleParts == null) {
            return true;
        }
        if (this.visibleParts.size() != otherVisibleParts.size()) {
            return false;
        }
        final Set<ModelRenderer> keySet = this.visibleParts.keySet();
        for (final ModelRenderer key : keySet) {
            if (!otherVisibleParts.containsKey(key)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean hasProperties(final ModelBase model, final int renderTexture, final int blendSrcFactor, final int blendDestFactor, final int blendAlphaSrcFactor, final int blendAlphaDestFactor, final boolean depthTest, final int depthFunc, final boolean depthMask, final boolean colorMaskR, final boolean colorMaskG, final boolean colorMaskB, final boolean colorMaskA, final boolean cullFace, final int cullMode) {
        return model == this.model && renderTexture == this.renderTexture && blendSrcFactor == this.blendSrcFactor && blendDestFactor == this.blendDestFactor && blendAlphaSrcFactor == this.blendAlphaSrcFactor && blendAlphaDestFactor == this.blendAlphaDestFactor && depthTest == this.depthTest && depthFunc == this.depthFunc && depthMask == this.depthMask && colorMaskR == this.colorMaskR && colorMaskG == this.colorMaskG && colorMaskB == this.colorMaskB && colorMaskA == this.colorMaskA && cullFace == this.cullFace && cullMode == this.cullMode;
    }
}
