// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.enums;

import java.util.Locale;
import com.google.common.base.Predicate;
import net.minecraft.util.IStringSerializable;

public enum BOPTrees implements IStringSerializable, IPagedVariants
{
    YELLOW_AUTUMN, 
    ORANGE_AUTUMN, 
    BAMBOO, 
    MAGIC, 
    UMBRAN, 
    DEAD, 
    FIR, 
    ETHEREAL, 
    ORIGIN, 
    PINK_CHERRY, 
    WHITE_CHERRY, 
    MAPLE, 
    HELLBARK, 
    FLOWERING, 
    JACARANDA, 
    SACRED_OAK, 
    MANGROVE, 
    PALM, 
    REDWOOD, 
    WILLOW, 
    PINE, 
    MAHOGANY, 
    EBONY, 
    EUCALYPTUS, 
    RED_BIG_FLOWER, 
    YELLOW_BIG_FLOWER;
    
    public static Predicate<BOPTrees> withSaplings;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    public boolean hasSapling() {
        switch (this) {
            case YELLOW_BIG_FLOWER:
            case RED_BIG_FLOWER: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    static {
        BOPTrees.withSaplings = (Predicate<BOPTrees>)BOPTrees::hasSapling;
    }
}
