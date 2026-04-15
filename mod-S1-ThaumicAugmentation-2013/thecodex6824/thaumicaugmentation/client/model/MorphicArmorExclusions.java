// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import javax.annotation.Nullable;
import java.util.regex.PatternSyntaxException;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.Iterator;
import java.util.List;

public final class MorphicArmorExclusions
{
    protected static final List<ModelPattern> EXCLUDED;
    
    private MorphicArmorExclusions() {
    }
    
    public static boolean addExcludedModelPattern(final String variantPattern) {
        return MorphicArmorExclusions.EXCLUDED.add(new ModelPattern(variantPattern));
    }
    
    public static boolean isModelExcluded(final String variant) {
        for (final ModelPattern mp : MorphicArmorExclusions.EXCLUDED) {
            final Predicate<String> p = mp.getExpr();
            if (p != null && p.test(variant)) {
                return true;
            }
            if (p == null && mp.getRawString().equals(variant)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean removeExcludedModelPattern(final String variantPattern) {
        return MorphicArmorExclusions.EXCLUDED.removeIf(p -> p.getRawString().equals(variantPattern));
    }
    
    public static void removeAllExcludedModelPatterns() {
        MorphicArmorExclusions.EXCLUDED.clear();
    }
    
    static {
        EXCLUDED = new ArrayList<ModelPattern>();
    }
    
    private static class ModelPattern
    {
        protected Predicate<String> regex;
        protected String original;
        
        public ModelPattern(final String p) {
            this.original = p;
            try {
                this.regex = Pattern.compile(this.original).asPredicate();
            }
            catch (final PatternSyntaxException ex) {}
        }
        
        @Nullable
        public Predicate<String> getExpr() {
            return this.regex;
        }
        
        public String getRawString() {
            return this.original;
        }
    }
}
