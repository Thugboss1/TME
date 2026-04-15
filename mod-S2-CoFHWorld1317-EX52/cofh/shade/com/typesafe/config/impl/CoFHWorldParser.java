// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import java.util.LinkedHashMap;
import cofh.shade.com.typesafe.config.ConfigMergeable;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.ListIterator;
import java.util.LinkedList;
import java.util.Stack;
import java.util.Collection;
import java.util.Collections;
import java.io.Reader;
import cofh.shade.com.typesafe.config.ConfigSyntax;
import java.io.StringReader;
import cofh.shade.com.typesafe.config.ConfigValueType;
import cofh.shade.com.typesafe.config.ConfigException;
import java.util.ArrayList;
import java.util.List;
import cofh.shade.com.typesafe.config.ConfigIncludeContext;
import cofh.shade.com.typesafe.config.ConfigParseOptions;
import java.util.Iterator;
import cofh.shade.com.typesafe.config.ConfigOrigin;

public class CoFHWorldParser
{
    static ConfigOrigin apiOrigin;
    
    static AbstractConfigValue parse(final Iterator<Token> tokens, final ConfigOrigin origin, final ConfigParseOptions options, final ConfigIncludeContext includeContext) {
        final ParseContext context = new ParseContext(options.getSyntax(), origin, tokens, SimpleIncluder.makeFull(options.getIncluder()), includeContext);
        return context.parse();
    }
    
    private static void addPathText(final List<Element> buf, final boolean wasQuoted, final String newText) {
        final int i = wasQuoted ? -1 : newText.indexOf(46);
        final Element current = buf.get(buf.size() - 1);
        if (i < 0) {
            current.sb.append(newText);
            if (wasQuoted && current.sb.length() == 0) {
                current.canBeEmpty = true;
            }
        }
        else {
            current.sb.append(newText.substring(0, i));
            buf.add(new Element("", false));
            addPathText(buf, false, newText.substring(i + 1));
        }
    }
    
    private static Path parsePathExpression(final Iterator<Token> expression, final ConfigOrigin origin) {
        return parsePathExpression(expression, origin, null);
    }
    
    private static Path parsePathExpression(final Iterator<Token> expression, final ConfigOrigin origin, final String originalText) {
        final List<Element> buf = new ArrayList<Element>();
        buf.add(new Element("", false));
        if (!expression.hasNext()) {
            throw new ConfigException.BadPath(origin, originalText, "Expecting a field name or path here, but got nothing");
        }
        while (expression.hasNext()) {
            final Token t = expression.next();
            if (Tokens.isValueWithType(t, ConfigValueType.STRING)) {
                final AbstractConfigValue v = Tokens.getValue(t);
                final String s = v.transformToString();
                addPathText(buf, true, s);
            }
            else {
                if (t == Tokens.END) {
                    continue;
                }
                String text;
                if (Tokens.isValue(t)) {
                    final AbstractConfigValue v2 = Tokens.getValue(t);
                    text = v2.transformToString();
                }
                else {
                    if (!Tokens.isUnquotedText(t)) {
                        throw new ConfigException.BadPath(origin, originalText, "Token not allowed in path expression: " + t + " (you can double-quote this token if you really want it here)");
                    }
                    text = Tokens.getUnquotedText(t);
                }
                addPathText(buf, false, text);
            }
        }
        final PathBuilder pb = new PathBuilder();
        for (final Element e : buf) {
            if (e.sb.length() == 0 && !e.canBeEmpty) {
                throw new ConfigException.BadPath(origin, originalText, "path has a leading, trailing, or two adjacent period '.' (use quoted \"\" empty string if you want an empty element)");
            }
            pb.appendKey(e.sb.toString());
        }
        return pb.result();
    }
    
    static Path parsePath(final String path) {
        final Path speculated = speculativeFastParsePath(path);
        if (speculated != null) {
            return speculated;
        }
        final StringReader reader = new StringReader(path);
        try {
            final Iterator<Token> tokens = Tokenizer.tokenize(CoFHWorldParser.apiOrigin, reader, ConfigSyntax.CONF);
            tokens.next();
            return parsePathExpression(tokens, CoFHWorldParser.apiOrigin, path);
        }
        finally {
            reader.close();
        }
    }
    
