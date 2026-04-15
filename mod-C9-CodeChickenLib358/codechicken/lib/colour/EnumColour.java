// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.colour;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.util.text.translation.I18n;
import org.apache.commons.lang3.tuple.Triple;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.IStringSerializable;

public enum EnumColour implements IStringSerializable
{
    WHITE("white", "dyeWhite", "blockWoolWhite", "item.fireworksCharge.white", 16777215), 
    ORANGE("orange", "dyeOrange", "blockWoolOrange", "item.fireworksCharge.orange", 12608256), 
    MAGENTA("magenta", "dyeMagenta", "blockWoolMagenta", "item.fireworksCharge.magenta", 11868853), 
    LIGHT_BLUE("light_blue", "dyeLightBlue", "blockWoolLightBlue", "item.fireworksCharge.lightBlue", 7308529), 
    YELLOW("yellow", "dyeYellow", "blockWoolYellow", "item.fireworksCharge.yellow", 12566272), 
    LIME("lime", "dyeLime", "blockWoolLime", "item.fireworksCharge.lime", 7074048), 
    PINK("pink", "dyePink", "blockWoolPink", "item.fireworksCharge.pink", 15812213), 
    GRAY("gray", "dyeGray", "blockWoolGray", "item.fireworksCharge.gray", 5460819), 
    LIGHT_GRAY("light_gray", "dyeLightGray", "blockWoolLightGray", "item.fireworksCharge.silver", 9671571), 
    CYAN("cyan", "dyeCyan", "blockWoolCyan", "item.fireworksCharge.cyan", 34695), 
    PURPLE("purple", "dyePurple", "blockWoolPurple", "item.fireworksCharge.purple", 6160576), 
    BLUE("blue", "dyeBlue", "blockWoolBlue", "item.fireworksCharge.blue", 1250240), 
    BROWN("brown", "dyeBrown", "blockWoolBrown", "item.fireworksCharge.brown", 5187328), 
    GREEN("green", "dyeGreen", "blockWoolGreen", "item.fireworksCharge.green", 558848), 
    RED("red", "dyeRed", "blockWoolRed", "item.fireworksCharge.red", 10620678), 
    BLACK("black", "dyeBlack", "blockWoolBlack", "item.fireworksCharge.black", 2039583);
    
    private final String name;
    private final String dyeOreName;
    private final String woolOreName;
    private final String unlocalizedName;
    private final int rgb;
    private static final ImmutableList<Triple<EnumColour, EnumColour, EnumColour>> mixMap;
    
