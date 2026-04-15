// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline.attribute;

import codechicken.lib.util.VectorUtils;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.pipeline.VertexAttribute;

public class SideAttribute extends VertexAttribute<int[]>
{
    public static final AttributeKey<int[]> attributeKey;
    private int[] sideRef;
    
    @Override
    public int[] newArray(final int length) {
        return new int[length];
    }
    
    @Override
    public String getAttribName() {
        return "sideAttrib";
    }
    
    @Override
    public boolean load(final CCRenderState state) {
        this.sideRef = state.model.getAttributes(SideAttribute.attributeKey);
        if (state.model.hasAttribute(SideAttribute.attributeKey)) {
            return this.sideRef != null;
        }
        state.pipeline.addDependency(state.normalAttrib);
        return true;
    }
    
    @Override
    public void operate(final CCRenderState state) {
        if (this.sideRef != null) {
            state.side = this.sideRef[state.vertexIndex];
        }
        else {
            state.side = VectorUtils.findSide(state.normal);
        }
    }
    
    static {
        attributeKey = new AttributeKey<int[]>() {
            @Override
            public int[] newArray(final int length) {
                return new int[length];
            }
        };
    }
}
