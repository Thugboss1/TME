// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline;

import codechicken.lib.util.ArrayUtils;
import codechicken.lib.render.pipeline.attribute.AttributeKey;
import codechicken.lib.render.CCRenderState;

public abstract class VertexAttribute<T> implements IVertexOperation
{
    private final int operationIndex;
    public boolean active;
    
    public VertexAttribute() {
        this.operationIndex = CCRenderState.registerOperation();
        this.active = false;
    }
    
    public abstract T newArray(final int p0);
    
    public abstract String getAttribName();
    
    @Override
    public int operationID() {
        return this.operationIndex;
    }
    
    public static <R> R copyOf(final AttributeKey<R> attr, final R src, final int length) {
        final R dst = attr.newArray(length);
        ArrayUtils.arrayCopy(src, 0, dst, 0, ((Object[])(Object)src).length);
        return dst;
    }
}
