// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.statements;

import java.util.Collections;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.parser.Token;
import stanhebben.zenscript.parser.expression.ParsedExpression;
import java.util.List;
import java.util.ArrayList;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.ZenTokener;
import stanhebben.zenscript.util.ZenPosition;

public abstract class Statement
{
    private final ZenPosition position;
    
    public Statement(final ZenPosition position) {
        this.position = position;
    }
    
    public static Statement read(final ZenTokener parser, final IEnvironmentGlobal environment, final ZenType returnType) {
        final Token next = parser.peek();
        switch (next.getType()) {
            case 5: {
                final Token t = parser.next();
                final ArrayList<Statement> statements = new ArrayList<Statement>();
                while (parser.optional(6) == null) {
                    statements.add(read(parser, environment, returnType));
                }
                return new StatementBlock(t.getPosition(), statements);
            }
            case 125: {
                parser.next();
                ParsedExpression expression = null;
                if (parser.peek() != null && !parser.isNext(33)) {
                    expression = ParsedExpression.read(parser, environment);
                }
                parser.required(33, "; expected");
                return new StatementReturn(next.getPosition(), returnType, expression);
            }
            case 126:
            case 127: {
                final Token start = parser.next();
                final String name = parser.required(1, "identifier expected").getValue();
                ZenType type = null;
                ParsedExpression initializer = null;
                if (parser.optional(120) != null) {
                    type = ZenType.read(parser, environment);
                }
                if (parser.optional(39) != null) {
                    initializer = ParsedExpression.read(parser, environment);
                }
                parser.required(33, "; expected");
                return new StatementVar(start.getPosition(), name, type, initializer, start.getType() == 127);
            }
            case 122: {
                final Token t = parser.next();
                final ParsedExpression expression2 = ParsedExpression.read(parser, environment);
                final Statement onIf = read(parser, environment, returnType);
                Statement onElse = null;
                if (parser.optional(123) != null) {
                    onElse = read(parser, environment, returnType);
                }
                return new StatementIf(t.getPosition(), expression2, onIf, onElse);
            }
            case 124: {
                final Token t = parser.next();
                final String name = parser.required(1, "identifier expected").getValue();
                final List<String> names = new ArrayList<String>();
                names.add(name);
                while (parser.optional(11) != null) {
                    names.add(parser.required(1, "identifier expected").getValue());
                }
                parser.required(109, "in expected");
                final ParsedExpression source = ParsedExpression.read(parser, environment);
                final Statement content = read(parser, environment, null);
                return new StatementForeach(t.getPosition(), names.toArray(new String[names.size()]), source, content);
            }
            case 128: {
                parser.next();
                final ParsedExpression condition = ParsedExpression.read(parser, environment);
                final Statement content2 = read(parser, environment, null);
                return new StatementWhileDo(next.getPosition(), content2, condition);
            }
            case 121: {
                final Token t = parser.next();
                parser.required(2, "integer expected");
                parser.required(33, "; expected");
                return new StatementNull(t.getPosition());
            }
            case 129: {
                parser.next();
                parser.required(33, "; expected");
                return new StatementBreak(next.getPosition());
            }
            case 130: {
                parser.next();
                parser.required(33, "; expected");
                return new StatementContinue(next.getPosition());
            }
            default: {
                final ZenPosition position = parser.peek().getPosition();
                final StatementExpression result = new StatementExpression(position, ParsedExpression.read(parser, environment));
                parser.required(33, "; expected");
                return result;
            }
        }
    }
    
    public ZenPosition getPosition() {
        return this.position;
    }
    
    public boolean isReturn() {
        return false;
    }
    
    public abstract void compile(final IEnvironmentMethod p0);
    
    public List<Statement> getSubStatements() {
        return Collections.singletonList(this);
    }
    
    public void compile(final IEnvironmentMethod environment, final boolean forced) {
        environment.getOutput().position(this.getPosition());
        this.compile(environment);
    }
}
