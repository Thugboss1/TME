// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import java.util.Iterator;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.util.ArrayUtil;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import java.util.Collections;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.Pair;
import java.util.List;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class ExpressionCallStatic extends Expression
{
    private final IJavaMethod method;
    private Expression[] arguments;
    private final IEnvironmentGlobal environmentGlobal;
    private final List<Pair<ZenType, ParsedExpression>> filledDefaultValues;
    
    public ExpressionCallStatic(final ZenPosition position, final IEnvironmentGlobal environment, final IJavaMethod method, final List<Pair<ZenType, ParsedExpression>> filledDefaultValues, final Expression... arguments) {
        super(position);
        this.method = method;
        this.environmentGlobal = environment;
        this.arguments = arguments;
        this.filledDefaultValues = filledDefaultValues;
    }
    
    public ExpressionCallStatic(final ZenPosition position, final IEnvironmentGlobal environment, final IJavaMethod method, final Expression... arguments) {
        this(position, environment, method, Collections.emptyList(), arguments);
    }
    
    @Override
    public ZenType getType() {
        return this.method.getReturnType();
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        final MethodOutput output = environment.getOutput();
        for (final Pair<ZenType, ParsedExpression> filledDefaultValue : this.filledDefaultValues) {
            this.arguments = ArrayUtil.add(this.arguments, filledDefaultValue.getValue().compileKey(environment, filledDefaultValue.getKey()));
        }
        final Expression[] rematch;
        final Expression[] rematchedArguments = rematch = JavaMethod.rematch(this.getPosition(), this.method, this.environmentGlobal, this.arguments);
        for (final Expression argument : rematch) {
            argument.compile(true, environment);
        }
        this.method.invokeStatic(output);
        if (this.method.getReturnType() != ZenType.VOID && !result) {
            output.pop(this.method.getReturnType().isLarge());
        }
    }
}
