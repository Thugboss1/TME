// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.gardening;

import net.minecraft.util.text.TextFormatting;
import binnie.botany.api.IBotanyColored;

public enum EnumSoilType implements IBotanyColored
{
    SOIL(TextFormatting.DARK_GRAY), 
    LOAM(TextFormatting.GOLD), 
    FLOWERBED(TextFormatting.LIGHT_PURPLE);
    
    private final TextFormatting color;
    
    private EnumSoilType(final TextFormatting color) {
        this.color = color;
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase();
    }
    
    @Override
    public TextFormatting getColor() {
        return this.color;
    }
}
