// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline.attribute;

import codechicken.lib.colour.ColourRGBA;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.pipeline.VertexAttribute;

public class LightingAttribute extends VertexAttribute<int[]>
{
    public static final AttributeKey<int[]> attributeKey;
    private int[] colourRef;
    
    @Override
    public int[] newArray(final int length) {
        return new int[length];
    }
    
    @Override
    public String getAttribName() {
        return "lightingAttrib";
    }
    
    @Override
    public boolean load(final CCRenderState state) {
        if (!state.computeLighting || !state.fmt.func_177346_d() || !state.model.hasAttribute(LightingAttribute.attributeKey)) {
            return false;
        }
        this.colourRef = state.model.getAttributes(LightingAttribute.attributeKey);
        if (this.colourRef != null) {
            state.pipeline.addDependency(state.colourAttrib);
            return true;
        }
        return false;
    }
    
    @Override
    public void operate(final CCRenderState state) {
        state.colour = ColourRGBA.multiply(state.colour, this.colourRef[state.vertexIndex]);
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
