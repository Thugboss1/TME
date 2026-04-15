// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import mekanism.api.transmitters.IGridTransmitter;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nonnull;
import java.util.EnumSet;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Iterator;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashMap;
import mekanism.common.tile.TileEntityLogisticalSorter;
import mekanism.common.util.InventoryUtils;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import net.minecraft.world.World;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Collections;
import mekanism.common.transmitters.grid.InventoryNetwork;
import java.util.List;
import mekanism.common.base.ILogisticalTransporter;

public final class TransporterPathfinder
{
    public static List<Destination> getPaths(final ILogisticalTransporter start, final TransporterStack stack, final TransitRequest request, final int min) {
        final InventoryNetwork network = ((IGridTransmitter<ACCEPTOR, InventoryNetwork, BUFFER>)start).getTransmitterNetwork();
        if (network == null) {
            return Collections.emptyList();
        }
        final List<InventoryNetwork.AcceptorData> acceptors = network.calculateAcceptors(request, stack);
        return acceptors.stream().map(data -> getPath(data, start, stack, min)).filter(Objects::nonNull).sorted().collect((Collector<? super Object, ?, List<Destination>>)Collectors.toList());
    }
    
    private static boolean checkPath(final World world, final List<Coord4D> path, final TransporterStack stack) {
        for (int i = path.size() - 1; i > 0; --i) {
            final TileEntity tile = path.get(i).getTileEntity((IBlockAccess)world);
            final ILogisticalTransporter transporter = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, null);
            if (transporter == null || (transporter.getColor() != null && transporter.getColor() != stack.color)) {
                return false;
            }
        }
        return true;
    }
    
    private static Destination getPath(final InventoryNetwork.AcceptorData data, final ILogisticalTransporter start, final TransporterStack stack, final int min) {
        final TransitRequest.TransitResponse response = data.getResponse();
        if (response.getSendingAmount() >= min) {
            final Coord4D dest = data.getLocation();
            final List<Coord4D> test = PathfinderCache.getCache(start.coord(), dest, data.getSides());
            if (test != null && checkPath(start.world(), test, stack)) {
                return new Destination(test, false, response, 0.0).calculateScore(start.world());
            }
            final Pathfinder p = new Pathfinder(new Pathfinder.DestChecker() {
                @Override
                public boolean isValid(final TransporterStack stack, final EnumFacing dir, final TileEntity tile) {
                    return InventoryUtils.canInsert(tile, stack.color, response.getStack(), dir, false);
                }
            }, start.world(), dest, start.coord(), stack);
            final List<Coord4D> path = p.getPath();
            if (path.size() >= 2) {
                PathfinderCache.addCachedPath(new PathfinderCache.PathData(start.coord(), dest, p.getSide()), path);
                return new Destination(path, false, response, p.finalScore);
            }
        }
        return null;
    }
    
    public static Destination getNewBasePath(final ILogisticalTransporter start, final TransporterStack stack, final TransitRequest request, final int min) {
        final List<Destination> paths = getPaths(start, stack, request, min);
        if (paths.isEmpty()) {
            return null;
        }
        return paths.get(0);
    }
    
    public static Destination getNewRRPath(final ILogisticalTransporter start, final TransporterStack stack, final TransitRequest request, final TileEntityLogisticalSorter outputter, final int min) {
        final List<Destination> paths = getPaths(start, stack, request, min);
        final Map<Coord4D, Destination> destPaths = new HashMap<Coord4D, Destination>();
        for (final Destination d : paths) {
            final Coord4D dest = d.getPath().get(0);
            final Destination destination = destPaths.get(dest);
            if (destination == null || destination.getPath().size() < d.getPath().size()) {
                destPaths.put(dest, d);
            }
        }
        final List<Destination> dests = new ArrayList<Destination>(destPaths.values());
        Collections.sort(dests);
        Destination closest = null;
        if (!dests.isEmpty()) {
            if (outputter.rrIndex <= dests.size() - 1) {
                closest = dests.get(outputter.rrIndex);
                if (outputter.rrIndex == dests.size() - 1) {
                    outputter.rrIndex = 0;
                }
                else if (outputter.rrIndex < dests.size() - 1) {
                    ++outputter.rrIndex;
                }
            }
            else {
                closest = dests.get(dests.size() - 1);
                outputter.rrIndex = 0;
            }
        }
        return closest;
    }
    
    public static Pair<List<Coord4D>, TransporterStack.Path> getIdlePath(final ILogisticalTransporter start, final TransporterStack stack) {
        if (stack.homeLocation != null) {
            final Pathfinder p = new Pathfinder(new Pathfinder.DestChecker() {
                @Override
                public boolean isValid(final TransporterStack stack, final EnumFacing side, final TileEntity tile) {
                    return InventoryUtils.canInsert(tile, stack.color, stack.itemStack, side, true);
                }
            }, start.world(), stack.homeLocation, start.coord(), stack);
            final List<Coord4D> path = p.getPath();
            if (path.size() >= 2) {
                return (Pair<List<Coord4D>, TransporterStack.Path>)Pair.of((Object)path, (Object)TransporterStack.Path.HOME);
            }
            stack.homeLocation = null;
        }
        final IdlePath d = new IdlePath(start.world(), start.coord(), stack);
        final Destination dest = d.find();
        if (dest == null) {
            return null;
        }
        return (Pair<List<Coord4D>, TransporterStack.Path>)Pair.of((Object)dest.getPath(), (Object)dest.getPathType());
    }
    
    public static class IdlePath
    {
        private World world;
        private Coord4D start;
        private TransporterStack transportStack;
        
        public IdlePath(final World world, final Coord4D obj, final TransporterStack stack) {
            this.world = world;
            this.start = obj;
            this.transportStack = stack;
        }
        
        public Destination find() {
            final ArrayList<Coord4D> ret = new ArrayList<Coord4D>();
            ret.add(this.start);
            if (this.transportStack.idleDir == null) {
                final EnumFacing newSide = this.findSide();
                if (newSide == null) {
                    return null;
                }
                this.loopSide(ret, this.transportStack.idleDir = newSide);
                return new Destination(ret, true, null, 0.0).setPathType(TransporterStack.Path.NONE);
            }
            else {
                final TileEntity tile = this.start.offset(this.transportStack.idleDir).getTileEntity((IBlockAccess)this.world);
                if (this.transportStack.canInsertToTransporter(tile, this.transportStack.idleDir)) {
                    this.loopSide(ret, this.transportStack.idleDir);
                    return new Destination(ret, true, null, 0.0).setPathType(TransporterStack.Path.NONE);
                }
                final TransitRequest request = TransitRequest.getFromTransport(this.transportStack);
                final Destination newPath = TransporterPathfinder.getNewBasePath(CapabilityUtils.getCapability((ICapabilityProvider)this.start.getTileEntity((IBlockAccess)this.world), Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, null), this.transportStack, request, 0);
                if (newPath != null && newPath.getResponse() != null) {
                    this.transportStack.idleDir = null;
                    newPath.setPathType(TransporterStack.Path.DEST);
                    return newPath;
                }
                final EnumFacing newSide2 = this.findSide();
                if (newSide2 == null) {
                    return null;
                }
                this.loopSide(ret, this.transportStack.idleDir = newSide2);
                return new Destination(ret, true, null, 0.0).setPathType(TransporterStack.Path.NONE);
            }
        }
        
        private void loopSide(final List<Coord4D> list, final EnumFacing side) {
            int count = 1;
            while (true) {
                final Coord4D coord = this.start.offset(side, count);
                if (!this.transportStack.canInsertToTransporter(coord.getTileEntity((IBlockAccess)this.world), side)) {
                    break;
                }
                list.add(coord);
                ++count;
            }
        }
        
        private EnumFacing findSide() {
            if (this.transportStack.idleDir == null) {
                for (final EnumFacing side : EnumFacing.field_82609_l) {
                    final TileEntity tile = this.start.offset(side).getTileEntity((IBlockAccess)this.world);
                    if (this.transportStack.canInsertToTransporter(tile, side)) {
                        return side;
                    }
                }
            }
            else {
                final EnumFacing opposite = this.transportStack.idleDir.func_176734_d();
                for (final EnumFacing side2 : EnumSet.complementOf((EnumSet<Enum>)EnumSet.of((E)opposite))) {
                    final TileEntity tile2 = this.start.offset(side2).getTileEntity((IBlockAccess)this.world);
                    if (this.transportStack.canInsertToTransporter(tile2, side2)) {
                        return side2;
                    }
                }
                final TileEntity tile3 = this.start.offset(opposite).getTileEntity((IBlockAccess)this.world);
                if (this.transportStack.canInsertToTransporter(tile3, opposite)) {
                    return opposite;
                }
            }
            return null;
        }
    }
    
    public static class Destination implements Comparable<Destination>
    {
        private List<Coord4D> path;
        private TransporterStack.Path pathType;
        private TransitRequest.TransitResponse response;
        private double score;
        
        public Destination(final List<Coord4D> list, final boolean inv, final TransitRequest.TransitResponse ret, final double gScore) {
            this.path = new ArrayList<Coord4D>(list);
            if (inv) {
                Collections.reverse(this.path);
            }
            this.response = ret;
            this.score = gScore;
        }
        
        public Destination setPathType(final TransporterStack.Path type) {
            this.pathType = type;
            return this;
        }
        
        public Destination calculateScore(final World world) {
            this.score = 0.0;
            for (final Coord4D location : this.path) {
                final ILogisticalTransporter capability = CapabilityUtils.getCapability((ICapabilityProvider)location.getTileEntity((IBlockAccess)world), Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, null);
                if (capability != null) {
                    this.score += capability.getCost();
                }
            }
            return this;
        }
        
        @Override
        public int hashCode() {
            int code = 1;
            code = 31 * code + this.path.hashCode();
            return code;
        }
        
        @Override
        public boolean equals(final Object dest) {
            return dest instanceof Destination && ((Destination)dest).path.equals(this.path);
        }
        
        @Override
        public int compareTo(@Nonnull final Destination dest) {
            if (this.score < dest.score) {
                return -1;
            }
            if (this.score > dest.score) {
                return 1;
            }
            return this.path.size() - dest.path.size();
        }
        
        public TransitRequest.TransitResponse getResponse() {
            return this.response;
        }
        
        public TransporterStack.Path getPathType() {
            return this.pathType;
        }
        
        public List<Coord4D> getPath() {
            return this.path;
        }
    }
    
    public static class Pathfinder
    {
        private final Set<Coord4D> openSet;
        private final Set<Coord4D> closedSet;
        private final Map<Coord4D, Coord4D> navMap;
        private final Map<Coord4D, Double> gScore;
        private final Map<Coord4D, Double> fScore;
        private final Coord4D start;
        private final Coord4D finalNode;
        private final TransporterStack transportStack;
        private final DestChecker destChecker;
        private double finalScore;
        private EnumFacing side;
        private List<Coord4D> results;
        private World world;
        
        public Pathfinder(final DestChecker checker, final World world, final Coord4D finishObj, final Coord4D startObj, final TransporterStack stack) {
            this.destChecker = checker;
            this.world = world;
            this.finalNode = finishObj;
            this.start = startObj;
            this.transportStack = stack;
            this.openSet = new HashSet<Coord4D>();
            this.closedSet = new HashSet<Coord4D>();
            this.navMap = new HashMap<Coord4D, Coord4D>();
            this.gScore = new HashMap<Coord4D, Double>();
            this.fScore = new HashMap<Coord4D, Double>();
            this.results = new ArrayList<Coord4D>();
            this.find(this.start);
        }
        
        public boolean find(final Coord4D start) {
            this.openSet.add(start);
            this.gScore.put(start, 0.0);
            this.fScore.put(start, this.gScore.get(start) + this.getEstimate(start, this.finalNode));
            int blockCount = 0;
            for (final EnumFacing direction : EnumFacing.field_82609_l) {
                final Coord4D neighbor = start.offset(direction);
                if (!this.transportStack.canInsertToTransporter(neighbor.getTileEntity((IBlockAccess)this.world), direction) && (!neighbor.equals(this.finalNode) || !this.destChecker.isValid(this.transportStack, direction, neighbor.getTileEntity((IBlockAccess)this.world)))) {
                    ++blockCount;
                }
            }
            if (blockCount >= 6) {
                return false;
            }
            final double maxSearchDistance = start.distanceTo(this.finalNode) * 2;
            final List<EnumFacing> directionsToCheck = new ArrayList<EnumFacing>();
            final Coord4D[] neighbors = new Coord4D[EnumFacing.field_82609_l.length];
            final TileEntity[] neighborEntities = new TileEntity[neighbors.length];
            while (!this.openSet.isEmpty()) {
                Coord4D currentNode = null;
                double lowestFScore = 0.0;
                for (final Coord4D node : this.openSet) {
                    if (currentNode == null || this.fScore.get(node) < lowestFScore) {
                        currentNode = node;
                        lowestFScore = this.fScore.get(node);
                    }
                }
                if (currentNode == null) {
                    break;
                }
                if (start.distanceTo(currentNode) > maxSearchDistance) {
                    break;
                }
                this.openSet.remove(currentNode);
                this.closedSet.add(currentNode);
                final TileEntity currentNodeTile = currentNode.getTileEntity((IBlockAccess)this.world);
                final ILogisticalTransporter currentNodeTransporter = CapabilityUtils.getCapability((ICapabilityProvider)currentNodeTile, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, null);
                directionsToCheck.clear();
                for (final EnumFacing direction2 : EnumFacing.field_82609_l) {
                    final Coord4D neighbor2 = currentNode.offset(direction2);
                    neighbors[direction2.ordinal()] = neighbor2;
                    final TileEntity neighborEntity = neighbor2.getTileEntity((IBlockAccess)this.world);
                    neighborEntities[direction2.ordinal()] = neighborEntity;
                    if (currentNodeTransporter == null || currentNodeTransporter.canEmitTo(neighborEntity, direction2) || (neighbor2.equals(this.finalNode) && this.destChecker.isValid(this.transportStack, direction2, neighborEntities[direction2.ordinal()]))) {
                        directionsToCheck.add(direction2);
                    }
                }
                final double currentScore = this.gScore.get(currentNode);
                for (final EnumFacing direction2 : directionsToCheck) {
                    final Coord4D neighbor2 = neighbors[direction2.ordinal()];
                    final TileEntity neighborEntity = neighborEntities[direction2.ordinal()];
                    if (this.transportStack.canInsertToTransporter(neighborEntity, direction2)) {
                        final double tentativeG = currentScore + CapabilityUtils.getCapability((ICapabilityProvider)neighborEntity, Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY, direction2.func_176734_d()).getCost();
                        if (this.closedSet.contains(neighbor2) && tentativeG >= this.gScore.get(neighbor2)) {
                            continue;
                        }
                        if (this.openSet.contains(neighbor2) && tentativeG >= this.gScore.get(neighbor2)) {
                            continue;
                        }
                        this.navMap.put(neighbor2, currentNode);
                        this.gScore.put(neighbor2, tentativeG);
                        this.fScore.put(neighbor2, this.gScore.get(neighbor2) + this.getEstimate(neighbor2, this.finalNode));
                        this.openSet.add(neighbor2);
                    }
                    else {
                        if (neighbor2.equals(this.finalNode) && this.destChecker.isValid(this.transportStack, direction2, neighborEntity)) {
                            this.side = direction2;
                            this.results = this.reconstructPath(this.navMap, currentNode);
                            return true;
                        }
                        continue;
                    }
                }
            }
            return false;
        }
        
        private List<Coord4D> reconstructPath(final Map<Coord4D, Coord4D> naviMap, final Coord4D currentNode) {
            final List<Coord4D> path = new ArrayList<Coord4D>();
            path.add(currentNode);
            if (naviMap.containsKey(currentNode)) {
                path.addAll(this.reconstructPath(naviMap, naviMap.get(currentNode)));
            }
            this.finalScore = this.gScore.get(currentNode) + currentNode.distanceTo(this.finalNode);
            return path;
        }
        
        public List<Coord4D> getPath() {
            final List<Coord4D> path = new ArrayList<Coord4D>();
            path.add(this.finalNode);
            path.addAll(this.results);
            return path;
        }
        
        public EnumFacing getSide() {
            return this.side;
        }
        
        private double getEstimate(final Coord4D start, final Coord4D target2) {
            return start.distanceTo(target2);
        }
        
        public static class DestChecker
        {
            public boolean isValid(final TransporterStack stack, final EnumFacing side, final TileEntity tile) {
                return false;
            }
        }
    }
}
