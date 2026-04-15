// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import java.util.Locale;
import java.awt.Color;
import forestry.core.items.ItemOverlay;

public enum EnumPollenCluster implements ItemOverlay.IOverlayInfo
{
    NORMAL(new Color(10652197), new Color(10652197)), 
    CRYSTALLINE(new Color(16777215), new Color(12975871));
    
    public static final EnumPollenCluster[] VALUES;
    private final String name;
    private final int primaryColor;
    private final int secondaryColor;
    
    private EnumPollenCluster(final Color primary, final Color secondary) {
        this.name = this.toString().toLowerCase(Locale.ENGLISH);
        this.primaryColor = primary.getRGB();
        this.secondaryColor = secondary.getRGB();
    }
    
    @Override
    public String getUid() {
        return this.name;
    }
    
    @Override
    public int getPrimaryColor() {
        return this.primaryColor;
    }
    
    @Override
    public int getSecondaryColor() {
        return this.secondaryColor;
    }
    
    @Override
    public boolean isSecret() {
        return false;
    }
    
    static {
        VALUES = values();
    }
}