    private static boolean hasUnsafeChars(final String s) {
        for (int i = 0; i < s.length(); ++i) {
            final char c = s.charAt(i);
            if (!Character.isLetter(c) && c != '.') {
                return true;
            }
        }
        return false;
    }
    
    private static void appendPathString(final PathBuilder pb, final String s) {
        final int splitAt = s.indexOf(46);
        if (splitAt < 0) {
            pb.appendKey(s);
        }
        else {
            pb.appendKey(s.substring(0, splitAt));
            appendPathString(pb, s.substring(splitAt + 1));
        }
    }
    
    private static Path speculativeFastParsePath(final String path) {
        final String s = ConfigImplUtil.unicodeTrim(path);
        if (s.isEmpty()) {
            return null;
        }
        if (hasUnsafeChars(s)) {
            return null;
        }
        if (s.startsWith(".") || s.endsWith(".") || s.contains("..")) {
            return null;
        }
        final PathBuilder pb = new PathBuilder();
        appendPathString(pb, s);
        return pb.result();
    }
    
    static {
        CoFHWorldParser.apiOrigin = SimpleConfigOrigin.newSimple("path parameter");
    }
    
    private static final class TokenWithComments
    {
        final Token token;
        final List<Token> comments;
        
        TokenWithComments(final Token token, final List<Token> comments) {
            this.token = token;
            this.comments = comments;
            if (Tokens.isComment(token)) {
                throw new ConfigException.BugOrBroken("tried to annotate a comment with a comment");
            }
        }
        
        TokenWithComments(final Token token) {
            this(token, Collections.emptyList());
        }
        
        TokenWithComments removeAll() {
            if (this.comments.isEmpty()) {
                return this;
            }
            return new TokenWithComments(this.token);
        }
        
        TokenWithComments prepend(final List<Token> earlier) {
            if (earlier.isEmpty()) {
                return this;
            }
            if (this.comments.isEmpty()) {
                return new TokenWithComments(this.token, earlier);
            }
            final List<Token> merged = new ArrayList<Token>();
            merged.addAll(earlier);
            merged.addAll(this.comments);
            return new TokenWithComments(this.token, merged);
        }
        
        TokenWithComments add(final Token after) {
            if (this.comments.isEmpty()) {
                return new TokenWithComments(this.token, Collections.singletonList(after));
            }
            final List<Token> merged = new ArrayList<Token>();
            merged.addAll(this.comments);
            merged.add(after);
            return new TokenWithComments(this.token, merged);
        }
        
        SimpleConfigOrigin prependComments(final SimpleConfigOrigin origin) {
            if (this.comments.isEmpty()) {
                return origin;
            }
            final List<String> newComments = new ArrayList<String>();
            for (final Token c : this.comments) {
                newComments.add(Tokens.getCommentText(c));
            }
            return origin.prependComments(newComments);
        }
        
        SimpleConfigOrigin appendComments(final SimpleConfigOrigin origin) {
            if (this.comments.isEmpty()) {
                return origin;
            }
            final List<String> newComments = new ArrayList<String>();
            for (final Token c : this.comments) {
                newComments.add(Tokens.getCommentText(c));
            }
            return origin.appendComments(newComments);
        }
        
        @Override
        public String toString() {
            return this.token.toString();
        }
    }
    
    private static final class ParseContext
    {
        private int lineNumber;
        private final Stack<TokenWithComments> buffer;
        private final Iterator<Token> tokens;
        private final FullIncluder includer;
        private final ConfigIncludeContext includeContext;
        private final ConfigSyntax flavor;
        private final ConfigOrigin baseOrigin;
        private final LinkedList<Path> pathStack;
        int equalsCount;
        int arrayCount;
        
        ParseContext(final ConfigSyntax flavor, final ConfigOrigin origin, final Iterator<Token> tokens, final FullIncluder includer, final ConfigIncludeContext includeContext) {
            this.lineNumber = 1;
            this.buffer = new Stack<TokenWithComments>();
            this.tokens = tokens;
            this.flavor = flavor;
            this.baseOrigin = origin;
            this.includer = includer;
            this.includeContext = includeContext;
            this.pathStack = new LinkedList<Path>();
            this.equalsCount = 0;
            this.arrayCount = 0;
        }
        
