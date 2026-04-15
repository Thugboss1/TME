// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import net.minecraftforge.fluids.IFluidTank;

public enum EnumTankLevel
{
    EMPTY(0), 
    LOW(25), 
    MEDIUM(50), 
    HIGH(75), 
    MAXIMUM(100);
    
    private final int level;
    
    private EnumTankLevel(final int level) {
        this.level = level;
    }
    
    public int getLevelScaled(final int scale) {
        return this.level * scale / 100;
    }
    
    public static EnumTankLevel rateTankLevel(final IFluidTank tank) {
        return rateTankLevel(100 * tank.getFluidAmount() / tank.getCapacity());
    }
    
    public static EnumTankLevel rateTankLevel(final int scaled) {
        if (scaled < 5) {
            return EnumTankLevel.EMPTY;
        }
        if (scaled < 30) {
            return EnumTankLevel.LOW;
        }
        if (scaled < 60) {
            return EnumTankLevel.MEDIUM;
        }
        if (scaled < 90) {
            return EnumTankLevel.HIGH;
        }
        return EnumTankLevel.MAXIMUM;
    }
}
