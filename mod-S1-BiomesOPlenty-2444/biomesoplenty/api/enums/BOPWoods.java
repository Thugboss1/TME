// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.enums;

import java.util.Locale;
import com.google.common.base.Predicate;
import net.minecraft.util.IStringSerializable;

public enum BOPWoods implements IStringSerializable, IPagedVariants
{
    SACRED_OAK, 
    CHERRY, 
    UMBRAN, 
    FIR, 
    ETHEREAL, 
    MAGIC, 
    MANGROVE, 
    PALM, 
    REDWOOD, 
    WILLOW, 
    PINE, 
    HELLBARK, 
    JACARANDA, 
    MAHOGANY, 
    EBONY, 
    EUCALYPTUS, 
    GIANT_FLOWER, 
    DEAD;
    
    public static Predicate withPlanks;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    public boolean hasPlanks() {
        switch (this) {
            case GIANT_FLOWER:
            case DEAD: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    public boolean canMakeCharcoal() {
        switch (this) {
            case GIANT_FLOWER: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
    
    static {
        BOPWoods.withPlanks = (Predicate)new Predicate<BOPWoods>() {
            public boolean apply(final BOPWoods wood) {
                return wood.hasPlanks();
            }
        };
    }
}
