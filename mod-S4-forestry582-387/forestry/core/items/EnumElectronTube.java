// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import java.util.Locale;
import java.awt.Color;

public enum EnumElectronTube implements ItemOverlay.IOverlayInfo
{
    COPPER(new Color(14923662)), 
    TIN(new Color(15137023)), 
    BRONZE(new Color(14533238)), 
    IRON(new Color(13421772)), 
    GOLD(new Color(16777099)), 
    DIAMOND(new Color(9237987)), 
    OBSIDIAN(new Color(8809408)), 
    BLAZE(new Color(14247424), new Color(16775294)), 
    RUBBER(new Color(4473924)), 
    EMERALD(new Color(52289)), 
    APATITE(new Color(5741785)), 
    LAPIS(new Color(1857478)), 
    ENDER(new Color(3386797), new Color(2446945)), 
    ORCHID(new Color(8520200), new Color(12996415));
    
    public static final EnumElectronTube[] VALUES;
    private final String uid;
    private final int primaryColor;
    private final int secondaryColor;
    
    private EnumElectronTube(final Color secondaryColor) {
        this(secondaryColor, Color.WHITE);
    }
    
    private EnumElectronTube(final Color secondaryColor, final Color primaryColor) {
        this.uid = this.toString().toLowerCase(Locale.ENGLISH);
        this.primaryColor = primaryColor.getRGB();
        this.secondaryColor = secondaryColor.getRGB();
    }
    
    @Override
    public String getUid() {
        return this.uid;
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
