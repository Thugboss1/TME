// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.filter;

public enum PatternFlag
{
    UNIX_LINES(1, 'd'), 
    CASE_INSENSITIVE(2, 'i'), 
    COMMENTS(4, 'x'), 
    MULTILINE(8, 'm'), 
    DOTALL(32, 's'), 
    UNICODE_CASE(64, 'u'), 
    UNICODE_CHARACTER_CLASS(256, 'U');
    
    private final int code;
    private final char flag;
    
    private PatternFlag(final int code, final char flag) {
        this.code = code;
        this.flag = flag;
    }
    
    public static int parseFlags(final char[] flags) {
        int flagsValue = 0;
        for (final char flag : flags) {
            flagsValue |= getCodeByFlag(flag);
        }
        return flagsValue;
    }
    
    public static String parseFlags(final int flags) {
        final StringBuilder builder = new StringBuilder();
        for (final PatternFlag patternFlag : values()) {
            if ((patternFlag.code & flags) == patternFlag.code) {
                builder.append(patternFlag.flag);
            }
        }
        return builder.toString();
    }
    
    private static int getCodeByFlag(final char flag) {
        for (final PatternFlag patternFlag : values()) {
            if (patternFlag.flag == flag) {
                return patternFlag.code;
            }
        }
        return 0;
    }
}
