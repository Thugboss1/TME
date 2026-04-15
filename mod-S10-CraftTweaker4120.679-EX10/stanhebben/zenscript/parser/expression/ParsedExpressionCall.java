// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import java.util.List;

public class ParsedExpressionCall extends ParsedExpression
{
    private final ParsedExpression receiver;
    private final List<ParsedExpression> arguments;
    
    public ParsedExpressionCall(final ZenPosition position, final ParsedExpression receiver, final List<ParsedExpression> arguments) {
        super(position);
        this.receiver = receiver;
        this.arguments = arguments;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        final IPartialExpression cReceiver = this.receiver.compile(environment, predictedType);
        final ZenType[] predictedTypes = cReceiver.predictCallTypes(this.arguments.size());
        final Expression[] cArguments = new Expression[this.arguments.size()];
        for (int i = 0; i < cArguments.length; ++i) {
            final IPartialExpression cArgument = this.arguments.get(i).compile(environment, predictedTypes[i]);
            cArguments[i] = cArgument.eval(environment);
        }
        return cReceiver.call(this.getPosition(), environment, cArguments);
    }
}
