// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.config;

public enum IngredientBlacklistType
{
    ITEM, 
    WILDCARD, 
    MOD_ID;
    
    public static final IngredientBlacklistType[] VALUES;
    
    static {
        VALUES = values();
    }
}
