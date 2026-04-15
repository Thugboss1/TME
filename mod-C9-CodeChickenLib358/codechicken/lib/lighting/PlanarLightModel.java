// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.lighting;

import codechicken.lib.colour.ColourRGBA;
import codechicken.lib.render.pipeline.VertexAttribute;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.pipeline.IVertexOperation;

public class PlanarLightModel implements IVertexOperation
{
    public static PlanarLightModel standardLightModel;
    public int[] colours;
    
    public PlanarLightModel(final int[] colours) {
        this.colours = colours;
    }
    
    @Override
    public boolean load(final CCRenderState state) {
        if (!state.computeLighting) {
            return false;
        }
        state.pipeline.addDependency(state.sideAttrib);
        state.pipeline.addDependency(state.colourAttrib);
        return true;
    }
    
    @Override
    public void operate(final CCRenderState state) {
        state.colour = ColourRGBA.multiply(state.colour, this.colours[state.side]);
    }
    
    @Override
    public int operationID() {
        return LightModel.operationIndex;
    }
    
    static {
        PlanarLightModel.standardLightModel = LightModel.standardLightModel.reducePlanar();
    }
}
