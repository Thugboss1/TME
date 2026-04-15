// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.face;

import com.creativemd.creativecore.common.utils.math.vec.VectorFan;
import java.util.List;

public class CachedFaceRenderType implements IFaceRenderType
{
    private final boolean shouldBeRendered;
    private final boolean outside;
    private final List<VectorFan> fans;
    private final float scale;
    
    public CachedFaceRenderType(final List<VectorFan> fans, final float scale, final boolean shouldBeRendered, final boolean outside) {
        this.fans = fans;
        this.scale = scale;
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
        return true;
    }
    
    @Override
    public List<VectorFan> getCachedFans() {
        return this.fans;
    }
    
    @Override
    public float getScale() {
        return this.scale;
    }
}
