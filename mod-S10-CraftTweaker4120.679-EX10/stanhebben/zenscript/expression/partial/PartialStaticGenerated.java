// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression.partial;

import java.util.function.Function;
import stanhebben.zenscript.symbols.SymbolZenStaticMethod;
import stanhebben.zenscript.symbols.IZenSymbol;
import java.util.Arrays;
import java.util.Iterator;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.util.Pair;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.Objects;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import java.util.List;
import stanhebben.zenscript.util.ZenPosition;

public class PartialStaticGenerated implements IPartialExpression
{
    private final ZenPosition position;
    private final String owner;
    private final String method;
    private final String signature;
    private final List<ParsedFunctionArgument> arguments;
    private final ZenType returnType;
    
    public PartialStaticGenerated(final ZenPosition position, final String owner, final String method, final String signature, final List<ParsedFunctionArgument> arguments, final ZenType returnType) {
        this.position = position;
        this.owner = owner;
        this.method = method;
        this.signature = signature;
        this.arguments = arguments;
        this.returnType = returnType;
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        environment.error(this.position, "cannot use a function as value");
        return new ExpressionInvalid(this.position);
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        environment.error(position, "cannot assign to a function");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        environment.error(position, "functions don't have members");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        final List<ParsedFunctionArgument> filledDefaultExpressions = this.arguments.subList(values.length, this.arguments.size());
        if (filledDefaultExpressions.stream().anyMatch(Objects::isNull)) {
            environment.error(position, "invalid number of arguments");
            return new ExpressionInvalid(position);
        }
        final Expression[] arguments = new Expression[values.length];
        for (int i = 0; i < values.length; ++i) {
            arguments[i] = values[i].cast(position, environment, this.arguments.get(i).getType());
        }
        final List<Pair<ZenType, ParsedExpression>> collect = new ArrayList<Pair<ZenType, ParsedExpression>>();
        for (final ParsedFunctionArgument filledDefaultExpression : filledDefaultExpressions) {
            collect.add(new Pair<ZenType, ParsedExpression>(filledDefaultExpression.getType(), filledDefaultExpression.getDefaultExpression()));
        }
        return new ExpressionCallStatic(position, environment, JavaMethod.getStatic(this.owner, this.method, this.returnType, this.getArgumentTypes()), collect, arguments);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return Arrays.copyOf(this.getArgumentTypes(), numArguments);
    }
    
    @Override
    public IZenSymbol toSymbol() {
        return new SymbolZenStaticMethod(this.owner, this.method, this.signature, this.arguments, this.returnType);
    }
    
    @Override
    public ZenType getType() {
        return this.returnType;
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        environment.error(this.position, "not a valid type");
        return ZenType.ANY;
    }
    
    private ZenType[] getArgumentTypes() {
        return this.arguments.stream().map((Function<? super Object, ?>)ParsedFunctionArgument::getType).toArray(ZenType[]::new);
    }
}
