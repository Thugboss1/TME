// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.utils;

import org.jetbrains.annotations.NotNull;

public enum ReportLevel
{
    IGNORE("ignore"), 
    WARN("warn"), 
    STRICT("strict");
    
    @NotNull
    private final String description;
    public static final Companion Companion;
    
    static {
        Companion = new Companion(null);
    }
    
    public final boolean isWarning() {
        return this == ReportLevel.WARN;
    }
    
    public final boolean isIgnore() {
        return this == ReportLevel.IGNORE;
    }
    
    @NotNull
    public final String getDescription() {
        return this.description;
    }
    
    private ReportLevel(final String description) {
        this.description = description;
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
