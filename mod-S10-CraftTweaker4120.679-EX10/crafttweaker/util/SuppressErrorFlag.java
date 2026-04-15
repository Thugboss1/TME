// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.util;

public enum SuppressErrorFlag
{
    DEFAULT, 
    ONLY_WARNINGS, 
    ALL, 
    FORCED;
    
    public boolean isForced() {
        return this.equals(SuppressErrorFlag.FORCED);
    }
    
    public boolean isSuppressingWarnings() {
        return this.equals(SuppressErrorFlag.ONLY_WARNINGS) || this.equals(SuppressErrorFlag.ALL);
    }
    
    public boolean isSuppressingErrors() {
        return this.equals(SuppressErrorFlag.ALL);
    }
}
