// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser;

import stanhebben.zenscript.ZenParsedFile;

public class TokenException extends RuntimeException
{
    public TokenException(final ZenParsedFile file, final int line, final int lineOffset, final char value) {
        super("Invalid character at " + file + ":" + line + " - " + value);
        if (line < 0) {
            throw new IllegalArgumentException("Line cannot be negative");
        }
    }
}
