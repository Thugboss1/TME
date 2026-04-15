// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import java.util.Locale;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.IStringSerializable;

public enum EnumColor implements IStringSerializable
{
    BLACK("§0", "black", "Black", new int[] { 0, 0, 0 }, 0, TextFormatting.BLACK), 
    DARK_BLUE("§1", "darkBlue", "Blue", new int[] { 0, 0, 170 }, 4, TextFormatting.DARK_BLUE), 
    DARK_GREEN("§2", "darkGreen", "Green", new int[] { 0, 170, 0 }, 2, TextFormatting.DARK_GREEN), 
    DARK_AQUA("§3", "darkAqua", "Cyan", new int[] { 0, 255, 255 }, 6, TextFormatting.DARK_AQUA), 
    DARK_RED("§4", "darkRed", (String)null, new int[] { 170, 0, 0 }, -1, TextFormatting.DARK_RED), 
    PURPLE("§5", "purple", "Purple", new int[] { 170, 0, 170 }, 5, TextFormatting.DARK_PURPLE), 
    ORANGE("§6", "orange", "Orange", new int[] { 255, 170, 0 }, 14, TextFormatting.GOLD), 
    GREY("§7", "grey", "LightGray", new int[] { 170, 170, 170 }, 7, TextFormatting.GRAY), 
    DARK_GREY("§8", "darkGrey", "Gray", new int[] { 85, 85, 85 }, 8, TextFormatting.DARK_GRAY), 
    INDIGO("§9", "indigo", "LightBlue", new int[] { 85, 85, 255 }, 12, TextFormatting.BLUE), 
    BRIGHT_GREEN("§a", "brightGreen", "Lime", new int[] { 85, 255, 85 }, 10, TextFormatting.GREEN), 
    AQUA("§b", "aqua", (String)null, new int[] { 85, 255, 255 }, -1, TextFormatting.AQUA), 
    RED("§c", "red", "Red", new int[] { 255, 0, 0 }, 1, TextFormatting.RED), 
    PINK("§d", "pink", "Magenta", new int[] { 255, 85, 255 }, 13, TextFormatting.LIGHT_PURPLE), 
    YELLOW("§e", "yellow", "Yellow", new int[] { 255, 255, 85 }, 11, TextFormatting.YELLOW), 
    WHITE("§f", "white", "White", new int[] { 255, 255, 255 }, 15, TextFormatting.WHITE), 
    BROWN("§6", "brown", "Brown", new int[] { 150, 75, 0 }, 3, TextFormatting.GOLD), 
    BRIGHT_PINK("§d", "brightPink", "Pink", new int[] { 255, 192, 203 }, 9, TextFormatting.LIGHT_PURPLE);
    
    public static EnumColor[] DYES;
    public final String code;
    public final int[] rgbCode;
    public final int mcMeta;
    public final TextFormatting textFormatting;
    public String unlocalizedName;
    public String dyeName;
    
    private EnumColor(final String s, final String n, final String dye, final int[] rgb, final int meta, final TextFormatting tf) {
        this.code = s;
        this.unlocalizedName = n;
        this.dyeName = dye;
        this.rgbCode = rgb;
        this.mcMeta = meta;
        this.textFormatting = tf;
    }
    
    public static EnumColor getFromDyeName(final String s) {
        for (final EnumColor c : values()) {
            if (c.dyeName.equalsIgnoreCase(s)) {
                return c;
            }
        }
        return null;
    }
    
    public String getLocalizedName() {
        return I18n.func_74838_a("color." + this.unlocalizedName);
    }
    
    @Deprecated
    public String getUnlocalizedName() {
        return this.getTranslationKey();
    }
    
    public String getTranslationKey() {
        return "color." + this.unlocalizedName;
    }
    
    public String getDyeName() {
        return I18n.func_74838_a("dye." + this.unlocalizedName);
    }
    
    public String getOreDictName() {
        return this.dyeName;
    }
    
    public String getColoredName() {
        return this.code + this.getLocalizedName();
    }
    
    public ITextComponent getTranslatedColouredComponent() {
        final ITextComponent t = (ITextComponent)new TextComponentTranslation(this.getTranslationKey(), new Object[0]);
        t.func_150256_b().func_150238_a(this.textFormatting);
        return t;
    }
    
    public String getDyedName() {
        return this.code + this.getDyeName();
    }
    
    public String func_176610_l() {
        return this.unlocalizedName.toLowerCase(Locale.ROOT);
    }
    
    public float getColor(final int index) {
        return this.rgbCode[index] / 255.0f;
    }
    
    public int getMetaValue() {
        return this.mcMeta;
    }
    
    @Override
    public String toString() {
        return this.code;
    }
    
    static {
        EnumColor.DYES = new EnumColor[] { EnumColor.BLACK, EnumColor.RED, EnumColor.DARK_GREEN, EnumColor.BROWN, EnumColor.DARK_BLUE, EnumColor.PURPLE, EnumColor.DARK_AQUA, EnumColor.GREY, EnumColor.DARK_GREY, EnumColor.BRIGHT_PINK, EnumColor.BRIGHT_GREEN, EnumColor.YELLOW, EnumColor.INDIGO, EnumColor.PINK, EnumColor.ORANGE, EnumColor.WHITE };
    }
}