        private static boolean attractsTrailingComments(final Token token) {
            return !Tokens.isNewline(token) && token != Tokens.START && token != Tokens.OPEN_CURLY && token != Tokens.OPEN_SQUARE && token != Tokens.END;
        }
        
        private static boolean attractsLeadingComments(final Token token) {
            return !Tokens.isNewline(token) && token != Tokens.START && token != Tokens.CLOSE_CURLY && token != Tokens.CLOSE_SQUARE && token != Tokens.END;
        }
        
        private void consolidateCommentBlock(final Token commentToken) {
            final List<Token> newlines = new ArrayList<Token>();
            final List<Token> comments = new ArrayList<Token>();
            Token previous = null;
            Token next = commentToken;
            while (true) {
                if (Tokens.isNewline(next)) {
                    if (previous != null && Tokens.isNewline(previous)) {
                        comments.clear();
                    }
                    newlines.add(next);
                }
                else {
                    if (!Tokens.isComment(next)) {
                        break;
                    }
                    comments.add(next);
                }
                previous = next;
                next = this.tokens.next();
            }
            if (!attractsLeadingComments(next)) {
                comments.clear();
            }
            this.buffer.push(new TokenWithComments(next, comments));
            final ListIterator<Token> li = newlines.listIterator(newlines.size());
            while (li.hasPrevious()) {
                this.buffer.push(new TokenWithComments(li.previous()));
            }
        }
        
        private TokenWithComments popTokenWithoutTrailingComment() {
            if (!this.buffer.isEmpty()) {
                return this.buffer.pop();
            }
            final Token t = this.tokens.next();
            if (Tokens.isComment(t)) {
                this.consolidateCommentBlock(t);
                return this.buffer.pop();
            }
            return new TokenWithComments(t);
        }
        
        private TokenWithComments popToken() {
            final TokenWithComments withPrecedingComments = this.popTokenWithoutTrailingComment();
            if (!attractsTrailingComments(withPrecedingComments.token)) {
                return withPrecedingComments;
            }
            if (this.buffer.isEmpty()) {
                final Token after = this.tokens.next();
                if (Tokens.isComment(after)) {
                    return withPrecedingComments.add(after);
                }
                this.buffer.push(new TokenWithComments(after));
                return withPrecedingComments;
            }
            else {
                if (Tokens.isComment(this.buffer.peek().token)) {
                    throw new ConfigException.BugOrBroken("comment token should not have been in buffer: " + this.buffer);
                }
                return withPrecedingComments;
            }
        }
        
        private TokenWithComments nextToken() {
            TokenWithComments withComments = null;
            withComments = this.popToken();
            final Token t = withComments.token;
            if (Tokens.isProblem(t)) {
                final ConfigOrigin origin = t.origin();
                String message = Tokens.getProblemMessage(t);
                final Throwable cause = Tokens.getProblemCause(t);
                final boolean suggestQuotes = Tokens.getProblemSuggestQuotes(t);
                if (suggestQuotes) {
                    message = this.addQuoteSuggestion(t.toString(), message);
                }
                else {
                    message = this.addKeyName(message);
                }
                throw new ConfigException.Parse(origin, message, cause);
            }
            if (this.flavor == ConfigSyntax.JSON) {
                if (Tokens.isUnquotedText(t)) {
                    throw this.parseError(this.addKeyName("Token not allowed in valid JSON: '" + Tokens.getUnquotedText(t) + "'"));
                }
                if (Tokens.isSubstitution(t)) {
                    throw this.parseError(this.addKeyName("Substitutions (${} syntax) not allowed in JSON"));
                }
            }
            return withComments;
        }
        
        private void putBack(final TokenWithComments token) {
            if (Tokens.isComment(token.token)) {
                throw new ConfigException.BugOrBroken("comment token should have been stripped before it was available to put back");
            }
            this.buffer.push(token);
        }
        
        private TokenWithComments nextTokenIgnoringNewline() {
            TokenWithComments t;
            for (t = this.nextToken(); Tokens.isNewline(t.token); t = this.nextToken()) {
                this.lineNumber = t.token.lineNumber() + 1;
            }
            final int newNumber = t.token.lineNumber();
            if (newNumber >= 0) {
                this.lineNumber = newNumber;
            }
            return t;
        }
        
