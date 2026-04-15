// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import java.util.Locale;
import java.awt.Color;
import forestry.core.items.ItemOverlay;

public enum EnumHoneyDrop implements ItemOverlay.IOverlayInfo
{
    HONEY(new Color(15512621), new Color(15255572)), 
    CHARGED(new Color(8389893), new Color(10225415), true), 
    OMEGA(new Color(1644825), new Color(4885671), true);
    
    public static final EnumHoneyDrop[] VALUES;
    private final String name;
    private final int primaryColor;
    private final int secondaryColor;
    private final boolean secret;
    
    private EnumHoneyDrop(final Color primary, final Color secondary) {
        this(primary, secondary, false);
    }
    
    private EnumHoneyDrop(final Color primary, final Color secondary, final boolean secret) {
        this.name = this.toString().toLowerCase(Locale.ENGLISH);
        this.primaryColor = primary.getRGB();
        this.secondaryColor = secondary.getRGB();
        this.secret = secret;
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
        return this.secret;
    }
    
    static {
        VALUES = values();
    }
}
