// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import java.util.Iterator;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.statements.Statement;
import stanhebben.zenscript.type.ZenTypeAny;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.ExpressionFloat;
import stanhebben.zenscript.type.ZenTypeFloat;
import stanhebben.zenscript.type.ZenTypeDouble;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.expression.ExpressionInt;
import stanhebben.zenscript.type.ZenTypeInt;
import stanhebben.zenscript.type.ZenType;
import java.util.List;
import java.util.ArrayList;
import stanhebben.zenscript.util.StringUtil;
import stanhebben.zenscript.parser.ParseException;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.parser.Token;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.ZenTokener;
import stanhebben.zenscript.util.ZenPosition;

public abstract class ParsedExpression
{
    private final ZenPosition position;
    
    public ParsedExpression(final ZenPosition position) {
        this.position = position;
    }
    
    public static ParsedExpression read(final ZenTokener parser, final IEnvironmentGlobal environment) {
        return readAssignExpression(parser, environment);
    }
    
    private static ParsedExpression readAssignExpression(final ZenTokener parser, final IEnvironmentGlobal environment) {
        final Token token = parser.peek();
        if (token == null) {
            final ZenPosition position = new ZenPosition(parser.getFile(), parser.getLine(), parser.getLineOffset(), parser.getFile().getFileName());
            environment.error(position, "unexpected end of file; expression expected");
            return new ParsedExpressionInvalid(position);
        }
        final ZenPosition position = token.getPosition();
        final ParsedExpression left = readConditionalExpression(position, parser, environment);
        if (parser.peek() == null) {
            final ZenPosition position2 = new ZenPosition(parser.getFile(), parser.getLine(), parser.getLineOffset(), parser.getFile().getFileName());
            environment.error(position2, "unexpected end of file - ; expected");
            return new ParsedExpressionInvalid(position2);
        }
        switch (parser.peek().getType()) {
            case 39: {
                parser.next();
                return new ParsedExpressionAssign(position, left, readAssignExpression(parser, environment));
            }
            case 12: {
                parser.next();
                return new ParsedExpressionOpAssign(position, left, readAssignExpression(parser, environment), OperatorType.ADD);
            }
            case 14: {
                parser.next();
                return new ParsedExpressionOpAssign(position, left, readAssignExpression(parser, environment), OperatorType.SUB);
            }
            case 45: {
                parser.next();
                return new ParsedExpressionOpAssign(position, left, readAssignExpression(parser, environment), OperatorType.CAT);
            }
            case 16: {
                parser.next();
                return new ParsedExpressionOpAssign(position, left, readAssignExpression(parser, environment), OperatorType.MUL);
            }
            case 18: {
                parser.next();
                return new ParsedExpressionOpAssign(position, left, readAssignExpression(parser, environment), OperatorType.DIV);
            }
            case 20: {
                parser.next();
                return new ParsedExpressionOpAssign(position, left, readAssignExpression(parser, environment), OperatorType.MOD);
            }
            case 22: {
                parser.next();
                return new ParsedExpressionOpAssign(position, left, readAssignExpression(parser, environment), OperatorType.OR);
            }
            case 24: {
                parser.next();
                return new ParsedExpressionOpAssign(position, left, readAssignExpression(parser, environment), OperatorType.AND);
            }
            case 26: {
                parser.next();
                return new ParsedExpressionOpAssign(position, left, readAssignExpression(parser, environment), OperatorType.XOR);
            }
            default: {
                return left;
            }
        }
    }
    
