// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.util;

import appeng.util.Platform;
import appeng.api.storage.data.IAEFluidStack;
import java.util.Comparator;
import appeng.api.config.SortDir;

public class FluidSorters
{
    private static SortDir Direction;
    public static final Comparator<IAEFluidStack> CONFIG_BASED_SORT_BY_NAME;
    public static final Comparator<IAEFluidStack> CONFIG_BASED_SORT_BY_MOD;
    public static final Comparator<IAEFluidStack> CONFIG_BASED_SORT_BY_SIZE;
    
    private static SortDir getDirection() {
        return FluidSorters.Direction;
    }
    
    public static void setDirection(final SortDir direction) {
        FluidSorters.Direction = direction;
    }
    
    static {
        FluidSorters.Direction = SortDir.ASCENDING;
        CONFIG_BASED_SORT_BY_NAME = ((o1, o2) -> {
            if (getDirection() == SortDir.ASCENDING) {
                return Platform.getFluidDisplayName(o1).compareToIgnoreCase(Platform.getFluidDisplayName(o2));
            }
            else {
                return Platform.getFluidDisplayName(o2).compareToIgnoreCase(Platform.getFluidDisplayName(o1));
            }
        });
        CONFIG_BASED_SORT_BY_MOD = new Comparator<IAEFluidStack>() {
            @Override
            public int compare(final IAEFluidStack o1, final IAEFluidStack o2) {
                final AEFluidStack op1 = (AEFluidStack)o1;
                final AEFluidStack op2 = (AEFluidStack)o2;
                if (getDirection() == SortDir.ASCENDING) {
                    return this.secondarySort(Platform.getModId(op1).compareToIgnoreCase(Platform.getModId(op2)), o2, o1);
                }
                return this.secondarySort(Platform.getModId(op2).compareToIgnoreCase(Platform.getModId(op1)), o1, o2);
            }
            
            private int secondarySort(final int compareToIgnoreCase, final IAEFluidStack o1, final IAEFluidStack o2) {
                if (compareToIgnoreCase == 0) {
                    return Platform.getFluidDisplayName(o2).compareToIgnoreCase(Platform.getFluidDisplayName(o1));
                }
                return compareToIgnoreCase;
            }
        };
        CONFIG_BASED_SORT_BY_SIZE = ((o1, o2) -> {
            if (getDirection() == SortDir.ASCENDING) {
                return Long.compare(o2.getStackSize(), o1.getStackSize());
            }
            else {
                return Long.compare(o1.getStackSize(), o2.getStackSize());
            }
        });
    }
}
