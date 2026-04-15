// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline.attribute;

import codechicken.lib.vec.Transformation;
import net.minecraft.util.math.Vec3i;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.vec.Vector3;
import codechicken.lib.lighting.LC;
import codechicken.lib.render.pipeline.VertexAttribute;

public class LightCoordAttribute extends VertexAttribute<LC[]>
{
    public static final AttributeKey<LC[]> attributeKey;
    private LC[] lcRef;
    private Vector3 vec;
    private Vector3 pos;
    
    public LightCoordAttribute() {
        this.vec = new Vector3();
        this.pos = new Vector3();
    }
    
    @Override
    public LC[] newArray(final int length) {
        return new LC[length];
    }
    
    @Override
    public String getAttribName() {
        return "lightCoordAttrib";
    }
    
    @Override
    public boolean load(final CCRenderState state) {
        this.lcRef = state.model.getAttributes(LightCoordAttribute.attributeKey);
        if (state.model.hasAttribute(LightCoordAttribute.attributeKey)) {
            return this.lcRef != null;
        }
        this.pos.set((Vec3i)state.lightMatrix.pos);
        state.pipeline.addDependency(state.sideAttrib);
        state.pipeline.addRequirement(Transformation.operationIndex);
        return true;
    }
    
    @Override
    public void operate(final CCRenderState state) {
        if (this.lcRef != null) {
            state.lc.set(this.lcRef[state.vertexIndex]);
        }
        else {
            state.lc.compute(this.vec.set(state.vert.vec).subtract(this.pos), state.side);
        }
    }
    
    static {
        attributeKey = new AttributeKey<LC[]>() {
            @Override
            public LC[] newArray(final int length) {
                return new LC[length];
            }
        };
    }
}
