// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.util;

import java.util.Iterator;
import cofh.thermaldynamics.multiblock.IGridTile;
import java.util.Collection;
import net.minecraft.world.World;
import cofh.thermaldynamics.multiblock.IOccasionalTick;
import java.util.ArrayList;
import cofh.thermaldynamics.multiblock.ISingleTick;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import java.util.LinkedHashSet;

public class WorldGridList
{
    public LinkedHashSet<MultiBlockGrid> tickingGrids;
    public LinkedHashSet<ISingleTick> tickingBlocks;
    public ArrayList<LinkedHashSet<IOccasionalTick>> occasionalTickingBlocks;
    public LinkedHashSet<MultiBlockGrid> gridsToRecreate;
    public LinkedHashSet<MultiBlockGrid> newGrids;
    public LinkedHashSet<MultiBlockGrid> oldGrids;
    public World worldObj;
    
    public WorldGridList(final World world) {
        this.tickingGrids = new LinkedHashSet<MultiBlockGrid>();
        this.tickingBlocks = new LinkedHashSet<ISingleTick>();
        this.occasionalTickingBlocks = new ArrayList<LinkedHashSet<IOccasionalTick>>();
        this.gridsToRecreate = new LinkedHashSet<MultiBlockGrid>();
        this.newGrids = new LinkedHashSet<MultiBlockGrid>();
        this.oldGrids = new LinkedHashSet<MultiBlockGrid>();
        this.worldObj = world;
    }
    
    public void tickStart() {
        if (!this.newGrids.isEmpty()) {
            this.tickingGrids.addAll((Collection<?>)this.newGrids);
            this.newGrids.clear();
        }
        if (!this.oldGrids.isEmpty()) {
            this.tickingGrids.removeAll(this.oldGrids);
            this.oldGrids.clear();
        }
    }
    
    public void tickEnd() {
        if (!this.gridsToRecreate.isEmpty()) {
            this.tickingGrids.removeAll(this.gridsToRecreate);
            for (final MultiBlockGrid<?> grid : this.gridsToRecreate) {
                for (final IGridTile multiBlock : grid.idleSet) {
                    this.tickingBlocks.add(multiBlock);
                    grid.destroyNode(multiBlock);
                }
                for (final IGridTile multiBlock : grid.nodeSet) {
                    this.tickingBlocks.add(multiBlock);
                    grid.destroyNode(multiBlock);
                }
            }
            this.gridsToRecreate.clear();
        }
        final ArrayList<MultiBlockGrid> mtickinggrids = new ArrayList<MultiBlockGrid>();
        for (final MultiBlockGrid grid2 : this.tickingGrids) {
            grid2.tickGrid();
            if (grid2.isTickProcessing()) {
                mtickinggrids.add(grid2);
            }
        }
        if (!mtickinggrids.isEmpty()) {
            final long deadline = System.nanoTime() + 100000L;
            int i = 0;
            final int e = mtickinggrids.size();
            int c = 0;
            while (i < e) {
                mtickinggrids.get(i).doTickProcessing(deadline);
                if (c++ == 7) {
                    if (System.nanoTime() > deadline) {
                        break;
                    }
                    c = 0;
                }
                ++i;
            }
        }
        if (!this.tickingBlocks.isEmpty()) {
            final Iterator<ISingleTick> iter = this.tickingBlocks.iterator();
            while (iter.hasNext()) {
                final ISingleTick block = iter.next();
                if (block.existsYet()) {
                    block.singleTick();
                    iter.remove();
                }
                else {
                    if (!block.isOutdated()) {
                        continue;
                    }
                    iter.remove();
                }
            }
        }
        int lastNonEmptyList = -1;
        for (int j = 0; j < this.occasionalTickingBlocks.size(); ++j) {
            final LinkedHashSet<IOccasionalTick> list = this.occasionalTickingBlocks.get(j);
            final Iterator<IOccasionalTick> iterator = list.iterator();
            while (iterator.hasNext()) {
                final IOccasionalTick iOccasionalTick = iterator.next();
                if (!iOccasionalTick.occasionalTick(j)) {
                    iterator.remove();
                }
            }
            if (!list.isEmpty()) {
                lastNonEmptyList = j;
            }
        }
        if (lastNonEmptyList == -1) {
            this.occasionalTickingBlocks.clear();
        }
        else if (lastNonEmptyList + 1 < this.occasionalTickingBlocks.size()) {
            for (int j = this.occasionalTickingBlocks.size() - 1; j >= lastNonEmptyList + 1; --j) {
                this.occasionalTickingBlocks.remove(j);
            }
        }
    }
}
