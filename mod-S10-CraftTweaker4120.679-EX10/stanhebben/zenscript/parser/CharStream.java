// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser;

public class CharStream
{
    private char[] data;
    private int index;
    
    public CharStream(final String data) {
        this.data = data.toCharArray();
        this.index = 0;
    }
    
    public boolean peek(final char ch) {
        return this.index != this.data.length && this.data[this.index] == ch;
    }
    
    public boolean optional(final char ch) {
        if (this.index == this.data.length) {
            return false;
        }
        if (this.data[this.index] == ch) {
            ++this.index;
            return true;
        }
        return false;
    }
    
    public char optional(final char from, final char to) {
        if (this.index == this.data.length) {
            return '\0';
        }
        if (this.data[this.index] >= from && this.data[this.index] <= to) {
            return this.data[this.index++];
        }
        return '\0';
    }
    
    public void required(final char ch) {
        if (this.data[this.index] != ch) {
            throw new IllegalArgumentException("Unexpected character: " + this.data[this.index]);
        }
        ++this.index;
    }
    
    public char required(final char from, final char to) {
        if (this.data[this.index] < from || this.data[this.index] > to) {
            throw new IllegalArgumentException("Unexpected character: " + this.data[this.index]);
        }
        return this.data[this.index++];
    }
    
    public char next() {
        return this.data[this.index++];
    }
    
    public boolean hasMore() {
        return this.index < this.data.length;
    }
}
