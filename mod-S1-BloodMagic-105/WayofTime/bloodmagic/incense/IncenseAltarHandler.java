// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.incense;

import java.util.TreeMap;
import java.util.Iterator;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class IncenseAltarHandler
{
    public static Map<Integer, List<IncenseAltarComponent>> incenseComponentMap;
    public static double[] incenseBonuses;
    public static double[] tranquilityRequired;
    public static int[] roadsRequired;
    
    public static void registerIncenseComponent(final int altarLevel, final IncenseAltarComponent component) {
        if (IncenseAltarHandler.incenseComponentMap.containsKey(altarLevel)) {
            IncenseAltarHandler.incenseComponentMap.get(altarLevel).add(component);
        }
        else {
            final List<IncenseAltarComponent> list = new ArrayList<IncenseAltarComponent>();
            list.add(component);
            IncenseAltarHandler.incenseComponentMap.put(altarLevel, list);
        }
    }
    
    public static void registerIncenseComponent(final int altarLevel, final BlockPos offsetPos, final Block block, final IBlockState state) {
        registerIncenseComponent(altarLevel, new IncenseAltarComponent(offsetPos, block, state));
    }
    
    public static double getMaxIncenseBonusFromComponents(final World world, final BlockPos pos) {
        double accumulatedBonus = 0.0;
        for (int i = 0; i < IncenseAltarHandler.incenseBonuses.length; ++i) {
            final double previousBonus = (i <= 0) ? 0.0 : IncenseAltarHandler.incenseBonuses[i - 1];
            final double nextBonus = IncenseAltarHandler.incenseBonuses[i];
            if (!IncenseAltarHandler.incenseComponentMap.containsKey(i)) {
                accumulatedBonus += nextBonus - previousBonus;
            }
            else {
                boolean hasAllComponentsThisTier = true;
                for (final IncenseAltarComponent component : IncenseAltarHandler.incenseComponentMap.get(i)) {
                    final BlockPos offsetPos = pos.func_177971_a((Vec3i)component.getOffset(EnumFacing.NORTH));
                    final IBlockState state = world.func_180495_p(offsetPos);
                    final Block block = state.func_177230_c();
                    if (component.doesBlockMatch(block, state)) {
                        hasAllComponentsThisTier = false;
                    }
                    else {
                        accumulatedBonus += (nextBonus - previousBonus) / IncenseAltarHandler.incenseComponentMap.get(i).size();
                    }
                }
                if (!hasAllComponentsThisTier) {
                    break;
                }
            }
        }
        return accumulatedBonus;
    }
    
    public static double getMaxIncenseBonusFromRoads(final int roads) {
        double previousBonus = 0.0;
        for (int i = 0; i < IncenseAltarHandler.incenseBonuses.length; ++i) {
            if (roads < IncenseAltarHandler.roadsRequired[i]) {
                return previousBonus;
            }
            previousBonus = IncenseAltarHandler.incenseBonuses[i];
        }
        return previousBonus;
    }
    
    public static double getIncenseBonusFromComponents(final World world, final BlockPos pos, final double tranquility, final int roads) {
        final double maxBonus = Math.min(getMaxIncenseBonusFromComponents(world, pos), getMaxIncenseBonusFromRoads(roads));
        double possibleBonus = 0.0;
        for (int i = 0; i < IncenseAltarHandler.incenseBonuses.length; ++i) {
            if (tranquility >= IncenseAltarHandler.tranquilityRequired[i]) {
                possibleBonus = IncenseAltarHandler.incenseBonuses[i];
            }
            else if (i >= 1) {
                possibleBonus += (IncenseAltarHandler.incenseBonuses[i] - possibleBonus) * (tranquility - IncenseAltarHandler.tranquilityRequired[i - 1]) / (IncenseAltarHandler.tranquilityRequired[i] - IncenseAltarHandler.tranquilityRequired[i - 1]);
                break;
            }
        }
        return Math.min(maxBonus, possibleBonus);
    }
    
    static {
        IncenseAltarHandler.incenseComponentMap = new TreeMap<Integer, List<IncenseAltarComponent>>();
        IncenseAltarHandler.incenseBonuses = new double[] { 0.2, 0.6, 1.2, 2.0, 3.0, 4.5 };
        IncenseAltarHandler.tranquilityRequired = new double[] { 0.0, 6.0, 14.14, 28.0, 44.09, 83.14 };
        IncenseAltarHandler.roadsRequired = new int[] { 0, 1, 4, 6, 8, 10, 12 };
    }
}
