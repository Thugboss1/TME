// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.symbols;

import stanhebben.zenscript.util.MethodOutput;
import java.util.Locale;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.expression.Expression;

public class SymbolCaptured implements IZenSymbol
{
    private final String fieldName;
    private final String lambdaClassName;
    private final Expression evaluated;
    
    public SymbolCaptured(final Expression original, final String fieldName, final String clsName) {
        this.evaluated = original;
        this.fieldName = fieldName;
        this.lambdaClassName = clsName;
    }
    
    public ZenType getType() {
        return this.evaluated.getType();
    }
    
    @Override
    public IPartialExpression instance(final ZenPosition position) {
        return new Expression(position) {
            @Override
            public void compile(final boolean result, final IEnvironmentMethod environment) {
                if (!result) {
                    return;
                }
                final MethodOutput output = environment.getOutput();
                if (SymbolCaptured.this.lambdaClassName == null || SymbolCaptured.this.fieldName == null || SymbolCaptured.this.evaluated == null) {
                    throw new IllegalStateException(String.format(Locale.ENGLISH, "Captured variable with name %s in class %s and evaluated obj %s has at least one null info", SymbolCaptured.this.fieldName, SymbolCaptured.this.lambdaClassName, SymbolCaptured.this.evaluated));
                }
                output.loadObject(0);
                output.getField(SymbolCaptured.this.lambdaClassName, SymbolCaptured.this.fieldName, this.getType().toASMType().getDescriptor());
            }
            
            @Override
            public ZenType getType() {
                return SymbolCaptured.this.getType();
            }
        };
    }
    
    public Expression getEvaluated() {
        return this.evaluated;
    }
    
    public String getFieldName() {
        return this.fieldName;
    }
}
