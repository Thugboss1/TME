// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.gardening;

import javax.annotation.Nullable;
import net.minecraft.util.text.TextFormatting;
import binnie.botany.api.IBotanyColored;

public enum EnumAcidity implements IBotanyColored
{
    ACID(TextFormatting.RED), 
    NEUTRAL((TextFormatting)null), 
    ALKALINE(TextFormatting.AQUA);
    
    @Nullable
    private final TextFormatting color;
    
    private EnumAcidity(final TextFormatting color) {
        this.color = color;
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase();
    }
    
    @Override
    public TextFormatting getColor() {
        return this.color;
    }
    
    public static EnumAcidity getFromValue(final float rawAcidity) {
        if (rawAcidity <= -1.0f) {
            return EnumAcidity.ACID;
        }
        if (rawAcidity >= 1.0f) {
            return EnumAcidity.ALKALINE;
        }
        return EnumAcidity.NEUTRAL;
    }
}
