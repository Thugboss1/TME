// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client;

public enum ActionKey
{
    TOGGLE_FOCUS(15);
    
    private final int defaultKey;
    
    private ActionKey(final int defaultKey) {
        this.defaultKey = defaultKey;
    }
    
    public String getTranslationKey() {
        return "key." + this.name().toLowerCase() + ".desc";
    }
    
    public int getDefaultKey() {
        return this.defaultKey;
    }
}
