// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming;

import forestry.core.utils.TopDownBlockPosComparator;
import java.util.Comparator;
import net.minecraft.init.Blocks;
import java.util.Collections;
import forestry.api.farming.ICrop;
import java.util.Collection;
import java.util.Iterator;
import forestry.api.farming.IFarmListener;
import forestry.api.farming.IFarmLogic;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import forestry.api.farming.FarmDirection;
import net.minecraft.block.Block;
import com.google.common.collect.ImmutableSet;

public class FarmHelper
{
    public static final ImmutableSet<Block> bricks;
    
    private static FarmDirection getLayoutDirection(final FarmDirection farmSide) {
        switch (farmSide) {
            case NORTH: {
                return FarmDirection.WEST;
            }
            case WEST: {
                return FarmDirection.SOUTH;
            }
            case SOUTH: {
                return FarmDirection.EAST;
            }
            case EAST: {
                return FarmDirection.NORTH;
            }
            default: {
                return null;
            }
        }
    }
    
    private static FarmDirection getOpposite(final FarmDirection farmDirection) {
        final EnumFacing forgeDirection = farmDirection.getFacing();
        final EnumFacing forgeDirectionOpposite = forgeDirection.func_176734_d();
        return FarmDirection.getFarmDirection(forgeDirectionOpposite);
    }
    
    private static BlockPos getFarmMultiblockCorner(final BlockPos start, final FarmDirection farmSide, final FarmDirection layoutDirection, final BlockPos minFarmCoord, final BlockPos maxFarmCoord) {
        final BlockPos edge = getFarmMultiblockEdge(start, farmSide, maxFarmCoord, minFarmCoord);
        return getFarmMultiblockEdge(edge, getOpposite(layoutDirection), maxFarmCoord, minFarmCoord);
    }
    
    private static BlockPos getFarmMultiblockEdge(final BlockPos start, final FarmDirection direction, final BlockPos maxFarmCoord, final BlockPos minFarmCoord) {
        switch (direction) {
            case NORTH: {
                return new BlockPos(start.func_177958_n(), start.func_177956_o(), minFarmCoord.func_177952_p());
            }
            case EAST: {
                return new BlockPos(maxFarmCoord.func_177958_n(), start.func_177956_o(), start.func_177952_p());
            }
            case SOUTH: {
                return new BlockPos(start.func_177958_n(), start.func_177956_o(), maxFarmCoord.func_177952_p());
            }
            case WEST: {
                return new BlockPos(minFarmCoord.func_177958_n(), start.func_177956_o(), start.func_177952_p());
            }
            default: {
                throw new IllegalArgumentException("Invalid farm direction: " + direction);
            }
        }
    }
    
    public static void createTargets(final World world, final IFarmHousing farmHousing, final Map<FarmDirection, List<FarmTarget>> targets, final BlockPos targetStart, final int allowedExtent, final int farmSizeNorthSouth, final int farmSizeEastWest, final BlockPos minFarmCoord, final BlockPos maxFarmCoord) {
        for (final FarmDirection farmSide : FarmDirection.values()) {
            int farmWidth;
            if (farmSide == FarmDirection.NORTH || farmSide == FarmDirection.SOUTH) {
                farmWidth = farmSizeEastWest;
            }
            else {
                farmWidth = farmSizeNorthSouth;
            }
            final int targetMaxLimit = allowedExtent + farmWidth;
            final FarmDirection layoutDirection = getLayoutDirection(farmSide);
            final List<FarmTarget> farmSideTargets = new ArrayList<FarmTarget>();
            targets.put(farmSide, farmSideTargets);
            BlockPos targetLocation = getFarmMultiblockCorner(targetStart, farmSide, layoutDirection, minFarmCoord, maxFarmCoord);
            final BlockPos firstLocation = targetLocation.func_177972_a(farmSide.getFacing());
            final BlockPos firstGroundPosition = getGroundPosition(world, farmHousing, firstLocation);
            if (firstGroundPosition != null) {
                final int groundHeight = firstGroundPosition.func_177956_o();
                for (int i = 0; i < allowedExtent; ++i) {
                    targetLocation = targetLocation.func_177972_a(farmSide.getFacing());
                    final BlockPos groundLocation = new BlockPos(targetLocation.func_177958_n(), groundHeight, targetLocation.func_177952_p());
                    if (!world.func_175667_e(groundLocation)) {
                        break;
                    }
                    if (!farmHousing.isValidPlatform(world, groundLocation)) {
                        break;
                    }
                    int targetLimit = targetMaxLimit;
                    if (!farmHousing.isSquare()) {
                        targetLimit = targetMaxLimit - i - 1;
                    }
                    final FarmTarget target = new FarmTarget(targetLocation, layoutDirection, targetLimit);
                    farmSideTargets.add(target);
                }
            }
        }
    }
    
