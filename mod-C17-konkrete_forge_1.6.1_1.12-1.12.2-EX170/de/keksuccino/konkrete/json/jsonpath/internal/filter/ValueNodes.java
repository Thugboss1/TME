// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.filter;

import de.keksuccino.konkrete.json.jsonpath.JsonPathException;
import de.keksuccino.konkrete.json.jsonpath.internal.path.PredicateContextImpl;
import de.keksuccino.konkrete.json.jsonpath.PathNotFoundException;
import de.keksuccino.konkrete.json.jsonpath.spi.json.JsonProvider;
import de.keksuccino.konkrete.json.jsonpath.Option;
import de.keksuccino.konkrete.json.jsonpath.Configuration;
import de.keksuccino.konkrete.json.jsonpath.internal.path.PathCompiler;
import de.keksuccino.konkrete.json.jsonpath.internal.Path;
import java.util.Iterator;
import java.util.ArrayList;
import java.time.OffsetDateTime;
import java.math.BigDecimal;
import de.keksuccino.konkrete.json.jsonpath.internal.Utils;
import de.keksuccino.konkrete.json.minidev.json.parser.ParseException;
import de.keksuccino.konkrete.json.minidev.json.parser.JSONParser;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.List;
import de.keksuccino.konkrete.json.jsonpath.Predicate;
import java.util.regex.Pattern;

public interface ValueNodes
{
    public static final NullNode NULL_NODE = new NullNode();
    public static final BooleanNode TRUE = new BooleanNode((CharSequence)"true");
    public static final BooleanNode FALSE = new BooleanNode((CharSequence)"false");
    public static final UndefinedNode UNDEFINED = new UndefinedNode();
    
    public static class PatternNode extends ValueNode
    {
        private final String pattern;
        private final Pattern compiledPattern;
        private final String flags;
        
        PatternNode(final CharSequence charSequence) {
            final String tmp = charSequence.toString();
            final int begin = tmp.indexOf(47);
            final int end = tmp.lastIndexOf(47);
            this.pattern = tmp.substring(begin + 1, end);
            final int flagsIndex = end + 1;
            this.flags = ((tmp.length() > flagsIndex) ? tmp.substring(flagsIndex) : "");
            this.compiledPattern = Pattern.compile(this.pattern, PatternFlag.parseFlags(this.flags.toCharArray()));
        }
        
        PatternNode(final Pattern pattern) {
            this.pattern = pattern.pattern();
            this.compiledPattern = pattern;
            this.flags = PatternFlag.parseFlags(pattern.flags());
        }
        
        Pattern getCompiledPattern() {
            return this.compiledPattern;
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return Void.TYPE;
        }
        
        @Override
        public boolean isPatternNode() {
            return true;
        }
        
        @Override
        public PatternNode asPatternNode() {
            return this;
        }
        
