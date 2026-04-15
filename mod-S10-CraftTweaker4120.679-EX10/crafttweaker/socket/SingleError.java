// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.socket;

public class SingleError
{
    public String fileName;
    public int line;
    public int offset;
    public String explanation;
    public Level level;
    
    public SingleError(final String fileName, final int line, final int offset, final String explanation, final Level level) {
        this.fileName = fileName;
        this.line = line;
        this.offset = offset;
        this.explanation = ((explanation == null) ? "NO MESSAGE PROVIDED" : explanation);
        this.level = level;
    }
    
    @Override
    public String toString() {
        return "SingleError{fileName='" + this.fileName + '\'' + ", line=" + this.line + ", offset=" + this.offset + ", explanation='" + this.explanation + '\'' + ", level=" + this.level + '}';
    }
    
    public enum Level
    {
        INFO, 
        WARN, 
        ERROR;
    }
}
