// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import java.util.Locale;
import java.awt.Color;
import net.minecraft.util.IStringSerializable;

public enum EnumHoneyComb implements IStringSerializable
{
    HONEY(new Color(15258986), new Color(16752939)), 
    COCOA(new Color(6766614), new Color(16758315), true), 
    SIMMERING(new Color(9967897), new Color(16758315)), 
    STRINGY(new Color(13155943), new Color(12429630)), 
    FROZEN(new Color(16383999), new Color(10551295)), 
    DRIPPING(new Color(14448147), new Color(16776960)), 
    SILKY(new Color(5277959), new Color(14548736)), 
    PARCHED(new Color(14466579), new Color(16776960)), 
    MYSTERIOUS(new Color(1447446), new Color(14719487), true), 
    IRRADIATED(new Color(15400947), new Color(15662848), true), 
    POWDERY(new Color(15000804), new Color(16777215), true), 
    REDDENED(new Color(4915200), new Color(6422759), true), 
    DARKENED(new Color(3487029), new Color(3402699), true), 
    OMEGA(new Color(1644825), new Color(7196662), true), 
    WHEATEN(new Color(16711567), new Color(16777215), true), 
    MOSSY(new Color(2765587), new Color(8296761)), 
    MELLOW(new Color(8937472), new Color(16775520));
    
    public static final EnumHoneyComb[] VALUES;
    public final String name;
    public final int primaryColor;
    public final int secondaryColor;
    private final boolean secret;
    
    private EnumHoneyComb(final Color primary, final Color secondary) {
        this(primary, secondary, false);
    }
    
    private EnumHoneyComb(final Color primary, final Color secondary, final boolean secret) {
        this.name = this.toString().toLowerCase(Locale.ENGLISH);
        this.primaryColor = primary.getRGB();
        this.secondaryColor = secondary.getRGB();
        this.secret = secret;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public boolean isSecret() {
        return this.secret;
    }
    
    public static EnumHoneyComb get(int meta) {
        if (meta >= EnumHoneyComb.VALUES.length) {
            meta = 0;
        }
        return EnumHoneyComb.VALUES[meta];
    }
    
    static {
        VALUES = values();
    }
}
