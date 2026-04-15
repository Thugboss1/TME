// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.vec;

import codechicken.lib.render.CCRenderState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.render.pipeline.IVertexOperation;

public abstract class Transformation extends ITransformation<Vector3, Transformation> implements IVertexOperation
{
    public static final int operationIndex;
    
    public abstract void applyN(final Vector3 p0);
    
    public abstract void apply(final Matrix4 p0);
    
    @Override
    public Transformation at(final Vector3 point) {
        return new TransformationList(new Transformation[] { new Translation(-point.x, -point.y, -point.z), this, point.translation() });
    }
    
    @Override
    public TransformationList with(final Transformation t) {
        return new TransformationList(new Transformation[] { this, t });
    }
    
    @SideOnly(Side.CLIENT)
    public abstract void glApply();
    
    @Override
    public boolean load(final CCRenderState state) {
        state.pipeline.addRequirement(state.normalAttrib.operationID());
        return !this.isRedundant();
    }
    
    @Override
    public void operate(final CCRenderState state) {
        ((ITransformation<Vector3, Transformation>)this).apply(state.vert.vec);
        if (state.normalAttrib.active) {
            this.applyN(state.normal);
        }
    }
    
    @Override
    public int operationID() {
        return Transformation.operationIndex;
    }
    
    static {
        operationIndex = CCRenderState.registerOperation();
    }
}