    private static ParsedExpression readConditionalExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        final ParsedExpression left = readOrOrExpression(position, parser, environment);
        if (parser.optional(28) != null) {
            final ParsedExpression onIf = readOrOrExpression(parser.peek().getPosition(), parser, environment);
            parser.required(29, ": expected");
            final ParsedExpression onElse = readConditionalExpression(parser.peek().getPosition(), parser, environment);
            return new ParsedExpressionConditional(position, left, onIf, onElse);
        }
        return left;
    }
    
    private static ParsedExpression readOrOrExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        ParsedExpression left = readAndAndExpression(position, parser, environment);
        while (parser.optional(40) != null) {
            final ParsedExpression right = readAndAndExpression(parser.peek().getPosition(), parser, environment);
            left = new ParsedExpressionOrOr(position, left, right);
        }
        return left;
    }
    
    private static ParsedExpression readAndAndExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        ParsedExpression left = readOrExpression(position, parser, environment);
        while (parser.optional(41) != null) {
            final ParsedExpression right = readOrExpression(parser.peek().getPosition(), parser, environment);
            left = new ParsedExpressionAndAnd(position, left, right);
        }
        return left;
    }
    
    private static ParsedExpression readOrExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        ParsedExpression left = readXorExpression(position, parser, environment);
        while (parser.optional(23) != null) {
            final ParsedExpression right = readXorExpression(parser.peek().getPosition(), parser, environment);
            left = new ParsedExpressionBinary(position, left, right, OperatorType.OR);
        }
        return left;
    }
    
    private static ParsedExpression readXorExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        ParsedExpression left = readAndExpression(position, parser, environment);
        while (parser.optional(27) != null) {
            final ParsedExpression right = readAndExpression(parser.peek().getPosition(), parser, environment);
            left = new ParsedExpressionBinary(position, left, right, OperatorType.XOR);
        }
        return left;
    }
    
    private static ParsedExpression readAndExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        ParsedExpression left = readCompareExpression(position, parser, environment);
        while (parser.optional(25) != null) {
            final ParsedExpression right = readCompareExpression(parser.peek().getPosition(), parser, environment);
            left = new ParsedExpressionBinary(position, left, right, OperatorType.AND);
        }
        return left;
    }
    
    private static ParsedExpression readCompareExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        final ParsedExpression left = readAddExpression(position, parser, environment);
        switch ((parser.peek() == null) ? -1 : parser.peek().getType()) {
            case 38: {
                parser.next();
                final ParsedExpression right = readAddExpression(parser.peek().getPosition(), parser, environment);
                return new ParsedExpressionCompare(position, left, right, CompareType.EQ);
            }
            case 42: {
                parser.next();
                final ParsedExpression right = readAddExpression(parser.peek().getPosition(), parser, environment);
                return new ParsedExpressionCompare(position, left, right, CompareType.NE);
            }
            case 35: {
                parser.next();
                final ParsedExpression right = readAddExpression(parser.peek().getPosition(), parser, environment);
                return new ParsedExpressionCompare(position, left, right, CompareType.LT);
            }
            case 34: {
                parser.next();
                final ParsedExpression right = readAddExpression(parser.peek().getPosition(), parser, environment);
                return new ParsedExpressionCompare(position, left, right, CompareType.LE);
            }
            case 37: {
                parser.next();
                final ParsedExpression right = readAddExpression(parser.peek().getPosition(), parser, environment);
                return new ParsedExpressionCompare(position, left, right, CompareType.GT);
            }
            case 36: {
                parser.next();
                final ParsedExpression right = readAddExpression(parser.peek().getPosition(), parser, environment);
                return new ParsedExpressionCompare(position, left, right, CompareType.GE);
            }
            case 109: {
                parser.next();
                final ParsedExpression right = readAddExpression(parser.peek().getPosition(), parser, environment);
                return new ParsedExpressionBinary(position, left, right, OperatorType.CONTAINS);
            }
            default: {
                return left;
            }
        }
    }
    
    private static ParsedExpression readAddExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        ParsedExpression left = readMulExpression(position, parser, environment);
        while (true) {
            if (parser.optional(13) != null) {
                final ParsedExpression right = readMulExpression(parser.peek().getPosition(), parser, environment);
                left = new ParsedExpressionBinary(position, left, right, OperatorType.ADD);
            }
            else if (parser.optional(15) != null) {
                final ParsedExpression right = readMulExpression(parser.peek().getPosition(), parser, environment);
                left = new ParsedExpressionBinary(position, left, right, OperatorType.SUB);
            }
            else {
                if (parser.optional(32) == null) {
                    break;
                }
                final ParsedExpression right = readMulExpression(parser.peek().getPosition(), parser, environment);
                left = new ParsedExpressionBinary(position, left, right, OperatorType.CAT);
            }
        }
        return left;
    }
    
    private static ParsedExpression readMulExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        ParsedExpression left = readUnaryExpression(position, parser, environment);
        while (true) {
            if (parser.optional(17) != null) {
                final ParsedExpression right = readUnaryExpression(parser.peek().getPosition(), parser, environment);
                left = new ParsedExpressionBinary(position, left, right, OperatorType.MUL);
            }
            else if (parser.optional(19) != null) {
                final ParsedExpression right = readUnaryExpression(parser.peek().getPosition(), parser, environment);
                left = new ParsedExpressionBinary(position, left, right, OperatorType.DIV);
            }
            else {
                if (parser.optional(21) == null) {
                    break;
                }
                final ParsedExpression right = readUnaryExpression(parser.peek().getPosition(), parser, environment);
                left = new ParsedExpressionBinary(position, left, right, OperatorType.MOD);
            }
        }
        return left;
    }
    
    private static ParsedExpression readUnaryExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        switch (parser.peek().getType()) {
            case 43: {
                parser.next();
                return new ParsedExpressionUnary(position, readUnaryExpression(parser.peek().getPosition(), parser, environment), OperatorType.NOT);
            }
            case 15: {
                parser.next();
                return new ParsedExpressionUnary(position, readUnaryExpression(parser.peek().getPosition(), parser, environment), OperatorType.NEG);
            }
            default: {
                return readPostfixExpression(position, parser, environment);
            }
        }
    }
    
    private static ParsedExpression readPostfixExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        ParsedExpression base = readPrimaryExpression(position, parser, environment);
        while (true) {
            final Token next = parser.peek();
            if (next == null) {
                break;
            }
            if (parser.optional(10) != null) {
                final Token indexString = parser.optional(1, 121, 107);
                if (indexString != null) {
                    base = new ParsedExpressionMember(position, base, indexString.getValue());
                }
                else {
                    final Token indexString2 = parser.optional(4);
                    if (indexString2 == null) {
                        final Token last = parser.next();
                        throw new ParseException(last, "Invalid expression, last token: " + last.getValue());
                    }
                    base = new ParsedExpressionMember(position, base, StringUtil.unescapeString(indexString2.getValue()));
                }
            }
            else {
                if (next.getType() == 9 || (next.getType() == 1 && next.getValue().equals("to"))) {
                    parser.next();
                    final ParsedExpression to = readAssignExpression(parser, environment);
                    return new ParsedExpressionBinary(position, base, to, OperatorType.RANGE);
                }
                if (parser.optional(7) != null) {
                    final ParsedExpression index = readAssignExpression(parser, environment);
                    parser.required(8, "] expected");
                    if (parser.optional(39) != null) {
                        final ParsedExpression newVal = readAssignExpression(parser, environment);
                        base = new ParsedExpressionIndexSet(position, base, index, newVal);
                    }
                    else {
                        base = new ParsedExpressionIndex(position, base, index);
                    }
                }
                else if (parser.optional(30) != null) {
                    final ArrayList<ParsedExpression> arguments = new ArrayList<ParsedExpression>();
                    if (parser.optional(31) == null) {
                        arguments.add(readAssignExpression(parser, environment));
                        while (parser.optional(11) != null) {
                            arguments.add(readAssignExpression(parser, environment));
                        }
                        parser.required(31, ") expected");
                    }
                    base = new ParsedExpressionCall(position, base, arguments);
                }
                else if (parser.optional(120) != null) {
                    final ZenType type = ZenType.read(parser, environment);
                    base = new ParsedExpressionCast(position, base, type);
                }
                else {
                    if (parser.optional(668) == null) {
                        break;
                    }
                    final ZenType type = ZenType.read(parser, environment);
                    base = new ParsedExpressionInstanceOf(position, base, type);
                }
            }
        }
        return base;
    }
    
    private static ParsedExpression readPrimaryExpression(final ZenPosition position, final ZenTokener parser, final IEnvironmentGlobal environment) {
        switch (parser.peek().getType()) {
            case 2: {
                final long l = Long.decode(parser.next().getValue());
                return new ParsedExpressionValue(position, new ExpressionInt(position, l, (Long.bitCount(l) > 32) ? ZenType.LONG : ZenTypeInt.INSTANCE));
            }
            case 3: {
                String value = parser.next().getValue();
                ZenType zenType = ZenTypeDouble.INSTANCE;
                if (value.endsWith("f") || value.endsWith("F")) {
                    zenType = ZenTypeFloat.INSTANCE;
                    value = value.substring(0, value.length() - 1);
                }
                return new ParsedExpressionValue(position, new ExpressionFloat(position, Double.parseDouble(value), zenType));
            }
            case 4: {
                return new ParsedExpressionValue(position, new ExpressionString(position, StringUtil.unescapeString(parser.next().getValue())));
            }
            case 1: {
                return new ParsedExpressionVariable(position, parser.next().getValue());
            }
            case 108: {
                parser.next();
                parser.required(30, "( expected");
                final List<ParsedFunctionArgument> arguments = new ArrayList<ParsedFunctionArgument>();
                if (parser.optional(31) == null) {
                    do {
                        final String name = parser.required(1, "identifier expected").getValue();
                        ZenType type = ZenTypeAny.INSTANCE;
                        ParsedExpression defaultExpression = null;
                        if (parser.optional(120) != null) {
                            type = ZenType.read(parser, environment);
                        }
                        if (parser.optional(39) != null) {
                            defaultExpression = read(parser, environment);
                        }
                        arguments.add(new ParsedFunctionArgument(name, type, defaultExpression));
                    } while (parser.optional(11) != null);
                    parser.required(31, ") expected");
                }
                ZenType returnType = ZenTypeAny.INSTANCE;
                if (parser.optional(120) != null) {
                    returnType = ZenType.read(parser, environment);
                }
                parser.required(5, "{ expected");
                final List<Statement> statements = new ArrayList<Statement>();
                if (parser.optional(6) == null) {
                    while (parser.optional(6) == null) {
                        statements.add(Statement.read(parser, environment, returnType));
                    }
                }
                return new ParsedExpressionFunction(position, returnType, arguments, statements);
            }
            case 35: {
                final Token start = parser.next();
                final List<Token> tokens = new ArrayList<Token>();
                for (Token next = parser.next(); next.getType() != 37; next = parser.next()) {
                    tokens.add(next);
                }
                final IZenSymbol resolved = parser.getEnvironment().getBracketed(environment, tokens);
                if (resolved == null) {
                    final StringBuilder builder = new StringBuilder();
                    builder.append('<');
                    Token last = null;
                    for (final Token token : tokens) {
                        if (last != null) {
                            builder.append(' ');
                        }
                        builder.append(token.getValue());
                        last = token;
                    }
                    builder.append('>');
                    if (!parser.ignoreBracketErrors) {
                        parser.getEnvironment().getErrorLogger().error(start.getPosition(), "Could not resolve " + builder.toString());
                    }
                    else {
                        parser.getEnvironment().getErrorLogger().info(start.getPosition(), "Could not resolve " + builder.toString());
                    }
                    return new ParsedExpressionInvalid(start.getPosition());
                }
                return new ParsedExpressionValue(start.getPosition(), parser.getEnvironment().getBracketed(environment, tokens).instance(start.getPosition()));
            }
            case 7: {
                parser.next();
                final List<ParsedExpression> contents = new ArrayList<ParsedExpression>();
                if (parser.optional(8) == null) {
                    while (parser.optional(8) == null) {
                        contents.add(readAssignExpression(parser, environment));
                        if (parser.optional(11) == null) {
                            parser.required(8, "] or , expected");
                            break;
                        }
                    }
                }
                return new ParsedExpressionArray(position, contents);
            }
            case 5: {
                parser.next();
                final List<ParsedExpression> keys = new ArrayList<ParsedExpression>();
                final List<ParsedExpression> values = new ArrayList<ParsedExpression>();
                if (parser.optional(6) == null) {
                    while (parser.optional(6) == null) {
                        keys.add(readAssignExpression(parser, environment));
                        parser.required(29, ": expected");
                        values.add(readAssignExpression(parser, environment));
                        if (parser.optional(11) == null) {
                            parser.required(6, "} or , expected");
                            break;
                        }
                    }
                }
                return new ParsedExpressionMap(position, keys, values);
            }
            case 141: {
                parser.next();
                return new ParsedExpressionBool(position, true);
            }
            case 142: {
                parser.next();
                return new ParsedExpressionBool(position, false);
            }
            case 140: {
                parser.next();
                return new ParsedExpressionNull(position);
            }
            case 30: {
                parser.next();
                final ParsedExpression result = readAssignExpression(parser, environment);
                parser.required(31, ") expected");
                return result;
            }
            default: {
                final Token last2 = parser.next();
                throw new ParseException(last2, "Invalid expression, last token: " + last2.getValue());
            }
        }
    }
    
    public ZenPosition getPosition() {
        return this.position;
    }
    
    public abstract IPartialExpression compile(final IEnvironmentMethod p0, final ZenType p1);
    
    public Expression compileKey(final IEnvironmentMethod environment, final ZenType predictedType) {
        return this.compile(environment, predictedType).eval(environment);
    }
}