    private EnumColour(final String name, final String dyeOreName, final String woolOreName, final String unlocalizedName, final int rgb) {
        this.name = name;
        this.dyeOreName = dyeOreName;
        this.woolOreName = woolOreName;
        this.unlocalizedName = unlocalizedName;
        this.rgb = rgb;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public String getDyeOreName() {
        return this.dyeOreName;
    }
    
    public String getWoolOreName() {
        return this.woolOreName;
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
    
    public String getLocalizedName() {
        return I18n.func_74838_a(this.getUnlocalizedName());
    }
    
    public int getWoolMeta() {
        return this.ordinal();
    }
    
    public int getDyeMeta() {
        return 15 - this.ordinal();
    }
    
    public int rgba() {
        return this.rgba(255);
    }
    
    public int rgba(final int alpha) {
        return this.rgb << 8 | (alpha & 0xFF);
    }
    
    public int argb() {
        return this.argb(255);
    }
    
    public int argb(final int alpha) {
        return (alpha & 0xFF) << 24 | this.rgb;
    }
    
    public int rgb() {
        return this.rgb;
    }
    
    public float rF() {
        return (this.rgb >> 16 & 0xFF) / 255.0f;
    }
    
    public float gF() {
        return (this.rgb >> 8 & 0xFF) / 255.0f;
    }
    
    public float bF() {
        return (this.rgb & 0xFF) / 255.0f;
    }
    
    public ColourRGBA getColour() {
        return this.getColour(255);
    }
    
    public ColourRGBA getColour(final int alpha) {
        return new ColourRGBA(this.rgba(alpha));
    }
    
    public EnumColour mix(final EnumColour b) {
        return mix(this, b);
    }
    
    public static EnumColour mix(final EnumColour a, final EnumColour b) {
        if (a == b) {
            return a;
        }
        synchronized (EnumColour.mixMap) {
            for (final Triple<EnumColour, EnumColour, EnumColour> triple : EnumColour.mixMap) {
                if ((((EnumColour)triple.getLeft()).equals(a) && ((EnumColour)triple.getMiddle()).equals(b)) || (((EnumColour)triple.getLeft()).equals(b) && ((EnumColour)triple.getMiddle()).equals(a))) {
                    return (EnumColour)triple.getRight();
                }
            }
        }
        return null;
    }
    
    public static EnumColour fromWoolMeta(final int id) {
        return values()[id];
    }
    
    public static EnumColour fromDyeMeta(final int id) {
        return values()[15 - id];
    }
    
    public static EnumColour fromDyeOre(final String id) {
        for (final EnumColour c : values()) {
            if (c.getDyeOreName().equals(id)) {
                return c;
            }
        }
        return null;
    }
    
    public static EnumColour fromWoolOre(final String id) {
        for (final EnumColour c : values()) {
            if (c.getWoolOreName().equals(id)) {
                return c;
            }
        }
        return null;
    }
    
    public static EnumColour fromDyeStack(final ItemStack stack) {
        for (final int id : OreDictionary.getOreIDs(stack)) {
            final EnumColour c = fromDyeOre(OreDictionary.getOreName(id));
            if (c != null) {
                return c;
            }
        }
        return null;
    }
    
    public static EnumColour fromWoolStack(final ItemStack stack) {
        for (final int id : OreDictionary.getOreIDs(stack)) {
            final EnumColour c = fromWoolOre(OreDictionary.getOreName(id));
            if (c != null) {
                return c;
            }
        }
        return null;
    }
    
    public static EnumColour fromName(final String name) {
        for (final EnumColour colour : values()) {
            if (colour.func_176610_l().equalsIgnoreCase(name)) {
                return colour;
            }
        }
        return null;
    }
    
    private static Triple<EnumColour, EnumColour, EnumColour> getTriple(final EnumColour a, final EnumColour b, final EnumColour result) {
        return (Triple<EnumColour, EnumColour, EnumColour>)Triple.of((Object)a, (Object)b, (Object)result);
    }
    
    static {
        final ImmutableList.Builder<Triple<EnumColour, EnumColour, EnumColour>> builder = (ImmutableList.Builder<Triple<EnumColour, EnumColour, EnumColour>>)ImmutableList.builder();
        builder.add((Object)getTriple(EnumColour.YELLOW, EnumColour.RED, EnumColour.ORANGE));
        builder.add((Object)getTriple(EnumColour.PINK, EnumColour.PURPLE, EnumColour.MAGENTA));
        builder.add((Object)getTriple(EnumColour.WHITE, EnumColour.BLUE, EnumColour.LIGHT_BLUE));
        builder.add((Object)getTriple(EnumColour.WHITE, EnumColour.GREEN, EnumColour.LIME));
        builder.add((Object)getTriple(EnumColour.WHITE, EnumColour.RED, EnumColour.PINK));
        builder.add((Object)getTriple(EnumColour.WHITE, EnumColour.BLACK, EnumColour.GRAY));
        builder.add((Object)getTriple(EnumColour.WHITE, EnumColour.GRAY, EnumColour.LIGHT_GRAY));
        builder.add((Object)getTriple(EnumColour.BLUE, EnumColour.GREEN, EnumColour.CYAN));
        builder.add((Object)getTriple(EnumColour.BLUE, EnumColour.RED, EnumColour.PURPLE));
        builder.add((Object)getTriple(EnumColour.ORANGE, EnumColour.RED, EnumColour.BROWN));
        builder.add((Object)getTriple(EnumColour.YELLOW, EnumColour.BLUE, EnumColour.GREEN));
        mixMap = builder.build();
    }
}