        @Override
        public String toString() {
            if (!this.pattern.startsWith("/")) {
                return "/" + this.pattern + "/" + this.flags;
            }
            return this.pattern;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof PatternNode)) {
                return false;
            }
            final PatternNode that = (PatternNode)o;
            if (this.compiledPattern != null) {
                if (!this.compiledPattern.equals(that.compiledPattern)) {
                    return false;
                }
            }
            else if (that.compiledPattern != null) {
                return false;
            }
            return true;
            b = false;
            return b;
        }
    }
    
    public static class JsonNode extends ValueNode
    {
        private final Object json;
        private final boolean parsed;
        
        JsonNode(final CharSequence charSequence) {
            this.json = charSequence.toString();
            this.parsed = false;
        }
        
        JsonNode(final Object parsedJson) {
            this.json = parsedJson;
            this.parsed = true;
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            if (this.isArray(ctx)) {
                return List.class;
            }
            if (this.isMap(ctx)) {
                return Map.class;
            }
            if (this.parse(ctx) instanceof Number) {
                return Number.class;
            }
            if (this.parse(ctx) instanceof String) {
                return String.class;
            }
            if (this.parse(ctx) instanceof Boolean) {
                return Boolean.class;
            }
            return Void.class;
        }
        
        @Override
        public boolean isJsonNode() {
            return true;
        }
        
        @Override
        public JsonNode asJsonNode() {
            return this;
        }
        
        public ValueNode asValueListNode(final Predicate.PredicateContext ctx) {
            if (!this.isArray(ctx)) {
                return ValueNodes.UNDEFINED;
            }
            return new ValueListNode(Collections.unmodifiableList((List<?>)this.parse(ctx)));
        }
        
        public Object parse(final Predicate.PredicateContext ctx) {
            try {
                return this.parsed ? this.json : new JSONParser(-1).parse(this.json.toString());
            }
            catch (final ParseException e) {
                throw new IllegalArgumentException(e);
            }
        }
        
        public boolean isParsed() {
            return this.parsed;
        }
        
        public Object getJson() {
            return this.json;
        }
        
        public boolean isArray(final Predicate.PredicateContext ctx) {
            return this.parse(ctx) instanceof List;
        }
        
        public boolean isMap(final Predicate.PredicateContext ctx) {
            return this.parse(ctx) instanceof Map;
        }
        
        public int length(final Predicate.PredicateContext ctx) {
            return this.isArray(ctx) ? ((List)this.parse(ctx)).size() : -1;
        }
        
        public boolean isEmpty(final Predicate.PredicateContext ctx) {
            if (this.isArray(ctx) || this.isMap(ctx)) {
                return ((Collection)this.parse(ctx)).size() == 0;
            }
            return !(this.parse(ctx) instanceof String) || ((String)this.parse(ctx)).length() == 0;
        }
        
        @Override
        public String toString() {
            return this.json.toString();
        }
        
        public boolean equals(final JsonNode jsonNode, final Predicate.PredicateContext ctx) {
            if (this == jsonNode) {
                return true;
            }
            if (this.json != null) {
                if (!this.json.equals(jsonNode.parse(ctx))) {
                    return false;
                }
            }
            else if (jsonNode.json != null) {
                return false;
            }
            return true;
            b = false;
            return b;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof JsonNode)) {
                return false;
            }
            final JsonNode jsonNode = (JsonNode)o;
            if (this.json != null) {
                if (!this.json.equals(jsonNode.json)) {
                    return false;
                }
            }
            else if (jsonNode.json != null) {
                return false;
            }
            return true;
            b = false;
            return b;
        }
    }
    
    public static class StringNode extends ValueNode
    {
        private final String string;
        private boolean useSingleQuote;
        
        StringNode(CharSequence charSequence, final boolean escape) {
            this.useSingleQuote = true;
            if (escape && charSequence.length() > 1) {
                final char open = charSequence.charAt(0);
                final char close = charSequence.charAt(charSequence.length() - 1);
                if (open == '\'' && close == '\'') {
                    charSequence = charSequence.subSequence(1, charSequence.length() - 1);
                }
                else if (open == '\"' && close == '\"') {
                    charSequence = charSequence.subSequence(1, charSequence.length() - 1);
                    this.useSingleQuote = false;
                }
                this.string = Utils.unescape(charSequence.toString());
            }
            else {
                this.string = charSequence.toString();
            }
        }
        
        @Override
        public NumberNode asNumberNode() {
            BigDecimal number = null;
            try {
                number = new BigDecimal(this.string);
            }
            catch (final NumberFormatException nfe) {
                return NumberNode.NAN;
            }
            return new NumberNode(number);
        }
        
        public String getString() {
            return this.string;
        }
        
        public int length() {
            return this.getString().length();
        }
        
        public boolean isEmpty() {
            return this.getString().isEmpty();
        }
        
        public boolean contains(final String str) {
            return this.getString().contains(str);
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return String.class;
        }
        
        @Override
        public boolean isStringNode() {
            return true;
        }
        
        @Override
        public StringNode asStringNode() {
            return this;
        }
        
        @Override
        public String toString() {
            final String quote = this.useSingleQuote ? "'" : "\"";
            return quote + Utils.escape(this.string, true) + quote;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof StringNode) && !(o instanceof NumberNode)) {
                return false;
            }
            final StringNode that = ((ValueNode)o).asStringNode();
            if (this.string != null) {
                if (!this.string.equals(that.getString())) {
                    return false;
                }
            }
            else if (that.getString() != null) {
                return false;
            }
            return true;
            b = false;
            return b;
        }
    }
    
    public static class NumberNode extends ValueNode
    {
        public static NumberNode NAN;
        private final BigDecimal number;
        
        NumberNode(final BigDecimal number) {
            this.number = number;
        }
        
        NumberNode(final CharSequence num) {
            this.number = new BigDecimal(num.toString());
        }
        
        @Override
        public StringNode asStringNode() {
            return new StringNode(this.number.toString(), false);
        }
        
        public BigDecimal getNumber() {
            return this.number;
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return Number.class;
        }
        
        @Override
        public boolean isNumberNode() {
            return true;
        }
        
        @Override
        public NumberNode asNumberNode() {
            return this;
        }
        
        @Override
        public String toString() {
            return this.number.toString();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof NumberNode) && !(o instanceof StringNode)) {
                return false;
            }
            final NumberNode that = ((ValueNode)o).asNumberNode();
            return that != NumberNode.NAN && this.number.compareTo(that.number) == 0;
        }
        
        static {
            NumberNode.NAN = new NumberNode((BigDecimal)null);
        }
    }
    
    public static class OffsetDateTimeNode extends ValueNode
    {
        private final OffsetDateTime dateTime;
        
        OffsetDateTimeNode(final OffsetDateTime dateTime) {
            this.dateTime = dateTime;
        }
        
        OffsetDateTimeNode(final CharSequence date) {
            this.dateTime = OffsetDateTime.parse(date);
        }
        
        @Override
        public StringNode asStringNode() {
            return new StringNode(this.dateTime.toString(), false);
        }
        
        public OffsetDateTime getDate() {
            return this.dateTime;
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return OffsetDateTimeNode.class;
        }
        
        @Override
        public boolean isOffsetDateTimeNode() {
            return true;
        }
        
        @Override
        public OffsetDateTimeNode asOffsetDateTimeNode() {
            return this;
        }
        
        @Override
        public String toString() {
            return this.dateTime.toString();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof OffsetDateTimeNode) && !(o instanceof StringNode)) {
                return false;
            }
            final OffsetDateTimeNode that = ((ValueNode)o).asOffsetDateTimeNode();
            return this.dateTime.compareTo(that.dateTime) == 0;
        }
    }
    
    public static class BooleanNode extends ValueNode
    {
        private final Boolean value;
        
        private BooleanNode(final CharSequence boolValue) {
            this.value = Boolean.parseBoolean(boolValue.toString());
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return Boolean.class;
        }
        
        @Override
        public boolean isBooleanNode() {
            return true;
        }
        
        @Override
        public BooleanNode asBooleanNode() {
            return this;
        }
        
        public boolean getBoolean() {
            return this.value;
        }
        
        @Override
        public String toString() {
            return this.value.toString();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof BooleanNode)) {
                return false;
            }
            final BooleanNode that = (BooleanNode)o;
            if (this.value != null) {
                if (!this.value.equals(that.value)) {
                    return false;
                }
            }
            else if (that.value != null) {
                return false;
            }
            return true;
            b = false;
            return b;
        }
    }
    
    public static class ClassNode extends ValueNode
    {
        private final Class clazz;
        
        ClassNode(final Class clazz) {
            this.clazz = clazz;
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return Class.class;
        }
        
        @Override
        public boolean isClassNode() {
            return true;
        }
        
        @Override
        public ClassNode asClassNode() {
            return this;
        }
        
        public Class getClazz() {
            return this.clazz;
        }
        
        @Override
        public String toString() {
            return this.clazz.getName();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ClassNode)) {
                return false;
            }
            final ClassNode that = (ClassNode)o;
            if (this.clazz != null) {
                if (!this.clazz.equals(that.clazz)) {
                    return false;
                }
            }
            else if (that.clazz != null) {
                return false;
            }
            return true;
            b = false;
            return b;
        }
    }
    
    public static class NullNode extends ValueNode
    {
        private NullNode() {
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return Void.class;
        }
        
        @Override
        public boolean isNullNode() {
            return true;
        }
        
        @Override
        public NullNode asNullNode() {
            return this;
        }
        
        @Override
        public String toString() {
            return "null";
        }
        
        @Override
        public boolean equals(final Object o) {
            return this == o || o instanceof NullNode;
        }
    }
    
    public static class UndefinedNode extends ValueNode
    {
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return Void.class;
        }
        
        @Override
        public UndefinedNode asUndefinedNode() {
            return this;
        }
        
        @Override
        public boolean isUndefinedNode() {
            return true;
        }
        
        @Override
        public boolean equals(final Object o) {
            return false;
        }
    }
    
    public static class PredicateNode extends ValueNode
    {
        private final Predicate predicate;
        
        public PredicateNode(final Predicate predicate) {
            this.predicate = predicate;
        }
        
        public Predicate getPredicate() {
            return this.predicate;
        }
        
        @Override
        public PredicateNode asPredicateNode() {
            return this;
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return Void.class;
        }
        
        @Override
        public boolean isPredicateNode() {
            return true;
        }
        
        @Override
        public boolean equals(final Object o) {
            return false;
        }
        
        @Override
        public String toString() {
            return this.predicate.toString();
        }
    }
    
    public static class ValueListNode extends ValueNode implements Iterable<ValueNode>
    {
        private List<ValueNode> nodes;
        
        public ValueListNode(final Collection<?> values) {
            this.nodes = new ArrayList<ValueNode>();
            for (final Object value : values) {
                this.nodes.add(ValueNode.toValueNode(value));
            }
        }
        
        public boolean contains(final ValueNode node) {
            return this.nodes.contains(node);
        }
        
        public boolean subsetof(final ValueListNode right) {
            for (final ValueNode leftNode : this.nodes) {
                if (!right.nodes.contains(leftNode)) {
                    return false;
                }
            }
            return true;
        }
        
        public List<ValueNode> getNodes() {
            return Collections.unmodifiableList((List<? extends ValueNode>)this.nodes);
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return List.class;
        }
        
        @Override
        public boolean isValueListNode() {
            return true;
        }
        
        @Override
        public ValueListNode asValueListNode() {
            return this;
        }
        
        @Override
        public String toString() {
            return "[" + Utils.join(",", this.nodes) + "]";
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ValueListNode)) {
                return false;
            }
            final ValueListNode that = (ValueListNode)o;
            return this.nodes.equals(that.nodes);
        }
        
        @Override
        public Iterator<ValueNode> iterator() {
            return this.nodes.iterator();
        }
    }
    
    public static class PathNode extends ValueNode
    {
        private final Path path;
        private final boolean existsCheck;
        private final boolean shouldExist;
        
        PathNode(final Path path) {
            this(path, false, false);
        }
        
        PathNode(final CharSequence charSequence, final boolean existsCheck, final boolean shouldExist) {
            this(PathCompiler.compile(charSequence.toString(), new Predicate[0]), existsCheck, shouldExist);
        }
        
        PathNode(final Path path, final boolean existsCheck, final boolean shouldExist) {
            this.path = path;
            this.existsCheck = existsCheck;
            this.shouldExist = shouldExist;
        }
        
        public Path getPath() {
            return this.path;
        }
        
        public boolean isExistsCheck() {
            return this.existsCheck;
        }
        
        public boolean shouldExists() {
            return this.shouldExist;
        }
        
        @Override
        public Class<?> type(final Predicate.PredicateContext ctx) {
            return Void.class;
        }
        
        @Override
        public boolean isPathNode() {
            return true;
        }
        
        @Override
        public PathNode asPathNode() {
            return this;
        }
        
        public PathNode asExistsCheck(final boolean shouldExist) {
            return new PathNode(this.path, true, shouldExist);
        }
        
        @Override
        public String toString() {
            return (this.existsCheck && !this.shouldExist) ? Utils.concat("!", this.path.toString()) : this.path.toString();
        }
        
        public ValueNode evaluate(final Predicate.PredicateContext ctx) {
            if (this.isExistsCheck()) {
                try {
                    final Configuration c = Configuration.builder().jsonProvider(ctx.configuration().jsonProvider()).options(Option.REQUIRE_PROPERTIES).build();
                    final Object result = this.path.evaluate(ctx.item(), ctx.root(), c).getValue(false);
                    return (result == JsonProvider.UNDEFINED) ? ValueNodes.FALSE : ValueNodes.TRUE;
                }
                catch (final PathNotFoundException e) {
                    return ValueNodes.FALSE;
                }
            }
            try {
                Object res;
                if (ctx instanceof PredicateContextImpl) {
                    final PredicateContextImpl ctxi = (PredicateContextImpl)ctx;
                    res = ctxi.evaluate(this.path);
                }
                else {
                    final Object doc = this.path.isRootPath() ? ctx.root() : ctx.item();
                    res = this.path.evaluate(doc, ctx.root(), ctx.configuration()).getValue();
                }
                res = ctx.configuration().jsonProvider().unwrap(res);
                if (res instanceof Number) {
                    return ValueNode.createNumberNode(res.toString());
                }
                if (res instanceof String) {
                    return ValueNode.createStringNode(res.toString(), false);
                }
                if (res instanceof Boolean) {
                    return ValueNode.createBooleanNode(res.toString());
                }
                if (res instanceof OffsetDateTime) {
                    return ValueNode.createOffsetDateTimeNode(res.toString());
                }
                if (res == null) {
                    return ValueNodes.NULL_NODE;
                }
                if (ctx.configuration().jsonProvider().isArray(res)) {
                    return ValueNode.createJsonNode(ctx.configuration().mappingProvider().map(res, List.class, ctx.configuration()));
                }
                if (ctx.configuration().jsonProvider().isMap(res)) {
                    return ValueNode.createJsonNode(ctx.configuration().mappingProvider().map(res, Map.class, ctx.configuration()));
                }
                throw new JsonPathException("Could not convert " + res.getClass().toString() + ":" + res.toString() + " to a ValueNode");
            }
            catch (final PathNotFoundException e) {
                return ValueNodes.UNDEFINED;
            }
        }
    }
}
