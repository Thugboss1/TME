// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.multiblock;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import java.util.Deque;
import java.util.HashSet;
import mekanism.common.tile.TileEntityMultiblock;
import mekanism.api.Coord4D;
import java.util.Set;

public abstract class UpdateProtocol<T extends SynchronizedData<T>>
{
    public Set<Coord4D> iteratedNodes;
    public Set<Coord4D> innerNodes;
    public T structureFound;
    public TileEntityMultiblock<T> pointer;
    
    public UpdateProtocol(final TileEntityMultiblock<T> tileEntity) {
        this.iteratedNodes = new HashSet<Coord4D>();
        this.innerNodes = new HashSet<Coord4D>();
        this.structureFound = null;
        this.pointer = tileEntity;
    }
    
    public void loopThrough(final Coord4D coord, final Deque<Coord4D> queue) {
        final int origX = coord.x;
        final int origY = coord.y;
        final int origZ = coord.z;
        if (this.isCorner(origX, origY, origZ)) {
            int xmin = 0;
            int xmax = 0;
            int ymin = 0;
            int ymax = 0;
            int zmin = 0;
            int zmax = 0;
            if (this.isViableNode(origX + 1, origY, origZ)) {
                xmax = this.findViableNode(coord, 1, 0, 0);
            }
            else {
                xmin = this.findViableNode(coord, -1, 0, 0);
            }
            if (this.isViableNode(origX, origY + 1, origZ)) {
                ymax = this.findViableNode(coord, 0, 1, 0);
            }
            else {
                ymin = this.findViableNode(coord, 0, -1, 0);
            }
            if (this.isViableNode(origX, origY, origZ + 1)) {
                zmax = this.findViableNode(coord, 0, 0, 1);
            }
            else {
                zmin = this.findViableNode(coord, 0, 0, -1);
            }
            final Set<Coord4D> locations = new HashSet<Coord4D>();
            boolean isValid = true;
            final int minX = origX + xmin;
            final int maxX = origX + xmax;
            final int minY = origY + ymin;
            final int maxY = origY + ymax;
            final int minZ = origZ + zmin;
            final int maxZ = origZ + zmax;
            for (int x = xmin; x <= xmax; ++x) {
                final int xPos = origX + x;
                for (int y = ymin; y <= ymax; ++y) {
                    final int yPos = origY + y;
                    for (int z = zmin; z <= zmax; ++z) {
                        final int zPos = origZ + z;
                        if (x == xmin || x == xmax || y == ymin || y == ymax || z == zmin || z == zmax) {
                            if (!this.isViableNode(xPos, yPos, zPos) || (this.isFrame(coord.translate(x, y, z), minX, maxX, minY, maxY, minZ, maxZ) && !this.isValidFrame(xPos, yPos, zPos))) {
                                isValid = false;
                                break;
                            }
                            locations.add(coord.translate(x, y, z));
                        }
                        else {
                            if (!this.isValidInnerNode(xPos, yPos, zPos)) {
                                isValid = false;
                                break;
                            }
                            if (!this.isAir(xPos, yPos, zPos)) {
                                this.innerNodes.add(new Coord4D(xPos, yPos, zPos, this.pointer.func_145831_w().field_73011_w.getDimension()));
                            }
                        }
                    }
                    if (!isValid) {
                        break;
                    }
                }
                if (!isValid) {
                    break;
                }
            }
            if (isValid) {
                final int length = Math.abs(xmax - xmin) + 1;
                final int height = Math.abs(ymax - ymin) + 1;
                final int width = Math.abs(zmax - zmin) + 1;
                if (length <= 18 && height <= 18 && width <= 18) {
                    final T structure = this.getNewStructure();
                    structure.locations = locations;
                    structure.volLength = length;
                    structure.volHeight = height;
                    structure.volWidth = width;
                    structure.volume = structure.volLength * structure.volHeight * structure.volWidth;
                    structure.renderLocation = coord.translate(0, 1, 0);
                    structure.minLocation = coord.translate(xmin, ymin, zmin);
                    structure.maxLocation = coord.translate(xmax, ymax, zmax);
                    if (structure.volLength >= 3 && structure.volHeight >= 3 && structure.volWidth >= 3) {
                        this.onStructureCreated(structure, origX, origY, origZ, xmin, xmax, ymin, ymax, zmin, zmax);
                        if (structure.locations.contains(Coord4D.get(this.pointer)) && this.isCorrectCorner(coord, minX, minY, minZ) && this.canForm(structure)) {
                            this.structureFound = structure;
                            return;
                        }
                    }
                }
            }
        }
        this.innerNodes.clear();
        this.iteratedNodes.add(coord);
        if (this.iteratedNodes.size() > 2048) {
            return;
        }
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final Coord4D sideCoord = coord.offset(side);
            if (this.isViableNode(sideCoord.getPos()) && !this.iteratedNodes.contains(sideCoord)) {
                queue.addLast(sideCoord);
            }
        }
    }
    
    protected boolean canForm(final T structure) {
        return true;
    }
    
    public EnumFacing getSide(final Coord4D obj, final int xmin, final int xmax, final int ymin, final int ymax, final int zmin, final int zmax) {
        if (obj.x == xmin) {
            return EnumFacing.WEST;
        }
        if (obj.x == xmax) {
            return EnumFacing.EAST;
        }
        if (obj.y == ymin) {
            return EnumFacing.DOWN;
        }
        if (obj.y == ymax) {
            return EnumFacing.UP;
        }
        if (obj.z == zmin) {
            return EnumFacing.NORTH;
        }
        if (obj.z == zmax) {
            return EnumFacing.SOUTH;
        }
        return null;
    }
    
    protected boolean isAir(final int x, final int y, final int z) {
        return this.pointer.func_145831_w().func_175623_d(new BlockPos(x, y, z));
    }
    
    protected boolean isValidInnerNode(final int x, final int y, final int z) {
        return this.isAir(x, y, z);
    }
    
    private int findViableNode(final Coord4D orig, final int xShift, final int yShift, final int zShift) {
        int x = (xShift == 1) ? 1 : 0;
        for (int y = (yShift == 1) ? 1 : 0, z = (zShift == 1) ? 1 : 0; this.isViableNode(orig.x + x + xShift, orig.y + y + yShift, orig.z + z + zShift); x += xShift, y += yShift, z += zShift) {}
        int y;
        int z;
        return (x != 0) ? x : ((y != 0) ? y : z);
    }
    
    private boolean isCorner(final int x, final int y, final int z) {
        return (!this.isViableNode(x + 1, y, z) || !this.isViableNode(x - 1, y, z)) && (!this.isViableNode(x, y + 1, z) || !this.isViableNode(x, y - 1, z)) && (!this.isViableNode(x, y, z + 1) || !this.isViableNode(x, y, z - 1));
    }
    
    public boolean isViableNode(final int x, final int y, final int z) {
        final TileEntity tile = new Coord4D(x, y, z, this.pointer.func_145831_w().field_73011_w.getDimension()).getTileEntity((IBlockAccess)this.pointer.func_145831_w());
        return (tile instanceof IStructuralMultiblock && ((IStructuralMultiblock)tile).canInterface(this.pointer)) || MultiblockManager.areEqual(tile, this.pointer);
    }
    
    public boolean isViableNode(final BlockPos pos) {
        return this.isViableNode(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    private boolean isCorrectCorner(final Coord4D obj, final int xmin, final int ymin, final int zmin) {
        return obj.x == xmin && obj.y == ymin && obj.z == zmin;
    }
    
    private boolean isFrame(final Coord4D obj, final int xmin, final int xmax, final int ymin, final int ymax, final int zmin, final int zmax) {
        final boolean xMatches = obj.x == xmin || obj.x == xmax;
        final boolean yMatches = obj.y == ymin || obj.y == ymax;
        final boolean zMatches = obj.z == zmin || obj.z == zmax;
        return (xMatches && yMatches) || (xMatches && zMatches) || (yMatches && zMatches);
    }
    
    protected abstract boolean isValidFrame(final int p0, final int p1, final int p2);
    
    protected abstract MultiblockCache<T> getNewCache();
    
    protected abstract T getNewStructure();
    
    protected abstract MultiblockManager<T> getManager();
    
    protected abstract void mergeCaches(final List<ItemStack> p0, final MultiblockCache<T> p1, final MultiblockCache<T> p2);
    
    protected void onFormed() {
        for (final Coord4D coord : this.structureFound.internalLocations) {
            final TileEntity tile = coord.getTileEntity((IBlockAccess)this.pointer.func_145831_w());
            if (tile instanceof TileEntityInternalMultiblock) {
                ((TileEntityInternalMultiblock)tile).setMultiblock(this.structureFound.inventoryID);
            }
        }
    }
    
    protected void onStructureCreated(final T structure, final int origX, final int origY, final int origZ, final int xmin, final int xmax, final int ymin, final int ymax, final int zmin, final int zmax) {
    }
    
    protected void onStructureDestroyed(final T structure) {
        for (final Coord4D coord : structure.internalLocations) {
            this.killInnerNode(coord);
        }
    }
    
    private void killInnerNode(final Coord4D coord) {
        final TileEntity tile = coord.getTileEntity((IBlockAccess)this.pointer.func_145831_w());
        if (tile instanceof TileEntityInternalMultiblock) {
            ((TileEntityInternalMultiblock)tile).setMultiblock(null);
        }
    }
    
    public void doUpdate() {
        final Deque<Coord4D> pathingQueue = new LinkedList<Coord4D>();
        pathingQueue.add(Coord4D.get(this.pointer));
        while (pathingQueue.peek() != null) {
            final Coord4D next = pathingQueue.removeFirst();
            if (!this.iteratedNodes.contains(next)) {
                this.loopThrough(next, pathingQueue);
            }
        }
        if (this.structureFound != null) {
            for (final Coord4D coord : this.iteratedNodes) {
                if (!this.structureFound.locations.contains(coord)) {
                    for (final Coord4D newCoord : this.iteratedNodes) {
                        final TileEntity tile = newCoord.getTileEntity((IBlockAccess)this.pointer.func_145831_w());
                        if (tile instanceof TileEntityMultiblock) {
                            ((TileEntityMultiblock)tile).structure = null;
                        }
                        else {
                            if (!(tile instanceof IStructuralMultiblock)) {
                                continue;
                            }
                            ((IStructuralMultiblock)tile).setController(null);
                        }
                    }
                    for (final Coord4D newCoord : this.innerNodes) {
                        this.killInnerNode(newCoord);
                    }
                    return;
                }
            }
            final List<String> idsFound = new ArrayList<String>();
            for (final Coord4D obj : this.structureFound.locations) {
                final TileEntity tileEntity = obj.getTileEntity((IBlockAccess)this.pointer.func_145831_w());
                if (tileEntity instanceof TileEntityMultiblock && ((TileEntityMultiblock)tileEntity).cachedID != null) {
                    idsFound.add(((TileEntityMultiblock)tileEntity).cachedID);
                }
            }
            MultiblockCache<T> cache = this.getNewCache();
            String idToUse = null;
            if (idsFound.isEmpty()) {
                idToUse = this.getManager().getUniqueInventoryID();
            }
            else {
                final List<ItemStack> rejectedItems = new ArrayList<ItemStack>();
                for (final String id : idsFound) {
                    if (this.getManager().inventories.get(id) != null) {
                        if (cache == null) {
                            cache = this.getManager().pullInventory(this.pointer.func_145831_w(), id);
                        }
                        else {
                            this.mergeCaches(rejectedItems, cache, this.getManager().pullInventory(this.pointer.func_145831_w(), id));
                        }
                        idToUse = id;
                    }
                }
            }
            cache.apply(this.structureFound);
            this.structureFound.inventoryID = idToUse;
            this.onFormed();
            final List<IStructuralMultiblock> structures = new ArrayList<IStructuralMultiblock>();
            Coord4D toUse = null;
            for (final Coord4D obj2 : this.structureFound.locations) {
                final TileEntity tileEntity2 = obj2.getTileEntity((IBlockAccess)this.pointer.func_145831_w());
                if (tileEntity2 instanceof TileEntityMultiblock) {
                    ((TileEntityMultiblock)tileEntity2).structure = (T)this.structureFound;
                    if (toUse != null) {
                        continue;
                    }
                    toUse = obj2;
                }
                else {
                    if (!(tileEntity2 instanceof IStructuralMultiblock)) {
                        continue;
                    }
                    structures.add((IStructuralMultiblock)tileEntity2);
                }
            }
            for (final IStructuralMultiblock node : structures) {
                node.setController(toUse);
                this.structureFound.locations.remove(Coord4D.get((TileEntity)node));
            }
        }
        else {
            for (final Coord4D coord : this.iteratedNodes) {
                final TileEntity tile2 = coord.getTileEntity((IBlockAccess)this.pointer.func_145831_w());
                if (tile2 instanceof TileEntityMultiblock) {
                    final TileEntityMultiblock<T> tileEntity3 = (TileEntityMultiblock<T>)tile2;
                    if (tileEntity3.structure != null && !tileEntity3.structure.destroyed) {
                        this.onStructureDestroyed(tileEntity3.structure);
                        tileEntity3.structure.destroyed = true;
                    }
                    tileEntity3.structure = null;
                }
                else {
                    if (!(tile2 instanceof IStructuralMultiblock)) {
                        continue;
                    }
                    ((IStructuralMultiblock)tile2).setController(null);
                }
            }
            for (final Coord4D coord : this.innerNodes) {
                this.killInnerNode(coord);
            }
        }
    }
    
    public abstract static class NodeChecker
    {
        public abstract boolean isValid(final Coord4D p0);
        
        public boolean shouldContinue(final int iterated) {
            return true;
        }
    }
    
    public static class NodeCounter
    {
        public Set<Coord4D> iterated;
        public NodeChecker checker;
        
        public NodeCounter(final NodeChecker c) {
            this.iterated = new HashSet<Coord4D>();
            this.checker = c;
        }
        
        public void loop(final Coord4D pos) {
            this.iterated.add(pos);
            if (!this.checker.shouldContinue(this.iterated.size())) {
                return;
            }
            for (final EnumFacing side : EnumFacing.field_82609_l) {
                final Coord4D coord = pos.offset(side);
                if (!this.iterated.contains(coord) && this.checker.isValid(coord)) {
                    this.loop(coord);
                }
            }
        }
        
        public int calculate(final Coord4D coord) {
            if (!this.checker.isValid(coord)) {
                return 0;
            }
            this.loop(coord);
            return this.iterated.size();
        }
    }
}
