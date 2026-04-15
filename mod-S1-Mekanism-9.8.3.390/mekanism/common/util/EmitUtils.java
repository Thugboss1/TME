// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import java.util.function.BiConsumer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import mekanism.common.base.target.EnergyAcceptorTarget;
import mekanism.common.base.target.Target;
import mekanism.common.base.SplitInfo;
import java.util.Set;

public class EmitUtils
{
    private static <HANDLER, TYPE extends Number & Comparable<TYPE>, EXTRA, TARGET extends Target<HANDLER, TYPE, EXTRA>> TYPE sendToAcceptors(final Set<TARGET> availableTargets, final int totalTargets, final SplitInfo<TYPE> splitInfo, final EXTRA toSend) {
        if (availableTargets.isEmpty() || totalTargets == 0) {
            return splitInfo.getTotalSent();
        }
        availableTargets.forEach(target -> target.sendPossible(toSend, splitInfo));
        while (splitInfo.amountPerChanged) {
            splitInfo.amountPerChanged = false;
            availableTargets.forEach(target -> target.shiftNeeded(splitInfo));
        }
        availableTargets.forEach(target -> target.sendRemainingSplit(splitInfo));
        return splitInfo.getTotalSent();
    }
    
    public static <HANDLER, EXTRA, TARGET extends Target<HANDLER, Integer, EXTRA>> int sendToAcceptors(final Set<TARGET> availableTargets, final int totalTargets, final int amountToSplit, final EXTRA toSend) {
        return sendToAcceptors(availableTargets, totalTargets, (SplitInfo<Integer>)new SplitInfo.IntegerSplitInfo(amountToSplit, totalTargets), toSend);
    }
    
    public static double sendToAcceptors(final Set<EnergyAcceptorTarget> availableTargets, final int totalTargets, final double amountToSplit) {
        return sendToAcceptors(availableTargets, totalTargets, (SplitInfo<Double>)new SplitInfo.DoubleSplitInfo(amountToSplit, totalTargets), amountToSplit);
    }
    
    public static void forEachSide(final World world, final BlockPos center, final Iterable<EnumFacing> sides, final BiConsumer<TileEntity, EnumFacing> action) {
        if (sides != null) {
            for (final EnumFacing side : sides) {
                final BlockPos pos = center.func_177972_a(side);
                if (world.func_175667_e(pos)) {
                    final TileEntity tileEntity = world.func_175625_s(pos);
                    if (tileEntity == null) {
                        continue;
                    }
                    action.accept(tileEntity, side);
                }
            }
        }
    }
}
