// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model.anim;

import net.optifine.expr.IExpressionFloat;

public class ModelVariableFloat implements IExpressionFloat
{
    private String name;
    private brs modelRenderer;
    private ModelVariableType enumModelVariable;
    
    public ModelVariableFloat(final String name, final brs modelRenderer, final ModelVariableType enumModelVariable) {
        this.name = name;
        this.modelRenderer = modelRenderer;
        this.enumModelVariable = enumModelVariable;
    }
    
    @Override
    public float eval() {
        return this.getValue();
    }
    
    public float getValue() {
        return this.enumModelVariable.getFloat(this.modelRenderer);
    }
    
    public void setValue(final float value) {
        this.enumModelVariable.setFloat(this.modelRenderer, value);
    }
    
    @Override
    public String toString() {
        return this.name;
    }
}
