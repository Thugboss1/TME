// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import java.util.Locale;
import java.util.Random;

public enum EnumForestryWoodType implements IWoodType
{
    LARCH, 
    TEAK, 
    ACACIA, 
    LIME, 
    CHESTNUT, 
    WENGE, 
    BAOBAB, 
    SEQUOIA(4.0f), 
    KAPOK, 
    EBONY, 
    MAHOGANY, 
    BALSA(1.0f), 
    WILLOW, 
    WALNUT, 
    GREENHEART(7.5f), 
    CHERRY, 
    MAHOE, 
    POPLAR, 
    PALM, 
    PAPAYA, 
    PINE(3.0f), 
    PLUM, 
    MAPLE, 
    CITRUS, 
    GIGANTEUM(4.0f), 
    IPE, 
    PADAUK, 
    COCOBOLO, 
    ZEBRAWOOD;
    
    public static final float DEFAULT_HARDNESS = 2.0f;
    public static final EnumForestryWoodType[] VALUES;
    private final float hardness;
    
    private EnumForestryWoodType() {
        this(2.0f);
    }
    
    private EnumForestryWoodType(final float hardness) {
        this.hardness = hardness;
    }
    
    @Override
    public float getHardness() {
        return this.hardness;
    }
    
    public static EnumForestryWoodType getRandom(final Random random) {
        return EnumForestryWoodType.VALUES[random.nextInt(EnumForestryWoodType.VALUES.length)];
    }
    
    @Override
    public String toString() {
        return super.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public String func_176610_l() {
        return this.toString();
    }
    
    @Override
    public int getMetadata() {
        return this.ordinal();
    }
    
    public static EnumForestryWoodType byMetadata(int meta) {
        if (meta < 0 || meta >= EnumForestryWoodType.VALUES.length) {
            meta = 0;
        }
        return EnumForestryWoodType.VALUES[meta];
    }
    
    @Override
    public String getPlankTexture() {
        return "forestry:blocks/wood/planks." + this.func_176610_l();
    }
    
    @Override
    public String getDoorLowerTexture() {
        return "forestry:blocks/doors/" + this.func_176610_l() + "_lower";
    }
    
    @Override
    public String getDoorUpperTexture() {
        return "forestry:blocks/doors/" + this.func_176610_l() + "_upper";
    }
    
    @Override
    public String getBarkTexture() {
        return "forestry:blocks/wood/bark." + this.func_176610_l();
    }
    
    @Override
    public String getHeartTexture() {
        return "forestry:blocks/wood/heart." + this.func_176610_l();
    }
    
    static {
        VALUES = values();
    }
}
