// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal;

import de.keksuccino.konkrete.json.jsonpath.InvalidPathException;

public class CharacterIndex
{
    private static final char OPEN_PARENTHESIS = '(';
    private static final char CLOSE_PARENTHESIS = ')';
    private static final char CLOSE_SQUARE_BRACKET = ']';
    private static final char SPACE = ' ';
    private static final char ESCAPE = '\\';
    private static final char SINGLE_QUOTE = '\'';
    private static final char DOUBLE_QUOTE = '\"';
    private static final char MINUS = '-';
    private static final char PERIOD = '.';
    private static final char REGEX = '/';
    private static final char SCI_E = 'E';
    private static final char SCI_e = 'e';
    private final CharSequence charSequence;
    private int position;
    private int endPosition;
    
    public CharacterIndex(final CharSequence charSequence) {
        this.charSequence = charSequence;
        this.position = 0;
        this.endPosition = charSequence.length() - 1;
    }
    
    public int length() {
        return this.endPosition + 1;
    }
    
    public char charAt(final int idx) {
        return this.charSequence.charAt(idx);
    }
    
    public char currentChar() {
        return this.charSequence.charAt(this.position);
    }
    
    public boolean currentCharIs(final char c) {
        return this.charSequence.charAt(this.position) == c;
    }
    
    public boolean lastCharIs(final char c) {
        return this.charSequence.charAt(this.endPosition) == c;
    }
    
    public boolean nextCharIs(final char c) {
        return this.inBounds(this.position + 1) && this.charSequence.charAt(this.position + 1) == c;
    }
    
    public int incrementPosition(final int charCount) {
        return this.setPosition(this.position + charCount);
    }
    
    public int decrementEndPosition(final int charCount) {
        return this.setEndPosition(this.endPosition - charCount);
    }
    
    public int setPosition(final int newPosition) {
        return this.position = newPosition;
    }
    
    private int setEndPosition(final int newPosition) {
        return this.endPosition = newPosition;
    }
    
    public int position() {
        return this.position;
    }
    
    public int indexOfClosingSquareBracket(final int startPosition) {
        for (int readPosition = startPosition; this.inBounds(readPosition); ++readPosition) {
            if (this.charAt(readPosition) == ']') {
                return readPosition;
            }
        }
        return -1;
    }
    
    public int indexOfMatchingCloseChar(final int startPosition, final char openChar, final char closeChar, final boolean skipStrings, final boolean skipRegex) {
        if (this.charAt(startPosition) != openChar) {
            throw new InvalidPathException("Expected " + openChar + " but found " + this.charAt(startPosition));
        }
        int opened = 1;
        for (int readPosition = startPosition + 1; this.inBounds(readPosition); ++readPosition) {
            if (skipStrings) {
                final char quoteChar = this.charAt(readPosition);
                if (quoteChar == '\'' || quoteChar == '\"') {
                    readPosition = this.nextIndexOfUnescaped(readPosition, quoteChar);
                    if (readPosition == -1) {
                        throw new InvalidPathException("Could not find matching close quote for " + quoteChar + " when parsing : " + (Object)this.charSequence);
                    }
                    ++readPosition;
                }
            }
            if (skipRegex && this.charAt(readPosition) == '/') {
                readPosition = this.nextIndexOfUnescaped(readPosition, '/');
                if (readPosition == -1) {
                    throw new InvalidPathException("Could not find matching close for / when parsing regex in : " + (Object)this.charSequence);
                }
                ++readPosition;
            }
            if (this.charAt(readPosition) == openChar) {
                ++opened;
            }
            if (this.charAt(readPosition) == closeChar && --opened == 0) {
                return readPosition;
            }
        }
        return -1;
    }
    
    public int indexOfClosingBracket(final int startPosition, final boolean skipStrings, final boolean skipRegex) {
        return this.indexOfMatchingCloseChar(startPosition, '(', ')', skipStrings, skipRegex);
    }
    
    public int indexOfNextSignificantChar(final char c) {
        return this.indexOfNextSignificantChar(this.position, c);
    }
    
    public int indexOfNextSignificantChar(final int startPosition, final char c) {
        int readPosition;
        for (readPosition = startPosition + 1; !this.isOutOfBounds(readPosition) && this.charAt(readPosition) == ' '; ++readPosition) {}
        if (this.charAt(readPosition) == c) {
            return readPosition;
        }
        return -1;
    }
    
    public int nextIndexOf(final char c) {
        return this.nextIndexOf(this.position + 1, c);
    }
    
    public int nextIndexOf(final int startPosition, final char c) {
        for (int readPosition = startPosition; !this.isOutOfBounds(readPosition); ++readPosition) {
            if (this.charAt(readPosition) == c) {
                return readPosition;
            }
        }
        return -1;
    }
    
