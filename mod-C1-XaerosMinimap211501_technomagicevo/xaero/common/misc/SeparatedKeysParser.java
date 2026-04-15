// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.misc;

import java.text.ParseException;
import java.util.ArrayList;
import java.text.StringCharacterIterator;
import java.util.function.Predicate;

public class SeparatedKeysParser
{
    private Predicate<Character> isSeparator;
    private Predicate<Character> quotePredicate;
    
    public SeparatedKeysParser(final Predicate<Character> isSeparator) {
        this.isSeparator = isSeparator;
        this.quotePredicate = new Predicate<Character>() {
            @Override
            public boolean test(final Character t) {
                return t == '\'';
            }
        };
    }
    
    public String[] parseKeys(final String keysString) throws ParseException {
        final StringCharacterIterator sci = new StringCharacterIterator(keysString);
        final StringBuilder keyBuilder = new StringBuilder(64);
        final ArrayList<String> keysBuilder = new ArrayList<String>();
        final Predicate<Character> isSeparator = this.isSeparator;
        boolean findSeparator = false;
        char c;
        while ((c = sci.current()) != '\uffff') {
            if (keyBuilder.length() != 0 || c != ' ') {
                if (isSeparator.test(c)) {
                    if (!findSeparator) {
                        keysBuilder.add(keyBuilder.toString());
                        keyBuilder.setLength(0);
                    }
                    else {
                        findSeparator = false;
                    }
                }
                else {
                    if (findSeparator) {
                        this.throwError(c, sci.getIndex(), keysString);
                    }
                    if (c == '\'') {
                        if (keyBuilder.length() != 0) {
                            this.throwError('\'', sci.getIndex(), keysString);
                        }
                        sci.next();
                        keysBuilder.add(this.parseKeyUntilChar(keyBuilder, sci, this.quotePredicate, keysString));
                        keyBuilder.setLength(0);
                        findSeparator = true;
                    }
                    else {
                        keyBuilder.append(c);
                    }
                }
            }
            sci.next();
        }
        if (keyBuilder.length() > 0) {
            keysBuilder.add(keyBuilder.toString());
        }
        return keysBuilder.toArray(new String[0]);
    }
    
    private String parseKeyUntilChar(final StringBuilder keyBuilder, final StringCharacterIterator sci, final Predicate<Character> isEnd, final String keysString) throws ParseException {
        keyBuilder.setLength(0);
        char c;
        while ((c = sci.current()) != '\uffff') {
            if (c == '\\') {
                keyBuilder.append(sci.next());
            }
            else {
                if (isEnd.test(c)) {
                    break;
                }
                keyBuilder.append(c);
            }
            sci.next();
        }
        if (!isEnd.test(c)) {
            this.throwError(c, sci.getIndex(), keysString);
        }
        return keyBuilder.toString();
    }
    
    private void throwError(final char unexpected, final int position, final String keysString) throws ParseException {
        throw new ParseException(String.format("Unexpected \"%s\" at position %d in \"%s\"!", unexpected, position, keysString), position);
    }
}
