// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.definitions.zenclasses;

import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.symbols.SymbolArgument;
import stanhebben.zenscript.type.ZenTypeZenClass;
import java.util.stream.IntStream;
import stanhebben.zenscript.expression.Expression;
import java.util.Iterator;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.compiler.EnvironmentMethod;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.util.ZenPosition;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.compiler.IEnvironmentClass;
import java.util.ArrayList;
import java.util.LinkedList;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.ZenTokener;
import stanhebben.zenscript.statements.Statement;
import java.util.List;
import stanhebben.zenscript.type.ZenType;

public class ParsedClassConstructor
{
    final ZenType[] types;
    private final String[] names;
    private final List<Statement> statements;
    
    private ParsedClassConstructor(final List<ZenType> types, final List<String> names, final List<Statement> statements) {
        this.types = types.toArray(new ZenType[types.size()]);
        this.names = names.toArray(new String[names.size()]);
        this.statements = statements;
    }
    
    static ParsedClassConstructor parse(final ZenTokener parser, final IEnvironmentGlobal environment) {
        parser.required(30, "( Needed");
        final List<ZenType> types = new LinkedList<ZenType>();
        final List<String> names = new LinkedList<String>();
        while (parser.optional(31) == null) {
            final String name = parser.required(1, "Parameter identifier required").getValue();
            ZenType type = ZenType.ANY;
            if (parser.optional(120) != null) {
                type = ZenType.read(parser, environment);
            }
            if (names.contains(name)) {
                environment.error("Constructor parameter already present: " + name);
            }
            types.add(type);
            names.add(name);
            parser.optional(11);
        }
        parser.required(5, "{ required");
        final List<Statement> statements = new ArrayList<Statement>();
        while (parser.optional(6) == null) {
            statements.add(Statement.read(parser, environment, null));
        }
        return new ParsedClassConstructor(types, names, statements);
    }
    
    public String getDescription() {
        final StringBuilder builder = new StringBuilder("(");
        for (final ZenType type : this.types) {
            builder.append(type.toASMType().getDescriptor());
        }
        return builder.append(")V").toString();
    }
    
    public void writeAll(final IEnvironmentClass environmentNewClass, final ClassVisitor newClass, final List<ParsedZenClassField> nonStatics, final String className, final ZenPosition position) {
        final MethodOutput init = new MethodOutput(newClass, 1, "<init>", this.getDescription(), null, null);
        final EnvironmentMethod initEnvironment = new EnvironmentMethod(init, environmentNewClass);
        init.start();
        init.loadObject(0);
        init.invokeSpecial(ZenTypeUtil.internal(Object.class), "<init>", "()V");
        for (final ParsedZenClassField nonStatic : nonStatics) {
            if (!nonStatic.hasInitializer()) {
                continue;
            }
            init.loadObject(0);
            final Expression expression = nonStatic.initializer.compile(initEnvironment, nonStatic.type).eval(environmentNewClass);
            if (nonStatic.type == ZenType.ANY) {
                nonStatic.type = expression.getType();
            }
            expression.compile(true, initEnvironment);
            init.putField(className, nonStatic.name, nonStatic.type.toASMType().getDescriptor());
        }
        final EnvironmentMethod environmentMethod = new EnvironmentMethod(init, environmentNewClass);
        this.injectParameters(environmentMethod, position);
        this.writeConstructor(environmentMethod);
        init.ret();
        init.end();
    }
    
    public void writeConstructor(final IEnvironmentMethod environmentMethod) {
        for (final Statement statement : this.statements) {
            statement.compile(environmentMethod);
        }
    }
    
    public boolean canAccept(final Expression[] arguments, final IEnvironmentGlobal environment) {
        return arguments.length == this.types.length && IntStream.range(0, arguments.length).allMatch(i -> arguments[i].getType().canCastImplicit(this.types[i], environment));
    }
    
    public Expression call(final ZenPosition position, final Expression[] arguments, final ZenTypeZenClass type) {
        if (arguments.length != this.types.length) {
            throw new IllegalArgumentException(String.format("Expected %d arguments, received %d", this.types.length, arguments.length));
        }
        return new ExpressionCallConstructor(position, type, arguments);
    }
    
    public void injectParameters(final IEnvironmentMethod environmentMethod, final ZenPosition position) {
        int i = 0;
        int j = 0;
        while (i < this.types.length) {
            environmentMethod.putValue(this.names[i], new SymbolArgument(i + 1 + j, this.types[i]), position);
            if (this.types[i].isLarge()) {
                ++j;
            }
            ++i;
        }
    }
    
    private final class ExpressionCallConstructor extends Expression
    {
        private final ZenTypeZenClass type;
        private final Expression[] arguments;
        
        ExpressionCallConstructor(final ZenPosition position, final ZenTypeZenClass type, final Expression[] arguments) {
            super(position);
            this.type = type;
            this.arguments = arguments;
        }
        
        @Override
        public void compile(final boolean result, final IEnvironmentMethod environment) {
            final MethodOutput output = environment.getOutput();
            output.newObject(this.type.getName());
            output.dup();
            for (int i = 0; i < this.arguments.length; ++i) {
                final Expression ex = this.arguments[i];
                ex.cast(ex.getPosition(), environment, ParsedClassConstructor.this.types[i]).compile(true, environment);
            }
            output.invokeSpecial(this.type.getName(), "<init>", ParsedClassConstructor.this.getDescription());
        }
        
        @Override
        public ZenType getType() {
            return this.type;
        }
    }
}
