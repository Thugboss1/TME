// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.enums;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum BOPFlowers implements IStringSerializable, IPagedVariants
{
    CLOVER, 
    SWAMPFLOWER, 
    DEATHBLOOM, 
    GLOWFLOWER, 
    BLUE_HYDRANGEA, 
    ORANGE_COSMOS, 
    PINK_DAFFODIL, 
    WILDFLOWER, 
    VIOLET, 
    WHITE_ANEMONE, 
    ENDERLOTUS, 
    BROMELIAD, 
    WILTED_LILY, 
    PINK_HIBISCUS, 
    LILY_OF_THE_VALLEY, 
    BURNING_BLOSSOM, 
    LAVENDER, 
    GOLDENROD, 
    BLUEBELLS, 
    MINERS_DELIGHT, 
    ICY_IRIS, 
    ROSE;
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
}
