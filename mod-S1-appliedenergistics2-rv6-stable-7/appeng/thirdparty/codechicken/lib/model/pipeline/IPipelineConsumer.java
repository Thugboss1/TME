// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model.pipeline;

import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import appeng.thirdparty.codechicken.lib.model.CachedFormat;
import appeng.thirdparty.codechicken.lib.model.Quad;
import appeng.thirdparty.codechicken.lib.model.ISmartVertexConsumer;

public interface IPipelineConsumer extends ISmartVertexConsumer
{
    void setInputQuad(final Quad p0);
    
    void reset(final CachedFormat p0);
    
    void setParent(final IVertexConsumer p0);
}
