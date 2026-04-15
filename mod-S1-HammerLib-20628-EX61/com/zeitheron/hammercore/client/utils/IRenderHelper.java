// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public interface IRenderHelper
{
    public static final ResourceLocation END_PORTAL_TEXTURE = new ResourceLocation("textures/entity/end_portal.png");
    
    default void renderEndPortalEffect(final double x, final double y, final double z, final EnumFacing... renderSides) {
        this.renderEndPortalEffect(x, y, z, IRenderHelper.END_PORTAL_TEXTURE, renderSides);
    }
    
    void renderEndPortalEffect(final double p0, final double p1, final double p2, final ResourceLocation p3, final EnumFacing... p4);
}
