// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import java.util.regex.Pattern;

public final class UUIDMatcher
{
    private static final String UUID_REGEX = "[0-9a-fA-F]{8}(?:-[0-9a-fA-F]{4}){3}-[0-9a-fA-F]{12}";
    private static final Pattern PATTERN;
    
    public boolean isUUID(final CharSequence potential) {
        return UUIDMatcher.PATTERN.matcher(potential).matches();
    }
    
    static {
        PATTERN = Pattern.compile("[0-9a-fA-F]{8}(?:-[0-9a-fA-F]{4}){3}-[0-9a-fA-F]{12}");
    }
}
