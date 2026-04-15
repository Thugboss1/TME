// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline;

import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.pipeline.attribute.AttributeKey;
import codechicken.lib.vec.Vertex5;

public interface IVertexSource
{
    Vertex5[] getVertices();
    
     <T> T getAttributes(final AttributeKey<T> p0);
    
    boolean hasAttribute(final AttributeKey<?> p0);
    
    void prepareVertex(final CCRenderState p0);
}
