// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.blocks;

import net.minecraft.block.Block;
import binnie.botany.modules.ModuleGardening;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IStringSerializable;

public enum PlantType implements IStringSerializable
{
    WEEDS("weeds", true), 
    WEEDS_LONG("weeds_long", true), 
    WEEDS_VERY_LONG("weeds_very_long", true), 
    DEAD_FLOWER("dead_flower"), 
    DECAYING_FLOWER("decaying_flower");
    
    private final String name;
    private final boolean isWeed;
    
    private PlantType(final String name) {
        this(name, false);
    }
    
    private PlantType(final String name, final boolean isWeed) {
        this.name = name;
        this.isWeed = isWeed;
    }
    
    public static PlantType getType(int meta) {
        if (meta >= values().length) {
            meta = values().length - 1;
        }
        return values()[meta];
    }
    
    public ItemStack get() {
        return new ItemStack((Block)ModuleGardening.plant, 1, this.ordinal());
    }
    
    public boolean isWeed() {
        return this.isWeed;
    }
    
    public String func_176610_l() {
        return this.name;
    }
}
