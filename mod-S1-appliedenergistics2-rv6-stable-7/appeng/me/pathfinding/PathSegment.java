// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.pathfinding;

import java.util.EnumSet;
import java.util.Iterator;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridMultiblock;
import appeng.api.networking.GridFlags;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import appeng.me.cache.PathGridCache;

public class PathSegment
{
    private final PathGridCache pgc;
    private final Set<IPathItem> semiOpen;
    private final Set<IPathItem> closed;
    private boolean isDead;
    private List<IPathItem> open;
    
    public PathSegment(final PathGridCache myPGC, final List<IPathItem> open, final Set<IPathItem> semiOpen, final Set<IPathItem> closed) {
        this.open = open;
        this.semiOpen = semiOpen;
        this.closed = closed;
        this.pgc = myPGC;
        this.setDead(false);
    }
    
    public boolean step() {
        final List<IPathItem> oldOpen = this.open;
        this.open = new ArrayList<IPathItem>();
        for (final IPathItem i : oldOpen) {
            for (final IPathItem pi : i.getPossibleOptions()) {
                final EnumSet<GridFlags> flags = pi.getFlags();
                if (!this.closed.contains(pi)) {
                    pi.setControllerRoute(i, true);
                    if (flags.contains(GridFlags.REQUIRE_CHANNEL)) {
                        if (!this.semiOpen.contains(pi)) {
                            boolean worked;
                            if (flags.contains(GridFlags.COMPRESSED_CHANNEL)) {
                                worked = this.useDenseChannel(pi);
                            }
                            else {
                                worked = this.useChannel(pi);
                            }
                            if (worked && flags.contains(GridFlags.MULTIBLOCK)) {
                                final Iterator<IGridNode> oni = ((IGridMultiblock)((IGridNode)pi).getGridBlock()).getMultiblockNodes();
                                while (oni.hasNext()) {
                                    final IGridNode otherNodes = oni.next();
                                    if (otherNodes != pi) {
                                        this.semiOpen.add((IPathItem)otherNodes);
                                    }
                                }
                            }
                        }
                        else {
                            pi.incrementChannelCount(1);
                            this.semiOpen.remove(pi);
                        }
                    }
                    this.closed.add(pi);
                    this.open.add(pi);
                }
            }
        }
        return this.open.isEmpty();
    }
    
    private boolean useDenseChannel(final IPathItem start) {
        for (IPathItem pi = start; pi != null; pi = pi.getControllerRoute()) {
            if (!pi.canSupportMoreChannels() || pi.getFlags().contains(GridFlags.CANNOT_CARRY_COMPRESSED)) {
                return false;
            }
        }
        for (IPathItem pi = start; pi != null; pi = pi.getControllerRoute()) {
            this.pgc.setChannelsByBlocks(this.pgc.getChannelsByBlocks() + 1);
            pi.incrementChannelCount(1);
        }
        this.pgc.setChannelsInUse(this.pgc.getChannelsInUse() + 1);
        return true;
    }
    
    private boolean useChannel(final IPathItem start) {
        for (IPathItem pi = start; pi != null; pi = pi.getControllerRoute()) {
            if (!pi.canSupportMoreChannels()) {
                return false;
            }
        }
        for (IPathItem pi = start; pi != null; pi = pi.getControllerRoute()) {
            this.pgc.setChannelsByBlocks(this.pgc.getChannelsByBlocks() + 1);
            pi.incrementChannelCount(1);
        }
        this.pgc.setChannelsInUse(this.pgc.getChannelsInUse() + 1);
        return true;
    }
    
    public boolean isDead() {
        return this.isDead;
    }
    
    public void setDead(final boolean isDead) {
        this.isDead = isDead;
    }
}
