// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core;

public enum ModId
{
    CORE("binniecore"), 
    BOTANY("botany"), 
    DESIGN("binniedesign"), 
    EXTRA_BEES("extrabees"), 
    EXTRA_TREES("extratrees"), 
    GENETICS("genetics");
    
    private final String modId;
    
    private ModId(final String modId) {
        this.modId = modId;
    }
    
    public String getDomain() {
        return this.modId;
    }
}
