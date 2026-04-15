// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics;

import forestry.core.utils.StringUtil;
import forestry.core.utils.Translator;

public class GenericRatings
{
    public static String rateMetabolism(final int metabolism) {
        if (metabolism >= 19) {
            return Translator.translateToLocal("forestry.allele.highest");
        }
        if (metabolism >= 16) {
            return Translator.translateToLocal("forestry.allele.higher");
        }
        if (metabolism >= 13) {
            return Translator.translateToLocal("forestry.allele.high");
        }
        if (metabolism >= 10) {
            return Translator.translateToLocal("forestry.allele.average");
        }
        if (metabolism >= 7) {
            return Translator.translateToLocal("forestry.allele.slow");
        }
        if (metabolism >= 4) {
            return Translator.translateToLocal("forestry.allele.slower");
        }
        return Translator.translateToLocal("forestry.allele.slowest");
    }
    
    public static String rateActivityTime(final boolean neverSleeps, final boolean naturalNocturnal) {
        String active = naturalNocturnal ? Translator.translateToLocal("for.gui.nocturnal") : Translator.translateToLocal("for.gui.diurnal");
        if (neverSleeps) {
            active = StringUtil.append(", ", active, naturalNocturnal ? Translator.translateToLocal("for.gui.diurnal") : Translator.translateToLocal("for.gui.nocturnal"));
        }
        return active;
    }
}
