// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.core.utils.Translator;
import org.apache.commons.lang3.text.WordUtils;

public abstract class AlleleCategorized extends Allele
{
    protected AlleleCategorized(final String modId, final String category, final String valueName, final boolean isDominant) {
        super(modId, getUid(modId, category, valueName), getUnlocalizedName(modId, category, valueName), isDominant);
    }
    
    private static String getUid(final String modId, final String category, final String valueName) {
        return modId + '.' + category + WordUtils.capitalize(valueName);
    }
    
    private static String getUnlocalizedName(final String modId, final String category, final String valueName) {
        final String customName = modId + '.' + "allele." + category + '.' + valueName;
        if (Translator.canTranslateToLocal(customName)) {
            return customName;
        }
        return modId + '.' + "allele." + valueName;
    }
}
