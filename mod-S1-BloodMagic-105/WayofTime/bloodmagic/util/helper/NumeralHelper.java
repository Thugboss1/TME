// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import java.util.TreeMap;

public class NumeralHelper
{
    private static final TreeMap<Integer, String> romanNumerals;
    
    public static String toRoman(final int arabic) {
        final int convert = NumeralHelper.romanNumerals.floorKey(arabic);
        if (arabic == convert) {
            return NumeralHelper.romanNumerals.get(convert);
        }
        return NumeralHelper.romanNumerals.get(convert) + toRoman(arabic - convert);
    }
    
    static {
        (romanNumerals = new TreeMap<Integer, String>()).put(1000, "M");
        NumeralHelper.romanNumerals.put(900, "CM");
        NumeralHelper.romanNumerals.put(500, "D");
        NumeralHelper.romanNumerals.put(400, "CD");
        NumeralHelper.romanNumerals.put(100, "C");
        NumeralHelper.romanNumerals.put(90, "XC");
        NumeralHelper.romanNumerals.put(50, "L");
        NumeralHelper.romanNumerals.put(40, "XL");
        NumeralHelper.romanNumerals.put(10, "X");
        NumeralHelper.romanNumerals.put(9, "IX");
        NumeralHelper.romanNumerals.put(5, "V");
        NumeralHelper.romanNumerals.put(4, "IV");
        NumeralHelper.romanNumerals.put(1, "I");
    }
}
