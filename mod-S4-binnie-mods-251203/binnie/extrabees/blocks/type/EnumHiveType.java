// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.blocks.type;

import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import forestry.api.apiculture.IHiveDrop;
import java.util.List;
import net.minecraft.util.IStringSerializable;

public enum EnumHiveType implements IStringSerializable
{
    WATER, 
    ROCK, 
    NETHER, 
    MARBLE;
    
    private final List<IHiveDrop> drops;
    
    private EnumHiveType() {
        this.drops = new ArrayList<IHiveDrop>();
    }
    
    public void addDrops(final IHiveDrop... drops) {
        this.drops.addAll(Arrays.asList(drops));
    }
    
    public List<IHiveDrop> getDrops() {
        return this.drops;
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    public static EnumHiveType getHiveTypeForMeta(final int meta) {
        if (meta < 0 || meta >= values().length) {
            return EnumHiveType.ROCK;
        }
        return values()[meta];
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase();
    }
}
