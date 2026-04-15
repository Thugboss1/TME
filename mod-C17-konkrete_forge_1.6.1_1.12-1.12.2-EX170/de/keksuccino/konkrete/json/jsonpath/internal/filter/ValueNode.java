// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.filter;

import de.keksuccino.konkrete.json.jsonpath.internal.Path;
import de.keksuccino.konkrete.json.jsonpath.JsonPathException;
import java.time.OffsetDateTime;
import java.util.regex.Pattern;
import de.keksuccino.konkrete.json.minidev.json.parser.JSONParser;
import de.keksuccino.konkrete.json.jsonpath.internal.path.PathCompiler;
import de.keksuccino.konkrete.json.jsonpath.InvalidPathException;
import de.keksuccino.konkrete.json.jsonpath.Predicate;

public abstract class ValueNode
{
    public abstract Class<?> type(final Predicate.PredicateContext p0);
    
    public boolean isPatternNode() {
        return false;
    }
    
    public ValueNodes.PatternNode asPatternNode() {
        throw new InvalidPathException("Expected regexp node");
    }
    
    public boolean isPathNode() {
        return false;
    }
    
    public ValueNodes.PathNode asPathNode() {
        throw new InvalidPathException("Expected path node");
    }
    
    public boolean isNumberNode() {
        return false;
    }
    
    public ValueNodes.NumberNode asNumberNode() {
        throw new InvalidPathException("Expected number node");
    }
    
    public boolean isStringNode() {
        return false;
    }
    
    public ValueNodes.StringNode asStringNode() {
        throw new InvalidPathException("Expected string node");
    }
    
    public boolean isBooleanNode() {
        return false;
    }
    
    public ValueNodes.BooleanNode asBooleanNode() {
        throw new InvalidPathException("Expected boolean node");
    }
    
    public boolean isJsonNode() {
        return false;
    }
    
    public ValueNodes.JsonNode asJsonNode() {
        throw new InvalidPathException("Expected json node");
    }
    
    public boolean isPredicateNode() {
        return false;
    }
    
    public ValueNodes.PredicateNode asPredicateNode() {
        throw new InvalidPathException("Expected predicate node");
    }
    
    public boolean isValueListNode() {
        return false;
    }
    
    public ValueNodes.ValueListNode asValueListNode() {
        throw new InvalidPathException("Expected value list node");
    }
    
    public boolean isNullNode() {
        return false;
    }
    
    public ValueNodes.NullNode asNullNode() {
        throw new InvalidPathException("Expected null node");
    }
    
    public ValueNodes.UndefinedNode asUndefinedNode() {
        throw new InvalidPathException("Expected undefined node");
    }
    
    public boolean isUndefinedNode() {
        return false;
    }
    
    public boolean isClassNode() {
        return false;
    }
    
    public ValueNodes.ClassNode asClassNode() {
        throw new InvalidPathException("Expected class node");
    }
    
    public boolean isOffsetDateTimeNode() {
        return false;
    }
    
    public ValueNodes.OffsetDateTimeNode asOffsetDateTimeNode() {
        throw new InvalidPathException("Expected offsetDateTime node");
    }
    
    private static boolean isPath(final Object o) {
        if (o == null || !(o instanceof String)) {
            return false;
        }
        final String str = o.toString().trim();
        if (str.length() <= 0) {
            return false;
        }
        final char c0 = str.charAt(0);
        if (c0 != '@') {
            if (c0 != '$') {
                return false;
            }
        }
        try {
            PathCompiler.compile(str, new Predicate[0]);
            return true;
        }
        catch (final Exception e) {
            return false;
        }
        return false;
    }
    
    private static boolean isJson(final Object o) {
        if (o == null || !(o instanceof String)) {
            return false;
        }
        final String str = o.toString().trim();
        if (str.length() <= 1) {
            return false;
        }
        final char c0 = str.charAt(0);
        final char c2 = str.charAt(str.length() - 1);
        if (c0 != '[' || c2 != ']') {
            if (c0 != '{' || c2 != '}') {
                return false;
            }
        }
        try {
            new JSONParser(-1).parse(str);
            return true;
        }
        catch (final Exception e) {
            return false;
        }
        return false;
    }
    
    public static ValueNode toValueNode(final Object o) {
        if (o == null) {
            return ValueNodes.NULL_NODE;
        }
        if (o instanceof ValueNode) {
            return (ValueNode)o;
        }
        if (o instanceof Class) {
            return createClassNode((Class<?>)o);
        }
        if (isPath(o)) {
            return new ValueNodes.PathNode(o.toString(), false, false);
        }
        if (isJson(o)) {
            return createJsonNode(o.toString());
        }
        if (o instanceof String) {
            return createStringNode(o.toString(), true);
        }
        if (o instanceof Character) {
            return createStringNode(o.toString(), false);
        }
        if (o instanceof Number) {
            return createNumberNode(o.toString());
        }
        if (o instanceof Boolean) {
            return createBooleanNode(o.toString());
        }
        if (o instanceof Pattern) {
            return createPatternNode((Pattern)o);
        }
        if (o instanceof OffsetDateTime) {
            return createOffsetDateTimeNode(o.toString());
        }
        throw new JsonPathException("Could not determine value type");
    }
    
    public static ValueNodes.StringNode createStringNode(final CharSequence charSequence, final boolean escape) {
        return new ValueNodes.StringNode(charSequence, escape);
    }
    
    public static ValueNodes.ClassNode createClassNode(final Class<?> clazz) {
        return new ValueNodes.ClassNode(clazz);
    }
    
    public static ValueNodes.NumberNode createNumberNode(final CharSequence charSequence) {
        return new ValueNodes.NumberNode(charSequence);
    }
    
    public static ValueNodes.BooleanNode createBooleanNode(final CharSequence charSequence) {
        return Boolean.parseBoolean(charSequence.toString()) ? ValueNodes.TRUE : ValueNodes.FALSE;
    }
    
    public static ValueNodes.NullNode createNullNode() {
        return ValueNodes.NULL_NODE;
    }
    
    public static ValueNodes.JsonNode createJsonNode(final CharSequence json) {
        return new ValueNodes.JsonNode(json);
    }
    
    public static ValueNodes.JsonNode createJsonNode(final Object parsedJson) {
        return new ValueNodes.JsonNode(parsedJson);
    }
    
    public static ValueNodes.PatternNode createPatternNode(final CharSequence pattern) {
        return new ValueNodes.PatternNode(pattern);
    }
    
    public static ValueNodes.PatternNode createPatternNode(final Pattern pattern) {
        return new ValueNodes.PatternNode(pattern);
    }
    
    public static ValueNodes.OffsetDateTimeNode createOffsetDateTimeNode(final CharSequence charSequence) {
        return new ValueNodes.OffsetDateTimeNode(charSequence);
    }
    
    public static ValueNodes.UndefinedNode createUndefinedNode() {
        return ValueNodes.UNDEFINED;
    }
    
    public static ValueNodes.PathNode createPathNode(final CharSequence path, final boolean existsCheck, final boolean shouldExists) {
        return new ValueNodes.PathNode(path, existsCheck, shouldExists);
    }
    
    public static ValueNode createPathNode(final Path path) {
        return new ValueNodes.PathNode(path);
    }
}
