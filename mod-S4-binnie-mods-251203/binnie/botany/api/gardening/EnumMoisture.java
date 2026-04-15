// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.gardening;

import javax.annotation.Nullable;
import net.minecraft.util.text.TextFormatting;
import binnie.botany.api.IBotanyColored;

public enum EnumMoisture implements IBotanyColored
{
    DRY(TextFormatting.YELLOW), 
    NORMAL((TextFormatting)null), 
    DAMP(TextFormatting.DARK_BLUE);
    
    @Nullable
    private final TextFormatting color;
    
    private EnumMoisture(final TextFormatting color) {
        this.color = color;
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase();
    }
    
    @Override
    public TextFormatting getColor() {
        return this.color;
    }
    
    public static EnumMoisture getFromValue(final float rawMoisture) {
        if (rawMoisture <= -1.0f) {
            return EnumMoisture.DRY;
        }
        if (rawMoisture >= 1.0f) {
            return EnumMoisture.DAMP;
        }
        return EnumMoisture.NORMAL;
    }
}
