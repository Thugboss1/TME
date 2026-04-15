// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.block.property;

import java.util.EnumSet;
import java.util.Set;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.PropertyInteger;

public interface IImpetusCellInfo
{
    public static final PropertyInteger CELL_INFO = PropertyInteger.func_177719_a("ta_cell_info", 0, 15);
    
    default boolean isCellPresent(final int prop, final EnumFacing side) {
        return side.func_176736_b() > -1 && (prop >> side.func_176736_b() & 0x1) == 0x1;
    }
    
    default Set<EnumFacing> getCellDirections(final int prop) {
        final EnumSet<EnumFacing> ret = EnumSet.noneOf(EnumFacing.class);
        for (int i = 0; i < EnumFacing.field_176754_o.length; ++i) {
            if ((prop >> i & 0x1) == 0x1) {
                ret.add(EnumFacing.func_176731_b(i));
            }
        }
        return ret;
    }
    
    default int getNumberOfCells(final int prop) {
        return Integer.bitCount(prop & 0xF);
    }
    
    default int setCellPresent(final int prop, final EnumFacing side, final boolean present) {
        if (side.func_176736_b() > -1) {
            return present ? (prop | 1 << side.func_176736_b()) : (prop & ~(1 << side.func_176736_b()));
        }
        return prop;
    }
}
