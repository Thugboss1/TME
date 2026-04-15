// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import java.util.Locale;
import java.awt.Color;
import forestry.core.items.ItemOverlay;

public enum EnumPropolis implements ItemOverlay.IOverlayInfo
{
    NORMAL(new Color(12956238)), 
    STICKY(new Color(13012567)), 
    PULSATING(new Color(2936241), true), 
    SILKY(new Color(14548736));
    
    public static final EnumPropolis[] VALUES;
    private final String name;
    private final int primaryColor;
    private final boolean secret;
    
    private EnumPropolis(final Color color) {
        this(color, false);
    }
    
    private EnumPropolis(final Color color, final boolean secret) {
        this.name = this.toString().toLowerCase(Locale.ENGLISH);
        this.primaryColor = color.getRGB();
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
        return 0;
    }
    
    @Override
    public boolean isSecret() {
        return this.secret;
    }
    
    static {
        VALUES = values();
    }
}
