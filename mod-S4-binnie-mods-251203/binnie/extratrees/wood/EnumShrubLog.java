// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.wood;

import forestry.api.arboriculture.IWoodType;

public enum EnumShrubLog implements IWoodType
{
    INSTANCE;
    
    public static final EnumShrubLog[] VALUES;
    
    public String func_176610_l() {
        return "shrub_log";
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    public float getHardness() {
        return 5.0f;
    }
    
    public String getPlankTexture() {
        return "blocks/planks_oak";
    }
    
    public String getHeartTexture() {
        return "blocks/log_oak_top";
    }
    
    public String getDoorLowerTexture() {
        return "blocks/door_wood_lower";
    }
    
    public String getDoorUpperTexture() {
        return "blocks/door_wood_upper";
    }
    
    public String getBarkTexture() {
        return "blocks/log_oak";
    }
    
    public int getMetadata() {
        return 0;
    }
    
    static {
        VALUES = values();
    }
}
