// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline;

import codechicken.lib.render.CCRenderState;

public interface IVertexOperation
{
    boolean load(final CCRenderState p0);
    
    void operate(final CCRenderState p0);
    
    int operationID();
}
