// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.definitions.zenclasses;

import java.util.stream.IntStream;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.statements.StatementReturn;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.symbols.SymbolArgument;
import stanhebben.zenscript.compiler.EnvironmentMethod;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.compiler.IEnvironmentClass;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.type.natives.ZenNativeMember;
import java.util.List;
import stanhebben.zenscript.parser.Token;
import stanhebben.zenscript.statements.Statement;
import stanhebben.zenscript.parser.ParseException;
import stanhebben.zenscript.parser.expression.ParsedExpressionVariable;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.type.ZenTypeAny;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import java.util.ArrayList;
import stanhebben.zenscript.compiler.EnvironmentScript;
import stanhebben.zenscript.ZenTokener;
import stanhebben.zenscript.definitions.ParsedFunction;

public class ParsedZenClassMethod
{
    final ParsedFunction method;
    final String className;
    
    public ParsedZenClassMethod(final ParsedFunction parse, final String className) {
        this.method = parse;
        this.className = className;
    }
    
    public static ParsedZenClassMethod parse(final ZenTokener parser, final EnvironmentScript classEnvironment, final String className) {
        final Token tName = parser.required(1, "identifier expected");
        parser.required(30, "( expected");
        final List<ParsedFunctionArgument> arguments = new ArrayList<ParsedFunctionArgument>();
        if (parser.optional(31) == null) {
            final Token argName = parser.required(1, "identifier expected");
            ZenType type = ZenTypeAny.INSTANCE;
            ParsedExpression expression = null;
            boolean hasDefaultArgument = false;
            if (parser.optional(120) != null) {
                type = ZenType.read(parser, classEnvironment);
            }
            if (parser.optional(39) != null) {
                expression = ParsedExpression.read(parser, classEnvironment);
                if (expression instanceof ParsedExpressionVariable) {
                    throw new ParseException(parser.getFile(), parser.getLine(), parser.getLineOffset(), "Variables are not allowed in default arguments");
                }
                hasDefaultArgument = true;
            }
            arguments.add(new ParsedFunctionArgument(argName.getValue(), type, expression));
            while (parser.optional(11) != null) {
                final Token argName2 = parser.required(1, "identifier expected");
                ZenType type2 = ZenTypeAny.INSTANCE;
                ParsedExpression expression2 = null;
                if (parser.optional(120) != null) {
                    type2 = ZenType.read(parser, classEnvironment);
                }
                if (parser.optional(39) != null) {
                    expression2 = ParsedExpression.read(parser, classEnvironment);
                    if (expression2 instanceof ParsedExpressionVariable) {
                        throw new ParseException(parser.getFile(), parser.getLine(), parser.getLineOffset(), "Variables are not allowed in default arguments");
                    }
                    hasDefaultArgument = true;
                }
                else if (hasDefaultArgument) {
                    throw new ParseException(parser.getFile(), parser.getLine(), parser.getLineOffset(), "Parameter " + argName2.getValue() + " requires a default argument");
                }
                arguments.add(new ParsedFunctionArgument(argName2.getValue(), type2, expression2));
            }
            parser.required(31, ") expected");
        }
        ZenType type3 = ZenTypeAny.INSTANCE;
        if (parser.optional(120) != null) {
            type3 = ZenType.read(parser, classEnvironment);
        }
        parser.required(5, "{ expected");
        Statement[] statements;
        if (parser.optional(6) != null) {
            statements = new Statement[0];
        }
        else {
            final ArrayList<Statement> statementsAL = new ArrayList<Statement>();
            while (parser.optional(6) == null) {
                statementsAL.add(Statement.read(parser, classEnvironment, type3));
            }
            statements = statementsAL.toArray(new Statement[statementsAL.size()]);
        }
        return new ParsedZenClassMethod(new ParsedFunction(tName.getPosition(), tName.getValue(), arguments, type3, statements), className);
    }
    
    public void addToMember(final ZenNativeMember zenNativeMember) {
        zenNativeMember.addMethod(new ZenClassMethod());
    }
    