        private AbstractConfigValue addAnyCommentsAfterAnyComma(final AbstractConfigValue v) {
            final TokenWithComments t = this.nextToken();
            if (t.token == Tokens.COMMA) {
                this.putBack(t.removeAll());
                return v.withOrigin(t.appendComments(v.origin()));
            }
            this.putBack(t);
            return v;
        }
        
        private boolean checkElementSeparator() {
            if (this.flavor == ConfigSyntax.JSON) {
                final TokenWithComments t = this.nextTokenIgnoringNewline();
                if (t.token == Tokens.COMMA) {
                    return true;
                }
                this.putBack(t);
                return false;
            }
            else {
                boolean sawSeparatorOrNewline = false;
                TokenWithComments t2;
                for (t2 = this.nextToken(); Tokens.isNewline(t2.token); t2 = this.nextToken()) {
                    this.lineNumber = t2.token.lineNumber() + 1;
                    sawSeparatorOrNewline = true;
                }
                if (t2.token == Tokens.COMMA) {
                    return true;
                }
                this.putBack(t2);
                return sawSeparatorOrNewline;
            }
        }
        
        private static SubstitutionExpression tokenToSubstitutionExpression(final Token valueToken) {
            final List<Token> expression = Tokens.getSubstitutionPathExpression(valueToken);
            final Path path = parsePathExpression(expression.iterator(), valueToken.origin());
            final boolean optional = Tokens.getSubstitutionOptional(valueToken);
            return new SubstitutionExpression(path, optional);
        }
        
        private void consolidateValueTokens() {
            if (this.flavor == ConfigSyntax.JSON) {
                return;
            }
            List<AbstractConfigValue> values = null;
            TokenWithComments t = this.nextTokenIgnoringNewline();
            while (true) {
                AbstractConfigValue v = null;
                if (Tokens.isValue(t.token) || Tokens.isUnquotedText(t.token) || Tokens.isSubstitution(t.token) || t.token == Tokens.OPEN_CURLY || t.token == Tokens.OPEN_SQUARE) {
                    v = this.parseValue(t);
                    if (v == null) {
                        throw new ConfigException.BugOrBroken("no value");
                    }
                    if (values == null) {
                        values = new ArrayList<AbstractConfigValue>();
                    }
                    values.add(v);
                    t = this.nextToken();
                }
                else {
                    this.putBack(t);
                    if (values == null) {
                        return;
                    }
                    final AbstractConfigValue consolidated = ConfigConcatenation.concatenate(values);
                    this.putBack(new TokenWithComments(Tokens.newValue(consolidated)));
                }
            }
        }
        
        private SimpleConfigOrigin lineOrigin() {
            return ((SimpleConfigOrigin)this.baseOrigin).setLineNumber(this.lineNumber);
        }
        
        private ConfigException parseError(final String message) {
            return this.parseError(message, null);
        }
        
        private ConfigException parseError(final String message, final Throwable cause) {
            return new ConfigException.Parse(this.lineOrigin(), message, cause);
        }
        
        private String previousFieldName(final Path lastPath) {
            if (lastPath != null) {
                return lastPath.render();
            }
            if (this.pathStack.isEmpty()) {
                return null;
            }
            return this.pathStack.peek().render();
        }
        
        private Path fullCurrentPath() {
            if (this.pathStack.isEmpty()) {
                throw new ConfigException.BugOrBroken("Bug in parser; tried to get current path when at root");
            }
            return new Path(this.pathStack.descendingIterator());
        }
        
        private String previousFieldName() {
            return this.previousFieldName(null);
        }
        
        private String addKeyName(final String message) {
            final String previousFieldName = this.previousFieldName();
            if (previousFieldName != null) {
                return "in value for key '" + previousFieldName + "': " + message;
            }
            return message;
        }
        
        private String addQuoteSuggestion(final String badToken, final String message) {
            return this.addQuoteSuggestion(null, this.equalsCount > 0, badToken, message);
        }
        
