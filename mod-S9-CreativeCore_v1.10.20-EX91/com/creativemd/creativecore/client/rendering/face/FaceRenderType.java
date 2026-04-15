// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.face;

import com.creativemd.creativecore.common.utils.math.vec.VectorFan;
import java.util.List;

public enum FaceRenderType implements IFaceRenderType
{
    INSIDE_RENDERED(true, false), 
    INSIDE_NOT_RENDERED(false, false), 
    OUTSIDE_RENDERED(true, true), 
    OUTSIDE_NOT_RENDERD(false, true);
    
    private final boolean shouldBeRendered;
    private final boolean outside;
    
    private FaceRenderType(final boolean shouldBeRendered, final boolean outside) {
        this.shouldBeRendered = shouldBeRendered;
        this.outside = outside;
    }
    
    @Override
    public boolean shouldRender() {
        return this.shouldBeRendered;
    }
    
    @Override
    public boolean isOutside() {
        return this.outside;
    }
    
    @Override
    public boolean hasCachedFans() {
        return false;
    }
    
    @Override
    public List<VectorFan> getCachedFans() {
        return null;
    }
    
    @Override
    public float getScale() {
        return 1.0f;
    }
}
