// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline.attribute;

import codechicken.lib.colour.ColourRGBA;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.pipeline.VertexAttribute;

public class ColourAttribute extends VertexAttribute<int[]>
{
    public static final AttributeKey<int[]> attributeKey;
    private int[] colourRef;
    
    @Override
    public int[] newArray(final int length) {
        return new int[length];
    }
    
    @Override
    public String getAttribName() {
        return "colourAttrib";
    }
    
    @Override
    public boolean load(final CCRenderState state) {
        this.colourRef = state.model.getAttributes(ColourAttribute.attributeKey);
        return this.colourRef != null || !state.model.hasAttribute(ColourAttribute.attributeKey);
    }
    
    @Override
    public void operate(final CCRenderState state) {
        if (this.colourRef != null) {
            state.colour = ColourRGBA.multiply(state.baseColour, this.colourRef[state.vertexIndex]);
        }
        else {
            state.colour = state.baseColour;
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