    public int nextIndexOfUnescaped(final char c) {
        return this.nextIndexOfUnescaped(this.position, c);
    }
    
    public int nextIndexOfUnescaped(final int startPosition, final char c) {
        int readPosition = startPosition + 1;
        boolean inEscape = false;
        while (!this.isOutOfBounds(readPosition)) {
            if (inEscape) {
                inEscape = false;
            }
            else if ('\\' == this.charAt(readPosition)) {
                inEscape = true;
            }
            else if (c == this.charAt(readPosition)) {
                return readPosition;
            }
            ++readPosition;
        }
        return -1;
    }
    
    public char charAtOr(final int postition, final char defaultChar) {
        if (!this.inBounds(postition)) {
            return defaultChar;
        }
        return this.charAt(postition);
    }
    
    public boolean nextSignificantCharIs(final int startPosition, final char c) {
        int readPosition;
        for (readPosition = startPosition + 1; !this.isOutOfBounds(readPosition) && this.charAt(readPosition) == ' '; ++readPosition) {}
        return !this.isOutOfBounds(readPosition) && this.charAt(readPosition) == c;
    }
    
    public boolean nextSignificantCharIs(final char c) {
        return this.nextSignificantCharIs(this.position, c);
    }
    
    public char nextSignificantChar() {
        return this.nextSignificantChar(this.position);
    }
    
    public char nextSignificantChar(final int startPosition) {
        int readPosition;
        for (readPosition = startPosition + 1; !this.isOutOfBounds(readPosition) && this.charAt(readPosition) == ' '; ++readPosition) {}
        if (!this.isOutOfBounds(readPosition)) {
            return this.charAt(readPosition);
        }
        return ' ';
    }
    
    public void readSignificantChar(final char c) {
        if (this.skipBlanks().currentChar() != c) {
            throw new InvalidPathException(String.format("Expected character: %c", c));
        }
        this.incrementPosition(1);
    }
    
    public boolean hasSignificantSubSequence(final CharSequence s) {
        this.skipBlanks();
        if (!this.inBounds(this.position + s.length() - 1)) {
            return false;
        }
        if (!this.subSequence(this.position, this.position + s.length()).equals(s)) {
            return false;
        }
        this.incrementPosition(s.length());
        return true;
    }
    
    public int indexOfPreviousSignificantChar(final int startPosition) {
        int readPosition;
        for (readPosition = startPosition - 1; !this.isOutOfBounds(readPosition) && this.charAt(readPosition) == ' '; --readPosition) {}
        if (!this.isOutOfBounds(readPosition)) {
            return readPosition;
        }
        return -1;
    }
    
    public int indexOfPreviousSignificantChar() {
        return this.indexOfPreviousSignificantChar(this.position);
    }
    
    public char previousSignificantChar(final int startPosition) {
        final int previousSignificantCharIndex = this.indexOfPreviousSignificantChar(startPosition);
        if (previousSignificantCharIndex == -1) {
            return ' ';
        }
        return this.charAt(previousSignificantCharIndex);
    }
    
    public char previousSignificantChar() {
        return this.previousSignificantChar(this.position);
    }
    
    public boolean currentIsTail() {
        return this.position >= this.endPosition;
    }
    
    public boolean hasMoreCharacters() {
        return this.inBounds(this.position + 1);
    }
    
    public boolean inBounds(final int idx) {
        return idx >= 0 && idx <= this.endPosition;
    }
    
    public boolean inBounds() {
        return this.inBounds(this.position);
    }
    
    public boolean isOutOfBounds(final int idx) {
        return !this.inBounds(idx);
    }
    
    public CharSequence subSequence(final int start, final int end) {
        return this.charSequence.subSequence(start, end);
    }
    
    public CharSequence charSequence() {
        return this.charSequence;
    }
    
    @Override
    public String toString() {
        return this.charSequence.toString();
    }
    
    public boolean isNumberCharacter(final int readPosition) {
        final char c = this.charAt(readPosition);
        return Character.isDigit(c) || c == '-' || c == '.' || c == 'E' || c == 'e';
    }
    
    public CharacterIndex skipBlanks() {
        while (this.inBounds() && this.position < this.endPosition && this.currentChar() == ' ') {
            this.incrementPosition(1);
        }
        return this;
    }
    
    private CharacterIndex skipBlanksAtEnd() {
        while (this.inBounds() && this.position < this.endPosition && this.lastCharIs(' ')) {
            this.decrementEndPosition(1);
        }
        return this;
    }
    
    public CharacterIndex trim() {
        this.skipBlanks();
        this.skipBlanksAtEnd();
        return this;
    }
}
