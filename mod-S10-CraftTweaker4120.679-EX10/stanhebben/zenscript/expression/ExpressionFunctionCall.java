// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import java.util.Iterator;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.util.Pair;
import java.util.List;
import stanhebben.zenscript.type.ZenType;

public class ExpressionFunctionCall extends Expression
{
    private final Expression[] values;
    private final ZenType returnType;
    private final Expression receiver;
    private final String className;
    private final String descriptor;
    private final List<Pair<ZenType, ParsedExpression>> filledDefaultValues;
    
    public ExpressionFunctionCall(final ZenPosition position, final Expression[] values, final List<Pair<ZenType, ParsedExpression>> filledDefaultValues, final ZenType returnType, final Expression receiver, final String className, final String descriptor) {
        super(position);
        this.values = values;
        this.filledDefaultValues = filledDefaultValues;
        this.returnType = returnType;
        this.receiver = receiver;
        this.className = className;
        this.descriptor = descriptor;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.receiver.compile(true, environment);
        for (final Expression value : this.values) {
            value.compile(true, environment);
        }
        for (final Pair<ZenType, ParsedExpression> filledDefaultValue : this.filledDefaultValues) {
            filledDefaultValue.getValue().compileKey(environment, filledDefaultValue.getKey()).compile(true, environment);
        }
        environment.getOutput().invokeInterface(this.className, "accept", this.descriptor);
        if (this.returnType != ZenType.VOID && !result) {
            environment.getOutput().pop(this.returnType.isLarge());
        }
    }
    
    @Override
    public ZenType getType() {
        return this.returnType;
    }
}