    @Nullable
    private static BlockPos getGroundPosition(final World world, final IFarmHousing farmHousing, final BlockPos targetPosition) {
        if (!world.func_175667_e(targetPosition)) {
            return null;
        }
        for (int yOffset = 2; yOffset > -4; --yOffset) {
            final BlockPos position = targetPosition.func_177982_a(0, yOffset, 0);
            if (world.func_175667_e(position) && farmHousing.isValidPlatform(world, position)) {
                return position;
            }
        }
        return null;
    }
    
    public static boolean isCycleCanceledByListeners(final IFarmLogic logic, final FarmDirection direction, final Iterable<IFarmListener> farmListeners) {
        for (final IFarmListener listener : farmListeners) {
            if (listener.cancelTask(logic, direction)) {
                return true;
            }
        }
        return false;
    }
    
    public static void setExtents(final World world, final IFarmHousing farmHousing, final Map<FarmDirection, List<FarmTarget>> targets) {
        for (final List<FarmTarget> targetsList : targets.values()) {
            if (!targetsList.isEmpty()) {
                final BlockPos groundPosition = getGroundPosition(world, farmHousing, targetsList.get(0).getStart());
                for (final FarmTarget target : targetsList) {
                    target.setExtentAndYOffset(world, groundPosition, farmHousing);
                }
            }
        }
    }
    
    public static boolean cultivateTarget(final World world, final IFarmHousing farmHousing, final FarmTarget target, final IFarmLogic logic, final Iterable<IFarmListener> farmListeners) {
        final BlockPos targetPosition = target.getStart().func_177982_a(0, target.getYOffset(), 0);
        if (logic.cultivate(world, farmHousing, targetPosition, target.getDirection(), target.getExtent())) {
            for (final IFarmListener listener : farmListeners) {
                listener.hasCultivated(logic, targetPosition, target.getDirection(), target.getExtent());
            }
            return true;
        }
        return false;
    }
    
    public static Collection<ICrop> harvestTargets(final World world, final List<FarmTarget> farmTargets, final IFarmLogic logic, final Iterable<IFarmListener> farmListeners) {
        for (final FarmTarget target : farmTargets) {
            final Collection<ICrop> harvested = harvestTarget(world, target, logic, farmListeners);
            if (!harvested.isEmpty()) {
                return harvested;
            }
        }
        return (Collection<ICrop>)Collections.emptyList();
    }
    
    public static Collection<ICrop> harvestTarget(final World world, final FarmTarget target, final IFarmLogic logic, final Iterable<IFarmListener> farmListeners) {
        final BlockPos pos = target.getStart().func_177982_a(0, target.getYOffset(), 0);
        final Collection<ICrop> harvested = logic.harvest(world, pos, target.getDirection(), target.getExtent());
        if (!harvested.isEmpty()) {
            for (final IFarmListener listener : farmListeners) {
                listener.hasScheduledHarvest(harvested, logic, pos, target.getDirection(), target.getExtent());
            }
        }
        return harvested;
    }
    
    static {
        bricks = ImmutableSet.of((Object)Blocks.field_150336_V, (Object)Blocks.field_150417_aV, (Object)Blocks.field_150322_A, (Object)Blocks.field_150385_bj, (Object)Blocks.field_150371_ca);
    }
    
    public enum Stage
    {
        CULTIVATE, 
        HARVEST;
        
        public Stage next() {
            if (this == Stage.CULTIVATE) {
                return Stage.HARVEST;
            }
            return Stage.CULTIVATE;
        }
    }
    
    public static class FarmWorkStatus
    {
        public boolean didWork;
        public boolean hasFarmland;
        public boolean hasFertilizer;
        public boolean hasLiquid;
        
        public FarmWorkStatus() {
            this.didWork = false;
            this.hasFarmland = false;
            this.hasFertilizer = true;
            this.hasLiquid = true;
        }
    }
    
    public static class TopDownICropComparator implements Comparator<ICrop>
    {
        public static final TopDownICropComparator INSTANCE;
        
        private TopDownICropComparator() {
        }
        
        @Override
        public int compare(final ICrop o1, final ICrop o2) {
            return TopDownBlockPosComparator.INSTANCE.compare(o1.getPosition(), o2.getPosition());
        }
        
        static {
            INSTANCE = new TopDownICropComparator();
        }
    }
}
