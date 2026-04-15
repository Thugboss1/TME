// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline.attribute;

import codechicken.lib.vec.Rotation;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.vec.Vector3;
import codechicken.lib.render.pipeline.VertexAttribute;

public class NormalAttribute extends VertexAttribute<Vector3[]>
{
    public static final AttributeKey<Vector3[]> attributeKey;
    private Vector3[] normalRef;
    
    @Override
    public Vector3[] newArray(final int length) {
        return new Vector3[length];
    }
    
    @Override
    public String getAttribName() {
        return "normalAttrib";
    }
    
    @Override
    public boolean load(final CCRenderState state) {
        this.normalRef = state.model.getAttributes(NormalAttribute.attributeKey);
        if (state.model.hasAttribute(NormalAttribute.attributeKey)) {
            return this.normalRef != null;
        }
        if (state.model.hasAttribute(SideAttribute.attributeKey)) {
            state.pipeline.addDependency(state.sideAttrib);
            return true;
        }
        throw new IllegalStateException("Normals requested but neither normal or side attrutes are provided by the model");
    }
    
    @Override
    public void operate(final CCRenderState state) {
        if (this.normalRef != null) {
            state.normal.set(this.normalRef[state.vertexIndex]);
        }
        else {
            state.normal.set(Rotation.axes[state.side]);
        }
    }
    
    static {
        attributeKey = new AttributeKey<Vector3[]>() {
            @Override
            public Vector3[] newArray(final int length) {
                return new Vector3[length];
            }
        };
    }
}
