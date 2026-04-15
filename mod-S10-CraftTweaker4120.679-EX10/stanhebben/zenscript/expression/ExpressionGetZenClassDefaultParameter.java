// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.definitions.zenclasses.ParsedZenClassMethod;

public class ExpressionGetZenClassDefaultParameter extends Expression
{
    private final ParsedZenClassMethod.ZenClassMethod method;
    private final int parameterNumber;
    
    public ExpressionGetZenClassDefaultParameter(final ZenPosition position, final ParsedZenClassMethod.ZenClassMethod method, final int parameterNumber) {
        super(position);
        this.method = method;
        this.parameterNumber = parameterNumber;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        if (result) {
            final MethodOutput output = environment.getOutput();
            output.getStaticField(this.method.getOwner(), this.method.getFunction().getDefaultParameterFieldName(this.parameterNumber), this.getType().toASMType().getDescriptor());
        }
    }
    
    @Override
    public ZenType getType() {
        return this.method.getParameterTypes()[this.parameterNumber];
    }
}
