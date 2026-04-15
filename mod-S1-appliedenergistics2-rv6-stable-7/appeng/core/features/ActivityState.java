// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features;

public enum ActivityState
{
    Enabled, 
    Disabled;
    
    public static ActivityState from(final boolean enabled) {
        if (enabled) {
            return ActivityState.Enabled;
        }
        return ActivityState.Disabled;
    }
}