        private String addQuoteSuggestion(final Path lastPath, final boolean insideEquals, final String badToken, final String message) {
            final String previousFieldName = this.previousFieldName(lastPath);
            String part;
            if (badToken.equals(Tokens.END.toString())) {
                if (previousFieldName == null) {
                    return message;
                }
                part = message + " (if you intended '" + previousFieldName + "' to be part of a value, instead of a key, try adding double quotes around the whole value";
            }
            else if (previousFieldName != null) {
                part = message + " (if you intended " + badToken + " to be part of the value for '" + previousFieldName + "', try enclosing the value in double quotes";
            }
            else {
                part = message + " (if you intended " + badToken + " to be part of a key or string value, try enclosing the key or value in double quotes";
            }
            if (insideEquals) {
                return part + ", or you may be able to rename the file .properties rather than .conf)";
            }
            return part + ")";
        }
        
        private AbstractConfigValue parseValue(final TokenWithComments t) {
            final int startingArrayCount = this.arrayCount;
            final int startingEqualsCount = this.equalsCount;
            AbstractConfigValue v;
            if (Tokens.isValue(t.token)) {
                v = Tokens.getValue(t.token);
            }
            else if (Tokens.isUnquotedText(t.token)) {
                v = new ConfigString(t.token.origin(), Tokens.getUnquotedText(t.token));
            }
            else if (Tokens.isSubstitution(t.token)) {
                v = new ConfigReference(t.token.origin(), tokenToSubstitutionExpression(t.token));
            }
            else if (t.token == Tokens.OPEN_CURLY) {
                v = this.parseObject(true);
            }
            else {
                if (t.token != Tokens.OPEN_SQUARE) {
                    throw this.parseError(this.addQuoteSuggestion(t.token.toString(), "Expecting a value but got wrong token: " + t.token));
                }
                v = this.parseArray();
            }
            v = v.withOrigin(t.prependComments(v.origin()));
            if (this.arrayCount != startingArrayCount) {
                throw new ConfigException.BugOrBroken("Bug in config parser: unbalanced array count");
            }
            if (this.equalsCount != startingEqualsCount) {
                throw new ConfigException.BugOrBroken("Bug in config parser: unbalanced equals count");
            }
            return v;
        }
        
        private static AbstractConfigObject createValueUnderPath(final Path path, final AbstractConfigValue value) {
            final List<String> keys = new ArrayList<String>();
            String key = path.first();
            for (Path remaining = path.remainder(); key != null; key = remaining.first(), remaining = remaining.remainder()) {
                keys.add(key);
                if (remaining == null) {
                    break;
                }
            }
            final ListIterator<String> i = keys.listIterator(keys.size());
            final String deepest = i.previous();
            AbstractConfigObject o = new CoFHConfigObject(value.origin().setComments(null), Collections.singletonMap(deepest, value));
            while (i.hasPrevious()) {
                final Map<String, AbstractConfigValue> m = (Map<String, AbstractConfigValue>)Collections.singletonMap(i.previous(), o);
                o = new CoFHConfigObject(value.origin().setComments(null), m);
            }
            return o;
        }
        
        private Path parseKey(final TokenWithComments token) {
            if (this.flavor == ConfigSyntax.JSON) {
                if (Tokens.isValueWithType(token.token, ConfigValueType.STRING)) {
                    final String key = (String)Tokens.getValue(token.token).unwrapped();
                    return Path.newKey(key);
                }
                throw this.parseError(this.addKeyName("Expecting close brace } or a field name here, got " + token));
            }
            else {
                final List<Token> expression = new ArrayList<Token>();
                TokenWithComments t;
                for (t = token; Tokens.isValue(t.token) || Tokens.isUnquotedText(t.token); t = this.nextToken()) {
                    expression.add(t.token);
                }
                if (expression.isEmpty()) {
                    throw this.parseError(this.addKeyName("expecting a close brace or a field name here, got " + t));
                }
                this.putBack(t);
                return parsePathExpression(expression.iterator(), this.lineOrigin());
            }
        }
        
        private static boolean isIncludeKeyword(final Token t) {
            return Tokens.isUnquotedText(t) && Tokens.getUnquotedText(t).equals("include");
        }
        
        private static boolean isUnquotedWhitespace(final Token t) {
            if (!Tokens.isUnquotedText(t)) {
                return false;
            }
            final String s = Tokens.getUnquotedText(t);
            for (int i = 0; i < s.length(); ++i) {
                final char c = s.charAt(i);
                if (!ConfigImplUtil.isWhitespace(c)) {
                    return false;
                }
            }
            return true;
        }
        
