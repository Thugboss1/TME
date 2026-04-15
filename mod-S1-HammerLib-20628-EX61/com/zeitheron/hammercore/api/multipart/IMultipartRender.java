// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.multipart;

import com.zeitheron.hammercore.HammerCore;
import net.minecraft.util.ResourceLocation;

public interface IMultipartRender<MP extends MultipartSignature>
{
    void renderMultipartAt(final MP p0, final double p1, final double p2, final double p3, final float p4, final ResourceLocation p5);
    
    default void bindTexture(final ResourceLocation location) {
        HammerCore.renderProxy.bindTexture(location);
    }
}
