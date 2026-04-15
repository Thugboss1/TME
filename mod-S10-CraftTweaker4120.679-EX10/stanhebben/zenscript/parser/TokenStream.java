// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser;

import stanhebben.zenscript.util.ZenPosition;
import java.io.StringReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Stack;
import java.util.LinkedList;
import stanhebben.zenscript.ZenParsedFile;
import java.util.Iterator;

public class TokenStream implements Iterator<Token>
{
    private ZenParsedFile file;
    private String fileNameFallback;
    private CountingReader reader;
    private CompiledDFA dfa;
    private Token next;
    private int nextChar;
    private int line;
    private int lineOffset;
    private int tokenMemoryOffset;
    private LinkedList<Token> tokenMemory;
    private Stack<Integer> marks;
    private int tokenMemoryCurrent;
    
    public TokenStream(final Reader reader, final CompiledDFA dfa, final String fileNameFallback) throws IOException {
        this.tokenMemoryOffset = 0;
        this.tokenMemoryCurrent = 0;
        this.tokenMemory = new LinkedList<Token>();
        this.marks = new Stack<Integer>();
        this.fileNameFallback = fileNameFallback;
        this.reader = new CountingReader(reader);
        this.dfa = dfa;
        this.nextChar = this.reader.read();
        this.line = 1;
        this.lineOffset = 1;
        this.advance();
    }
    
    public TokenStream(final String data, final CompiledDFA dfa) throws IOException {
        this(new StringReader(data), dfa, "");
    }
    
    public ZenParsedFile getFile() {
        return this.file;
    }
    
    public void setFile(final ZenParsedFile file) {
        this.file = file;
    }
    
    public int getLine() {
        return this.line;
    }
    
    public int getLineOffset() {
        return this.lineOffset;
    }
    
    public Token peek() {
        if (this.tokenMemoryCurrent < this.tokenMemoryOffset + this.tokenMemory.size()) {
            return this.tokenMemory.get(this.tokenMemoryCurrent - this.tokenMemoryOffset);
        }
        return this.next;
    }
    
    public boolean isNext(final int type) {
        return this.peek().getType() == type;
    }
    
    public Token optional(final int... types) {
        for (final int type : types) {
            final Token token = this.optional(type);
            if (token != null) {
                return token;
            }
        }
        return null;
    }
    
    public Token optional(final int type) {
        if (this.peek() != null && this.peek().getType() == type) {
            return this.next();
        }
        return null;
    }
    
    public Token required(final int type, final String error) {
        final Token t = this.peek();
        if (t != null && t.getType() == type) {
            return this.next();
        }
        throw new ParseException(this.file, this.line, this.lineOffset, error);
    }
    
    public void pushMark() {
        this.marks.push(this.tokenMemoryCurrent);
    }
    
    public void popMark() {
        this.marks.pop();
        if (this.marks.isEmpty()) {
            this.tokenMemoryOffset = this.tokenMemoryCurrent;
            this.tokenMemory.clear();
        }
    }
    
    public void reset() {
        this.tokenMemoryCurrent = this.marks.pop();
    }
    
    @Override
    public boolean hasNext() {
        return this.next != null;
    }
    
    @Override
    public Token next() {
        if (this.tokenMemoryCurrent < this.tokenMemoryOffset + this.tokenMemory.size()) {
            return this.tokenMemory.get(this.tokenMemoryCurrent++ - this.tokenMemoryOffset);
        }
        final Token result = this.next;
        if (this.marks.isEmpty()) {
            ++this.tokenMemoryOffset;
        }
        else {
            this.tokenMemory.add(result);
        }
        ++this.tokenMemoryCurrent;
        this.advance();
        return result;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException("Not supported.");
    }
    
    protected Token process(final Token token) {
        return token;
    }
    
    private void advance() {
        do {
            this.advanceToken();
        } while (this.next != null && this.next.getType() < 0);
    }
    
    private void advanceToken() {
        if (this.nextChar < 0) {
            this.next = null;
            return;
        }
        try {
            int state = 0;
            final StringBuilder value = new StringBuilder();
            final int tLine = this.line;
            final int tLineOffset = this.lineOffset;
            for (int _fakeNextChar = (this.nextChar > 127) ? 256 : this.nextChar; this.dfa.transitions[state].containsKey(_fakeNextChar); state = this.dfa.transitions[state].get(_fakeNextChar), this.line = this.reader.line, this.lineOffset = this.reader.lineOffset, this.nextChar = this.reader.read(), _fakeNextChar = ((this.nextChar > 127) ? 256 : this.nextChar)) {
                if (this.nextChar < 0) {
                    value.append((char)this.nextChar);
                }
                else {
                    value.appendCodePoint(this.nextChar);
                }
            }
            if (this.line < 0) {
                throw new IllegalStateException("Line cannot be negative");
            }
            if (this.dfa.finals[state] != Integer.MIN_VALUE) {
                if (state == 0) {
                    throw new TokenException(this.file, this.line, this.lineOffset, (char)this.nextChar);
                }
                this.next = this.process(new Token(value.toString(), this.dfa.finals[state], new ZenPosition(this.file, tLine, tLineOffset, this.fileNameFallback)));
            }
            else {
                if (this.nextChar < 0 && value.length() == 0) {
                    return;
                }
                throw new TokenException(this.file, this.line, this.lineOffset, (char)this.nextChar);
            }
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    private class CountingReader
    {
        private int line;
        private int lineOffset;
        private Reader reader;
        private boolean eof;
        
        public CountingReader(final Reader reader) {
            this.reader = reader;
            this.line = 1;
            this.lineOffset = 1;
        }
        
        public int read() throws IOException {
            final int ch = this.reader.read();
            if (ch == -1) {
                this.eof = true;
                return ch;
            }
            if (ch == 10) {
                ++this.line;
                this.lineOffset = 1;
            }
            else {
                ++this.lineOffset;
            }
            return ch;
        }
    }
}
