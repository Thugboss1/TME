// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import java.util.List;
import stanhebben.zenscript.type.ZenTypeFunction;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import java.util.ArrayList;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.type.natives.JavaMethod;

@Deprecated
public class ExpressionJavaMethodStatic extends Expression
{
    private final JavaMethod method;
    private final ZenType type;
    
    public ExpressionJavaMethodStatic(final ZenPosition position, final JavaMethod method, final IEnvironmentGlobal environment) {
        super(position);
        this.method = method;
        final List<ParsedFunctionArgument> arguments = new ArrayList<ParsedFunctionArgument>();
        for (int i = 0; i < method.getParameterTypes().length; ++i) {
            arguments.add(new ParsedFunctionArgument("p" + i, environment.getType(method.getMethod().getGenericParameterTypes()[i])));
        }
        this.type = new ZenTypeFunction(environment.getType(method.getMethod().getGenericReturnType()), arguments);
    }
    
    @Override
    public ZenType getType() {
        return this.type;
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
    }
}
