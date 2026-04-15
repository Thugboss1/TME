// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.util;

import stanhebben.zenscript.ZenParsedFile;

public class ZenPosition
{
    private final ZenParsedFile file;
    private final int line;
    private final int offset;
    private final String fileNameFallback;
    
    public ZenPosition(final ZenParsedFile file, final int line, final int offset, final String fileNameFallback) {
        if (file != null && line <= 0) {
            throw new IllegalArgumentException("Line must be positive");
        }
        this.file = file;
        this.line = line;
        this.offset = offset;
        this.fileNameFallback = fileNameFallback;
    }
    
    public ZenParsedFile getFile() {
        return this.file;
    }
    
    public String getFileName() {
        return (this.file == null) ? ((this.fileNameFallback == null) ? "?" : this.fileNameFallback) : this.file.getFileName();
    }
    
    public int getLine() {
        return this.line;
    }
    
    public int getLineOffset() {
        return this.offset;
    }
    
    @Override
    public String toString() {
        return this.getFileName() + ":" + this.line;
    }
}
