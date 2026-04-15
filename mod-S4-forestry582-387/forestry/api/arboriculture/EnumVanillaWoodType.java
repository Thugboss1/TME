// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import java.util.Locale;
import java.util.Random;
import net.minecraft.block.BlockPlanks;

public enum EnumVanillaWoodType implements IWoodType
{
    OAK(BlockPlanks.EnumType.OAK), 
    SPRUCE(BlockPlanks.EnumType.SPRUCE), 
    BIRCH(BlockPlanks.EnumType.BIRCH), 
    JUNGLE(BlockPlanks.EnumType.JUNGLE), 
    ACACIA(BlockPlanks.EnumType.ACACIA), 
    DARK_OAK(BlockPlanks.EnumType.DARK_OAK);
    
    public static final EnumVanillaWoodType[] VALUES;
    private final BlockPlanks.EnumType vanillaType;
    
    public static EnumVanillaWoodType getRandom(final Random random) {
        return EnumVanillaWoodType.VALUES[random.nextInt(EnumVanillaWoodType.VALUES.length)];
    }
    
    private EnumVanillaWoodType(final BlockPlanks.EnumType vanillaType) {
        this.vanillaType = vanillaType;
    }
    
    public BlockPlanks.EnumType getVanillaType() {
        return this.vanillaType;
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
    
    public static EnumVanillaWoodType byMetadata(int meta) {
        if (meta < 0 || meta >= EnumVanillaWoodType.VALUES.length) {
            meta = 0;
        }
        return EnumVanillaWoodType.VALUES[meta];
    }
    
    @Override
    public float getHardness() {
        return 2.0f;
    }
    
    @Override
    public String getPlankTexture() {
        if (this == EnumVanillaWoodType.DARK_OAK) {
            return "blocks/planks_big_oak";
        }
        return "blocks/planks_" + this.func_176610_l();
    }
    
    @Override
    public String getDoorLowerTexture() {
        if (this == EnumVanillaWoodType.OAK) {
            return "blocks/door_wood_lower";
        }
        return "blocks/door_wood_lower";
    }
    
    @Override
    public String getDoorUpperTexture() {
        if (this == EnumVanillaWoodType.OAK) {
            return "blocks/door_wood_upper";
        }
        return "blocks/door_" + this.func_176610_l() + "_upper";
    }
    
    @Override
    public String getBarkTexture() {
        if (this == EnumVanillaWoodType.DARK_OAK) {
            return "blocks/log_big_oak";
        }
        return "blocks/log_" + this.func_176610_l();
    }
    
    @Override
    public String getHeartTexture() {
        if (this == EnumVanillaWoodType.DARK_OAK) {
            return "blocks/log_big_oak_top";
        }
        return "blocks/log_" + this.func_176610_l() + "_top";
    }
    
    static {
        VALUES = values();
    }
}
