// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.filter;

import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import de.keksuccino.konkrete.json.jsonpath.Predicate;
import de.keksuccino.konkrete.json.jsonpath.InvalidPathException;
import de.keksuccino.konkrete.json.jsonpath.Filter;
import de.keksuccino.konkrete.json.jsonpath.internal.CharacterIndex;

public class FilterCompiler
{
    private static final char DOC_CONTEXT = '$';
    private static final char EVAL_CONTEXT = '@';
    private static final char OPEN_SQUARE_BRACKET = '[';
    private static final char CLOSE_SQUARE_BRACKET = ']';
    private static final char OPEN_PARENTHESIS = '(';
    private static final char CLOSE_PARENTHESIS = ')';
    private static final char OPEN_OBJECT = '{';
    private static final char CLOSE_OBJECT = '}';
    private static final char OPEN_ARRAY = '[';
    private static final char CLOSE_ARRAY = ']';
    private static final char SINGLE_QUOTE = '\'';
    private static final char DOUBLE_QUOTE = '\"';
    private static final char SPACE = ' ';
    private static final char PERIOD = '.';
    private static final char AND = '&';
    private static final char OR = '|';
    private static final char MINUS = '-';
    private static final char LT = '<';
    private static final char GT = '>';
    private static final char EQ = '=';
    private static final char TILDE = '~';
    private static final char TRUE = 't';
    private static final char FALSE = 'f';
    private static final char NULL = 'n';
    private static final char NOT = '!';
    private static final char PATTERN = '/';
    private static final char IGNORE_CASE = 'i';
    private CharacterIndex filter;
    
    public static Filter compile(final String filterString) {
        final FilterCompiler compiler = new FilterCompiler(filterString);
        return new CompiledFilter(compiler.compile());
    }
    
    private FilterCompiler(final String filterString) {
        (this.filter = new CharacterIndex(filterString)).trim();
        if (!this.filter.currentCharIs('[') || !this.filter.lastCharIs(']')) {
            throw new InvalidPathException("Filter must start with '[' and end with ']'. " + filterString);
        }
        this.filter.incrementPosition(1);
        this.filter.decrementEndPosition(1);
        this.filter.trim();
        if (!this.filter.currentCharIs('?')) {
            throw new InvalidPathException("Filter must start with '[?' and end with ']'. " + filterString);
        }
        this.filter.incrementPosition(1);
        this.filter.trim();
        if (!this.filter.currentCharIs('(') || !this.filter.lastCharIs(')')) {
            throw new InvalidPathException("Filter must start with '[?(' and end with ')]'. " + filterString);
        }
    }
    
    public Predicate compile() {
        try {
            final ExpressionNode result = this.readLogicalOR();
            this.filter.skipBlanks();
            if (this.filter.inBounds()) {
                throw new InvalidPathException(String.format("Expected end of filter expression instead of: %s", this.filter.subSequence(this.filter.position(), this.filter.length())));
            }
            return result;
        }
        catch (final InvalidPathException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new InvalidPathException("Failed to parse filter: " + this.filter + ", error on position: " + this.filter.position() + ", char: " + this.filter.currentChar());
        }
    }
    
    private ValueNode readValueNode() {
        switch (this.filter.skipBlanks().currentChar()) {
            case '$': {
                return this.readPath();
            }
            case '@': {
                return this.readPath();
            }
            case '!': {
                this.filter.incrementPosition(1);
                switch (this.filter.skipBlanks().currentChar()) {
                    case '$': {
                        return this.readPath();
                    }
                    case '@': {
                        return this.readPath();
                    }
                    default: {
                        throw new InvalidPathException(String.format("Unexpected character: %c", '!'));
                    }
                }
                break;
            }
            default: {
                return this.readLiteral();
            }
        }
    }
    
