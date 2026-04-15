// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.function.Function;
import java.util.Comparator;
import java.util.ArrayList;
import binnie.core.util.I18N;
import binnie.core.ModId;
import java.util.Collection;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;

public class MachineSide
{
    public static final EnumSet<EnumFacing> TOP_AND_BOTTOM;
    public static final EnumSet<EnumFacing> NONE;
    public static final EnumSet<EnumFacing> TOP;
    public static final EnumSet<EnumFacing> BOTTOM;
    public static final EnumSet<EnumFacing> SIDES;
    private static final List<EnumFacing> ALL;
    
    public static String asString(final Collection<EnumFacing> sides) {
        if (sides.containsAll(MachineSide.ALL)) {
            return I18N.localise(ModId.CORE, "side.any", new Object[0]);
        }
        if (sides.isEmpty()) {
            return I18N.localise(ModId.CORE, "side.none", new Object[0]);
        }
        if (sides.containsAll(MachineSide.SIDES) && MachineSide.SIDES.containsAll(sides)) {
            return I18N.localise(ModId.CORE, "side.sides", new Object[0]);
        }
        final StringBuilder text = new StringBuilder();
        boolean firstSide = true;
        final List<EnumFacing> sortedSides = new ArrayList<EnumFacing>(sides);
        sortedSides.sort(Comparator.comparing((Function<? super EnumFacing, ? extends Comparable>)MachineSide.ALL::indexOf));
        for (final EnumFacing side : sortedSides) {
            final String localized = I18N.localise(ModId.CORE, "side." + side.func_176610_l(), new Object[0]);
            if (firstSide) {
                firstSide = false;
            }
            else {
                text.append(", ");
            }
            text.append(localized);
        }
        return text.toString();
    }
    
    static {
        TOP_AND_BOTTOM = EnumSet.of(EnumFacing.UP, EnumFacing.DOWN);
        NONE = EnumSet.noneOf(EnumFacing.class);
        TOP = EnumSet.of(EnumFacing.UP);
        BOTTOM = EnumSet.of(EnumFacing.DOWN);
        SIDES = EnumSet.of(EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.EAST, EnumFacing.WEST);
        ALL = (List)ImmutableList.of((Object)EnumFacing.UP, (Object)EnumFacing.DOWN, (Object)EnumFacing.NORTH, (Object)EnumFacing.SOUTH, (Object)EnumFacing.EAST, (Object)EnumFacing.WEST);
    }
}
