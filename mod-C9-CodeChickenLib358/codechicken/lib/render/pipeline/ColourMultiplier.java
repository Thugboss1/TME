// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.pipeline;

import codechicken.lib.colour.ColourRGBA;
import codechicken.lib.render.CCRenderState;

public class ColourMultiplier implements IVertexOperation
{
    private static ThreadLocal<ColourMultiplier> instances;
    public static final int operationIndex;
    public int colour;
    
    public static ColourMultiplier instance(final int colour) {
        final ColourMultiplier instance = ColourMultiplier.instances.get();
        instance.colour = colour;
        return instance;
    }
    
    public ColourMultiplier(final int colour) {
        this.colour = colour;
    }
    
    @Override
    public boolean load(final CCRenderState state) {
        if (this.colour == -1) {
            return false;
        }
        state.pipeline.addDependency(state.colourAttrib);
        return true;
    }
    
    @Override
    public void operate(final CCRenderState state) {
        state.colour = ColourRGBA.multiply(state.colour, this.colour);
    }
    
    @Override
    public int operationID() {
        return ColourMultiplier.operationIndex;
    }
    
    static {
        ColourMultiplier.instances = ThreadLocal.withInitial(() -> new ColourMultiplier(-1));
        operationIndex = CCRenderState.registerOperation();
    }
}