        private void parseInclude(final Map<String, AbstractConfigValue> values) {
            TokenWithComments t;
            for (t = this.nextTokenIgnoringNewline(); isUnquotedWhitespace(t.token); t = this.nextTokenIgnoringNewline()) {}
            AbstractConfigObject obj;
            if (Tokens.isUnquotedText(t.token)) {
                final String kind = Tokens.getUnquotedText(t.token);
                if (!kind.equals("url(")) {
                    if (!kind.equals("file(")) {
                        if (!kind.equals("classpath(")) {
                            throw this.parseError("expecting include parameter to be quoted filename, file(), classpath(), or url(). No spaces are allowed before the open paren. Not expecting: " + t);
                        }
                    }
                }
                for (t = this.nextTokenIgnoringNewline(); isUnquotedWhitespace(t.token); t = this.nextTokenIgnoringNewline()) {}
                if (!Tokens.isValueWithType(t.token, ConfigValueType.STRING)) {
                    throw this.parseError("expecting a quoted string inside file(), classpath(), or url(), rather than: " + t);
                }
                final String name = (String)Tokens.getValue(t.token).unwrapped();
                for (t = this.nextTokenIgnoringNewline(); isUnquotedWhitespace(t.token); t = this.nextTokenIgnoringNewline()) {}
                if (!Tokens.isUnquotedText(t.token) || !Tokens.getUnquotedText(t.token).equals(")")) {
                    throw this.parseError("expecting a close parentheses ')' here, not: " + t);
                }
                if (kind.equals("url(")) {
                    URL url;
                    try {
                        url = new URL(name);
                    }
                    catch (final MalformedURLException e) {
                        throw this.parseError("include url() specifies an invalid URL: " + name, e);
                    }
                    obj = (AbstractConfigObject)this.includer.includeURL(this.includeContext, url);
                }
                else if (kind.equals("file(")) {
                    obj = (AbstractConfigObject)this.includer.includeFile(this.includeContext, new File(name));
                }
                else {
                    if (!kind.equals("classpath(")) {
                        throw new ConfigException.BugOrBroken("should not be reached");
                    }
                    obj = (AbstractConfigObject)this.includer.includeResources(this.includeContext, name);
                }
            }
            else {
                if (!Tokens.isValueWithType(t.token, ConfigValueType.STRING)) {
                    throw this.parseError("include keyword is not followed by a quoted string, but by: " + t);
                }
                final String name2 = (String)Tokens.getValue(t.token).unwrapped();
                obj = (AbstractConfigObject)this.includer.include(this.includeContext, name2);
            }
            if (this.arrayCount > 0 && obj.resolveStatus() != ResolveStatus.RESOLVED) {
                throw this.parseError("Due to current limitations of the config parser, when an include statement is nested inside a list value, ${} substitutions inside the included file cannot be resolved correctly. Either move the include outside of the list value or remove the ${} statements from the included file.");
            }
            if (!this.pathStack.isEmpty()) {
                final Path prefix = this.fullCurrentPath();
                obj = obj.relativized(prefix);
            }
            for (final String key : ((Map<String, V>)obj).keySet()) {
                final AbstractConfigValue v = obj.get(key);
                final AbstractConfigValue existing = values.get(key);
                if (existing != null) {
                    values.put(key, v.withFallback((ConfigMergeable)existing));
                }
                else {
                    values.put(key, v);
                }
            }
        }
        
        private boolean isKeyValueSeparatorToken(final Token t) {
            if (this.flavor == ConfigSyntax.JSON) {
                return t == Tokens.COLON;
            }
            return t == Tokens.COLON || t == Tokens.EQUALS || t == Tokens.PLUS_EQUALS;
        }
        