    private ValueNode readLiteral() {
        switch (this.filter.skipBlanks().currentChar()) {
            case '\'': {
                return this.readStringLiteral('\'');
            }
            case '\"': {
                return this.readStringLiteral('\"');
            }
            case 't': {
                return this.readBooleanLiteral();
            }
            case 'f': {
                return this.readBooleanLiteral();
            }
            case '-': {
                return this.readNumberLiteral();
            }
            case 'n': {
                return this.readNullLiteral();
            }
            case '{': {
                return this.readJsonLiteral();
            }
            case '[': {
                return this.readJsonLiteral();
            }
            case '/': {
                return this.readPattern();
            }
            default: {
                return this.readNumberLiteral();
            }
        }
    }
    
    private ExpressionNode readLogicalOR() {
        final List<ExpressionNode> ops = new ArrayList<ExpressionNode>();
        ops.add(this.readLogicalAND());
        int savepoint;
        while (true) {
            savepoint = this.filter.position();
            if (!this.filter.hasSignificantSubSequence(LogicalOperator.OR.getOperatorString())) {
                break;
            }
            ops.add(this.readLogicalAND());
        }
        this.filter.setPosition(savepoint);
        return (1 == ops.size()) ? ops.get(0) : LogicalExpressionNode.createLogicalOr(ops);
    }
    
    private ExpressionNode readLogicalAND() {
        final List<ExpressionNode> ops = new ArrayList<ExpressionNode>();
        ops.add(this.readLogicalANDOperand());
        int savepoint;
        while (true) {
            savepoint = this.filter.position();
            if (!this.filter.hasSignificantSubSequence(LogicalOperator.AND.getOperatorString())) {
                break;
            }
            ops.add(this.readLogicalANDOperand());
        }
        this.filter.setPosition(savepoint);
        return (1 == ops.size()) ? ops.get(0) : LogicalExpressionNode.createLogicalAnd(ops);
    }
    
    private ExpressionNode readLogicalANDOperand() {
        final int savepoint = this.filter.skipBlanks().position();
        if (this.filter.skipBlanks().currentCharIs('!')) {
            this.filter.readSignificantChar('!');
            switch (this.filter.skipBlanks().currentChar()) {
                case '$':
                case '@': {
                    this.filter.setPosition(savepoint);
                    break;
                }
                default: {
                    final ExpressionNode op = this.readLogicalANDOperand();
                    return LogicalExpressionNode.createLogicalNot(op);
                }
            }
        }
        if (this.filter.skipBlanks().currentCharIs('(')) {
            this.filter.readSignificantChar('(');
            final ExpressionNode op = this.readLogicalOR();
            this.filter.readSignificantChar(')');
            return op;
        }
        return this.readExpression();
    }
    
    private RelationalExpressionNode readExpression() {
        ValueNode left = this.readValueNode();
        final int savepoint = this.filter.position();
        try {
            final RelationalOperator operator = this.readRelationalOperator();
            final ValueNode right = this.readValueNode();
            return new RelationalExpressionNode(left, operator, right);
        }
        catch (final InvalidPathException exc) {
            this.filter.setPosition(savepoint);
            final ValueNodes.PathNode pathNode = left.asPathNode();
            left = pathNode.asExistsCheck(pathNode.shouldExists());
            final RelationalOperator operator2 = RelationalOperator.EXISTS;
            final ValueNode right2 = left.asPathNode().shouldExists() ? ValueNodes.TRUE : ValueNodes.FALSE;
            return new RelationalExpressionNode(left, operator2, right2);
        }
    }
    
    private LogicalOperator readLogicalOperator() {
        final int begin = this.filter.skipBlanks().position();
        final int end = begin + 1;
        if (!this.filter.inBounds(end)) {
            throw new InvalidPathException("Expected boolean literal");
        }
        final CharSequence logicalOperator = this.filter.subSequence(begin, end + 1);
        if (!logicalOperator.equals("||") && !logicalOperator.equals("&&")) {
            throw new InvalidPathException("Expected logical operator");
        }
        this.filter.incrementPosition(logicalOperator.length());
        return LogicalOperator.fromString(logicalOperator.toString());
    }
    
