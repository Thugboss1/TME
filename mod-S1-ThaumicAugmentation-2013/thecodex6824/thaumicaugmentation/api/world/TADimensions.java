// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.world;

import net.minecraft.world.DimensionType;

public final class TADimensions
{
    public static DimensionType EMPTINESS;
    
    private TADimensions() {
    }
    
    public static DimensionType[] getAllDimensions() {
        return new DimensionType[] { TADimensions.EMPTINESS };
    }
}