        private AbstractConfigObject parseObject(final boolean hadOpenCurly) {
            final Map<String, AbstractConfigValue> values = new LinkedHashMap<String, AbstractConfigValue>();
            SimpleConfigOrigin objectOrigin = this.lineOrigin();
            boolean afterComma = false;
            Path lastPath = null;
            boolean lastInsideEquals = false;
            while (true) {
                TokenWithComments t = this.nextTokenIgnoringNewline();
                if (t.token == Tokens.CLOSE_CURLY) {
                    if (this.flavor == ConfigSyntax.JSON && afterComma) {
                        throw this.parseError(this.addQuoteSuggestion(t.toString(), "expecting a field name after a comma, got a close brace } instead"));
                    }
                    if (!hadOpenCurly) {
                        throw this.parseError(this.addQuoteSuggestion(t.toString(), "unbalanced close brace '}' with no open brace"));
                    }
                    objectOrigin = t.appendComments(objectOrigin);
                    break;
                }
                else {
                    if (t.token == Tokens.END && !hadOpenCurly) {
                        this.putBack(t);
                        break;
                    }
                    if (this.flavor != ConfigSyntax.JSON && isIncludeKeyword(t.token)) {
                        this.parseInclude(values);
                        afterComma = false;
                    }
                    else {
                        final TokenWithComments keyToken = t;
                        final Path path = this.parseKey(keyToken);
                        final TokenWithComments afterKey = this.nextTokenIgnoringNewline();
                        boolean insideEquals = false;
                        this.pathStack.push(path);
                        if (afterKey.token == Tokens.PLUS_EQUALS) {
                            if (this.arrayCount > 0) {
                                throw this.parseError("Due to current limitations of the config parser, += does not work nested inside a list. += expands to a ${} substitution and the path in ${} cannot currently refer to list elements. You might be able to move the += outside of the list and then refer to it from inside the list with ${}.");
                            }
                            ++this.arrayCount;
                        }
                        TokenWithComments valueToken;
                        if (this.flavor == ConfigSyntax.CONF && afterKey.token == Tokens.OPEN_CURLY) {
                            valueToken = afterKey;
                        }
                        else {
                            if (!this.isKeyValueSeparatorToken(afterKey.token)) {
                                throw this.parseError(this.addQuoteSuggestion(afterKey.toString(), "Key '" + path.render() + "' may not be followed by token: " + afterKey));
                            }
                            if (afterKey.token == Tokens.EQUALS) {
                                insideEquals = true;
                                ++this.equalsCount;
                            }
                            this.consolidateValueTokens();
                            valueToken = this.nextTokenIgnoringNewline();
                            valueToken = valueToken.prepend(afterKey.comments);
                        }
                        AbstractConfigValue newValue = this.parseValue(valueToken.prepend(keyToken.comments));
                        if (afterKey.token == Tokens.PLUS_EQUALS) {
                            --this.arrayCount;
                            final List<AbstractConfigValue> concat = new ArrayList<AbstractConfigValue>(2);
                            final AbstractConfigValue previousRef = new ConfigReference(newValue.origin(), new SubstitutionExpression(this.fullCurrentPath(), true));
                            final AbstractConfigValue list = new SimpleConfigList(newValue.origin(), Collections.singletonList(newValue));
                            concat.add(previousRef);
                            concat.add(list);
                            newValue = ConfigConcatenation.concatenate(concat);
                        }
                        newValue = this.addAnyCommentsAfterAnyComma(newValue);
                        lastPath = this.pathStack.pop();
                        if (insideEquals) {
                            --this.equalsCount;
                        }
                        lastInsideEquals = insideEquals;
                        final String key = path.first();
                        final Path remaining = path.remainder();
                        if (remaining == null) {
                            final AbstractConfigValue existing = values.get(key);
                            if (existing != null) {
                                if (this.flavor == ConfigSyntax.JSON) {
                                    throw this.parseError("JSON does not allow duplicate fields: '" + key + "' was already seen at " + existing.origin().description());
                                }
                                newValue = newValue.withFallback((ConfigMergeable)existing);
                            }
                            values.put(key, newValue);
                        }
                        else {
                            if (this.flavor == ConfigSyntax.JSON) {
                                throw new ConfigException.BugOrBroken("somehow got multi-element path in JSON mode");
                            }
                            AbstractConfigObject obj = createValueUnderPath(remaining, newValue);
                            final AbstractConfigValue existing2 = values.get(key);
                            if (existing2 != null) {
                                obj = obj.withFallback(existing2);
                            }
                            values.put(key, obj);
                        }
                        afterComma = false;
                    }
                    if (this.checkElementSeparator()) {
                        afterComma = true;
                    }
                    else {
                        t = this.nextTokenIgnoringNewline();
                        if (t.token == Tokens.CLOSE_CURLY) {
                            if (!hadOpenCurly) {
                                throw this.parseError(this.addQuoteSuggestion(lastPath, lastInsideEquals, t.toString(), "unbalanced close brace '}' with no open brace"));
                            }
                            objectOrigin = t.appendComments(objectOrigin);
                            break;
                        }
                        else {
                            if (hadOpenCurly) {
                                throw this.parseError(this.addQuoteSuggestion(lastPath, lastInsideEquals, t.toString(), "Expecting close brace } or a comma, got " + t));
                            }
                            if (t.token == Tokens.END) {
                                this.putBack(t);
                                break;
                            }
                            throw this.parseError(this.addQuoteSuggestion(lastPath, lastInsideEquals, t.toString(), "Expecting end of input or a comma, got " + t));
                        }
                    }
                }
            }
            return new CoFHConfigObject(objectOrigin, values);
        }
        