    private RelationalOperator readRelationalOperator() {
        final int begin = this.filter.skipBlanks().position();
        if (this.isRelationalOperatorChar(this.filter.currentChar())) {
            while (this.filter.inBounds() && this.isRelationalOperatorChar(this.filter.currentChar())) {
                this.filter.incrementPosition(1);
            }
        }
        else {
            while (this.filter.inBounds() && this.filter.currentChar() != ' ') {
                this.filter.incrementPosition(1);
            }
        }
        final CharSequence operator = this.filter.subSequence(begin, this.filter.position());
        return RelationalOperator.fromString(operator.toString());
    }
    
    private ValueNodes.NullNode readNullLiteral() {
        final int begin = this.filter.position();
        if (this.filter.currentChar() == 'n' && this.filter.inBounds(this.filter.position() + 3)) {
            final CharSequence nullValue = this.filter.subSequence(this.filter.position(), this.filter.position() + 4);
            if ("null".equals(nullValue.toString())) {
                this.filter.incrementPosition(nullValue.length());
                return ValueNode.createNullNode();
            }
        }
        throw new InvalidPathException("Expected <null> value");
    }
    
    private ValueNodes.JsonNode readJsonLiteral() {
        final int begin = this.filter.position();
        final char openChar = this.filter.currentChar();
        assert openChar == '{';
        final char closeChar = (openChar == '[') ? ']' : '}';
        final int closingIndex = this.filter.indexOfMatchingCloseChar(this.filter.position(), openChar, closeChar, true, false);
        if (closingIndex == -1) {
            throw new InvalidPathException("String not closed. Expected ' in " + this.filter);
        }
        this.filter.setPosition(closingIndex + 1);
        final CharSequence json = this.filter.subSequence(begin, this.filter.position());
        return ValueNode.createJsonNode(json);
    }
    
    private int endOfFlags(final int position) {
        int endIndex = position;
        final char[] currentChar = { '\0' };
        while (this.filter.inBounds(endIndex)) {
            currentChar[0] = this.filter.charAt(endIndex);
            if (PatternFlag.parseFlags(currentChar) <= 0) {
                break;
            }
            ++endIndex;
        }
        return endIndex;
    }
    
    private ValueNodes.PatternNode readPattern() {
        final int begin = this.filter.position();
        int closingIndex = this.filter.nextIndexOfUnescaped('/');
        if (closingIndex == -1) {
            throw new InvalidPathException("Pattern not closed. Expected / in " + this.filter);
        }
        if (this.filter.inBounds(closingIndex + 1)) {
            final int endFlagsIndex = this.endOfFlags(closingIndex + 1);
            if (endFlagsIndex > closingIndex) {
                final CharSequence flags = this.filter.subSequence(closingIndex + 1, endFlagsIndex);
                closingIndex += flags.length();
            }
        }
        this.filter.setPosition(closingIndex + 1);
        final CharSequence pattern = this.filter.subSequence(begin, this.filter.position());
        return ValueNode.createPatternNode(pattern);
    }
    
    private ValueNodes.StringNode readStringLiteral(final char endChar) {
        final int begin = this.filter.position();
        final int closingSingleQuoteIndex = this.filter.nextIndexOfUnescaped(endChar);
        if (closingSingleQuoteIndex == -1) {
            throw new InvalidPathException("String literal does not have matching quotes. Expected " + endChar + " in " + this.filter);
        }
        this.filter.setPosition(closingSingleQuoteIndex + 1);
        final CharSequence stringLiteral = this.filter.subSequence(begin, this.filter.position());
        return ValueNode.createStringNode(stringLiteral, true);
    }
    
