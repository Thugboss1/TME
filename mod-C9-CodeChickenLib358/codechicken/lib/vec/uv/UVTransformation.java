// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.vec.uv;

import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.vec.ITransformation;

public abstract class UVTransformation extends ITransformation<UV, UVTransformation> implements IVertexOperation
{
    public static final int operationIndex;
    
    @Override
    public UVTransformation at(final UV point) {
        return new UVTransformationList(new UVTransformation[] { new UVTranslation(-point.u, -point.v), this, new UVTranslation(point.u, point.v) });
    }
    
    @Override
    public UVTransformationList with(final UVTransformation t) {
        return new UVTransformationList(new UVTransformation[] { this, t });
    }
    
    @Override
    public boolean load(final CCRenderState state) {
        return !this.isRedundant();
    }
    
    @Override
    public void operate(final CCRenderState state) {
        ((ITransformation<UV, Transformation>)this).apply(state.vert.uv);
        state.sprite = null;
    }
    
    @Override
    public int operationID() {
        return UVTransformation.operationIndex;
    }
    
    static {
        operationIndex = CCRenderState.registerOperation();
    }
}