    public void writeAll(final ClassVisitor newClass, final IEnvironmentClass environmentNewClass) {
        final String description = this.method.getSignature();
        final MethodOutput methodOutput = new MethodOutput(newClass, 1, this.method.getName(), description, null, null);
        final IEnvironmentMethod methodEnvironment = new EnvironmentMethod(methodOutput, environmentNewClass);
        final List<ParsedFunctionArgument> arguments = this.method.getArguments();
        int i = 0;
        int j = 0;
        while (i < arguments.size()) {
            final ParsedFunctionArgument argument = arguments.get(i);
            methodEnvironment.putValue(argument.getName(), new SymbolArgument(++i + j, argument.getType()), this.method.getPosition());
            if (argument.getType().isLarge()) {
                ++j;
            }
        }
        methodOutput.start();
        final Statement[] statements2;
        final Statement[] statements = statements2 = this.method.getStatements();
        for (final Statement statement : statements2) {
            statement.compile(methodEnvironment);
        }
        if (this.method.getReturnType() != ZenType.VOID) {
            if (statements.length != 0 && statements[statements.length - 1] instanceof StatementReturn) {
                if (((StatementReturn)statements[statements.length - 1]).getExpression() != null) {
                    this.method.getReturnType().defaultValue(this.method.getPosition()).compile(true, methodEnvironment);
                    methodOutput.returnType(this.method.getReturnType().toASMType());
                }
            }
            else {
                this.method.getReturnType().defaultValue(this.method.getPosition()).compile(true, methodEnvironment);
                methodOutput.returnType(this.method.getReturnType().toASMType());
            }
        }
        else if (statements.length == 0 || !(statements[statements.length - 1] instanceof StatementReturn)) {
            methodOutput.ret();
        }
        methodOutput.end();
    }
    
    public class ZenClassMethod implements IJavaMethod
    {
        @Override
        public boolean isStatic() {
            return false;
        }
        
        @Override
        public boolean accepts(final int numArguments) {
            final int defaultArguments = ParsedZenClassMethod.this.method.countDefaultArguments();
            if (defaultArguments == 0) {
                return ParsedZenClassMethod.this.method.getArgumentTypes().length == numArguments;
            }
            return numArguments + defaultArguments >= ParsedZenClassMethod.this.method.getArgumentTypes().length;
        }
        
        @Override
        public boolean accepts(final IEnvironmentGlobal environment, final Expression... arguments) {
            return this.accepts(arguments.length) && IntStream.range(0, arguments.length).allMatch(i -> arguments[i].getType().canCastImplicit(ParsedZenClassMethod.this.method.getArgumentTypes()[i], environment));
        }
        
        @Override
        public int getPriority(final IEnvironmentGlobal environment, final Expression... arguments) {
            return this.matchesExact(arguments) ? 3 : (this.accepts(environment, arguments) ? 1 : -1);
        }
        
        private boolean matchesExact(final Expression... arguments) {
            if (!this.accepts(arguments.length)) {
                return false;
            }
            for (int i = 0; i < arguments.length; ++i) {
                if (arguments[i].getType().toJavaClass() != ParsedZenClassMethod.this.method.getArgumentTypes()[i].toJavaClass()) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public void invokeVirtual(final MethodOutput output) {
            output.invokeVirtual(ParsedZenClassMethod.this.className, ParsedZenClassMethod.this.method.getName(), ParsedZenClassMethod.this.method.getSignature());
        }
        
        @Override
        public void invokeStatic(final MethodOutput output) {
            throw new UnsupportedOperationException("Cannot statically invoke a virtual method");
        }
        
        @Override
        public ZenType[] getParameterTypes() {
            return ParsedZenClassMethod.this.method.getArgumentTypes();
        }
        
        @Override
        public ZenType getReturnType() {
            return ParsedZenClassMethod.this.method.getReturnType();
        }
        
        @Override
        public boolean isVarargs() {
            return false;
        }
        
        @Override
        public String getErrorDescription() {
            final StringBuilder builder = new StringBuilder(ParsedZenClassMethod.this.method.getName()).append("(");
            for (final ZenType zenType : ParsedZenClassMethod.this.method.getArgumentTypes()) {
                builder.append(zenType.toString()).append(", ");
            }
            final int length = builder.length();
            builder.delete(length - 2, length);
            return builder.append(")").toString();
        }
        
        public String getOwner() {
            return ParsedZenClassMethod.this.className;
        }
        
        public ParsedFunction getFunction() {
            return ParsedZenClassMethod.this.method;
        }
    }
}