        private SimpleConfigList parseArray() {
            ++this.arrayCount;
            final SimpleConfigOrigin arrayOrigin = this.lineOrigin();
            final List<AbstractConfigValue> values = new ArrayList<AbstractConfigValue>();
            this.consolidateValueTokens();
            TokenWithComments t = this.nextTokenIgnoringNewline();
            if (t.token == Tokens.CLOSE_SQUARE) {
                --this.arrayCount;
                return new SimpleConfigList(t.appendComments(arrayOrigin), Collections.emptyList());
            }
            if (!Tokens.isValue(t.token) && t.token != Tokens.OPEN_CURLY && t.token != Tokens.OPEN_SQUARE) {
                throw this.parseError(this.addKeyName("List should have ] or a first element after the open [, instead had token: " + t + " (if you want " + t + " to be part of a string value, then double-quote it)"));
            }
            AbstractConfigValue v = this.parseValue(t);
            v = this.addAnyCommentsAfterAnyComma(v);
            values.add(v);
            while (this.checkElementSeparator()) {
                this.consolidateValueTokens();
                t = this.nextTokenIgnoringNewline();
                if (Tokens.isValue(t.token) || t.token == Tokens.OPEN_CURLY || t.token == Tokens.OPEN_SQUARE) {
                    v = this.parseValue(t);
                    v = this.addAnyCommentsAfterAnyComma(v);
                    values.add(v);
                }
                else {
                    if (this.flavor == ConfigSyntax.JSON || t.token != Tokens.CLOSE_SQUARE) {
                        throw this.parseError(this.addKeyName("List should have had new element after a comma, instead had token: " + t + " (if you want the comma or " + t + " to be part of a string value, then double-quote it)"));
                    }
                    this.putBack(t);
                }
            }
            t = this.nextTokenIgnoringNewline();
            if (t.token == Tokens.CLOSE_SQUARE) {
                --this.arrayCount;
                return new SimpleConfigList(t.appendComments(arrayOrigin), values);
            }
            throw this.parseError(this.addKeyName("List should have ended with ] or had a comma, instead had token: " + t + " (if you want " + t + " to be part of a string value, then double-quote it)"));
        }
        
        AbstractConfigValue parse() {
            TokenWithComments t = this.nextTokenIgnoringNewline();
            if (t.token != Tokens.START) {
                throw new ConfigException.BugOrBroken("token stream did not begin with START, had " + t);
            }
            t = this.nextTokenIgnoringNewline();
            AbstractConfigValue result = null;
            if (t.token == Tokens.OPEN_CURLY || t.token == Tokens.OPEN_SQUARE) {
                result = this.parseValue(t);
            }
            else if (this.flavor == ConfigSyntax.JSON) {
                if (t.token == Tokens.END) {
                    throw this.parseError("Empty document");
                }
                throw this.parseError("Document must have an object or array at root, unexpected token: " + t);
            }
            else {
                this.putBack(t);
                result = this.parseObject(false);
            }
            t = this.nextTokenIgnoringNewline();
            if (t.token == Tokens.END) {
                return result;
            }
            throw this.parseError("Document has trailing tokens after first object or array: " + t);
        }
    }
    
    static class Element
    {
        StringBuilder sb;
        boolean canBeEmpty;
        
        Element(final String initial, final boolean canBeEmpty) {
            this.canBeEmpty = canBeEmpty;
            this.sb = new StringBuilder(initial);
        }
        
        @Override
        public String toString() {
            return "Element(" + this.sb.toString() + "," + this.canBeEmpty + ")";
        }
    }
}
