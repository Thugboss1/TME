// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany;

import binnie.botany.api.genetics.EnumFlowerColor;
import binnie.botany.api.gardening.EnumSoilType;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.botany.api.gardening.EnumAcidity;
import net.minecraft.util.text.TextFormatting;
import binnie.core.util.I18N;
import binnie.core.ModId;
import binnie.botany.api.IBotanyColored;

public class EnumHelper
{
    public static String getLocalisedName(final IBotanyColored enumClass, final boolean withColor) {
        String localisedName = I18N.localise(ModId.BOTANY, getKeyGroup(enumClass) + '.' + enumClass.func_176610_l(), new Object[0]);
        final TextFormatting color = enumClass.getColor();
        if (withColor && color != null) {
            localisedName = color + localisedName;
        }
        return localisedName;
    }
    
    private static String getKeyGroup(final IBotanyColored enumClass) {
        if (enumClass instanceof EnumAcidity) {
            return "ph";
        }
        if (enumClass instanceof EnumMoisture) {
            return "moisture";
        }
        if (enumClass instanceof EnumSoilType) {
            return "soil";
        }
        if (enumClass instanceof EnumFlowerColor) {
            return "color";
        }
        return "unknown";
    }
}