    private ValueNodes.NumberNode readNumberLiteral() {
        final int begin = this.filter.position();
        while (this.filter.inBounds() && this.filter.isNumberCharacter(this.filter.position())) {
            this.filter.incrementPosition(1);
        }
        final CharSequence numberLiteral = this.filter.subSequence(begin, this.filter.position());
        return ValueNode.createNumberNode(numberLiteral);
    }
    
    private ValueNodes.BooleanNode readBooleanLiteral() {
        final int begin = this.filter.position();
        final int end = (this.filter.currentChar() == 't') ? (this.filter.position() + 3) : (this.filter.position() + 4);
        if (!this.filter.inBounds(end)) {
            throw new InvalidPathException("Expected boolean literal");
        }
        final CharSequence boolValue = this.filter.subSequence(begin, end + 1);
        if (!boolValue.equals("true") && !boolValue.equals("false")) {
            throw new InvalidPathException("Expected boolean literal");
        }
        this.filter.incrementPosition(boolValue.length());
        return ValueNode.createBooleanNode(boolValue);
    }
    
    private ValueNodes.PathNode readPath() {
        final char previousSignificantChar = this.filter.previousSignificantChar();
        final int begin = this.filter.position();
        this.filter.incrementPosition(1);
        while (this.filter.inBounds()) {
            if (this.filter.currentChar() == '[') {
                final int closingSquareBracketIndex = this.filter.indexOfMatchingCloseChar(this.filter.position(), '[', ']', true, false);
                if (closingSquareBracketIndex == -1) {
                    throw new InvalidPathException("Square brackets does not match in filter " + this.filter);
                }
                this.filter.setPosition(closingSquareBracketIndex + 1);
            }
            final boolean closingFunctionBracket = this.filter.currentChar() == ')' && this.currentCharIsClosingFunctionBracket(begin);
            final boolean closingLogicalBracket = this.filter.currentChar() == ')' && !closingFunctionBracket;
            if (!this.filter.inBounds() || this.isRelationalOperatorChar(this.filter.currentChar()) || this.filter.currentChar() == ' ') {
                break;
            }
            if (closingLogicalBracket) {
                break;
            }
            this.filter.incrementPosition(1);
        }
        final boolean shouldExists = previousSignificantChar != '!';
        final CharSequence path = this.filter.subSequence(begin, this.filter.position());
        return ValueNode.createPathNode(path, false, shouldExists);
    }
    
    private boolean expressionIsTerminated() {
        char c = this.filter.currentChar();
        if (c == ')' || this.isLogicalOperatorChar(c)) {
            return true;
        }
        c = this.filter.nextSignificantChar();
        return c == ')' || this.isLogicalOperatorChar(c);
    }
    
    private boolean currentCharIsClosingFunctionBracket(final int lowerBound) {
        if (this.filter.currentChar() != ')') {
            return false;
        }
        int idx = this.filter.indexOfPreviousSignificantChar();
        if (idx == -1 || this.filter.charAt(idx) != '(') {
            return false;
        }
        --idx;
        while (this.filter.inBounds(idx) && idx > lowerBound) {
            if (this.filter.charAt(idx) == '.') {
                return true;
            }
            --idx;
        }
        return false;
    }
    
    private boolean isLogicalOperatorChar(final char c) {
        return c == '&' || c == '|';
    }
    
    private boolean isRelationalOperatorChar(final char c) {
        return c == '<' || c == '>' || c == '=' || c == '~' || c == '!';
    }
    
    private static final class CompiledFilter extends Filter
    {
        private final Predicate predicate;
        
        private CompiledFilter(final Predicate predicate) {
            this.predicate = predicate;
        }
        
        @Override
        public boolean apply(final Predicate.PredicateContext ctx) {
            return this.predicate.apply(ctx);
        }
        
        @Override
        public String toString() {
            final String predicateString = this.predicate.toString();
            if (predicateString.startsWith("(")) {
                return "[?" + predicateString + "]";
            }
            return "[?(" + predicateString + ")]";
        }
    }
}
