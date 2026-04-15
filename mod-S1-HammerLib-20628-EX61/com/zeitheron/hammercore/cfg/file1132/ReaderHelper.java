// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg.file1132;

public class ReaderHelper
{
    String line;
    int pos;
    
    public int getPos() {
        return this.pos;
    }
    
    public ReaderHelper(final String line) {
        this.line = line;
    }
    
    public int push() {
        return this.pos;
    }
    
    public void pop(final int marker) {
        this.pos = marker;
    }
    
    public char eat() {
        return this.eat(false);
    }
    
    public String currentLine() {
        final int i = this.line.substring(0, this.pos).lastIndexOf("\n");
        return this.line.substring(i + 1, this.pos);
    }
    
    public char eat(final boolean ignoreIndents) {
        if (ignoreIndents) {
            while (true) {
                if (!this.eat(' ', false) && !this.eat('\t', false) && !this.eat('\n', false)) {
                    if (this.eat('\r', false)) {
                        continue;
                    }
                    break;
                }
            }
        }
        if (this.pos >= this.line.length()) {
            return '\uffff';
        }
        ++this.pos;
        return this.line.charAt(this.pos - 1);
    }
    
    public boolean eat(final String s, final boolean ignoreIndents) {
        final int origin = this.push();
        for (final char c : s.toCharArray()) {
            if (!this.eat(c, ignoreIndents)) {
                this.pop(origin);
                return false;
            }
        }
        return true;
    }
    
    public boolean eat(final char c, final boolean ignoreIndents) {
        if (this.pos >= this.line.length()) {
            return false;
        }
        if (this.line.charAt(this.pos) == c) {
            ++this.pos;
            return true;
        }
        if (ignoreIndents) {
            while (true) {
                if (!this.eat(' ', false) && !this.eat('\t', false) && !this.eat('\n', false)) {
                    if (this.eat('\r', false)) {
                        continue;
                    }
                    break;
                }
            }
            return this.eat(c, false);
        }
        return false;
    }
    
    public String until(final char c, final boolean eat) {
        final int pos = this.push();
        final StringBuilder sb = new StringBuilder();
        while (pos < this.line.length()) {
            final char r = this.eat();
            if (r == '\uffff') {
                if (!eat) {
                    this.pop(pos);
                }
                return null;
            }
            if (r == c) {
                break;
            }
            sb.append(r);
        }
        if (!eat) {
            this.pop(pos);
        }
        return sb.toString();
    }
    
    public String getRest() {
        return this.line.substring(this.pos);
    }
}
