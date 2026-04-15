// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import forestry.core.tiles.TileUtil;
import java.util.Arrays;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import java.util.LinkedList;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import java.util.Comparator;
import net.minecraftforge.items.IItemHandler;
import java.util.List;
import forestry.core.tiles.AdjacentTileCache;

public final class AdjacentInventoryCache implements AdjacentTileCache.ICacheListener
{
    private final AdjacentTileCache cache;
    private boolean changed;
    private final List<IItemHandler> invs;
    private final IItemHandler[] sides;
    @Nullable
    private final Comparator<IItemHandler> sorter;
    @Nullable
    private final ITileFilter filter;
    
    public AdjacentInventoryCache(final TileEntity tile, final AdjacentTileCache cache) {
        this(tile, cache, null, null);
    }
    
    public AdjacentInventoryCache(final TileEntity tile, final AdjacentTileCache cache, @Nullable final ITileFilter filter) {
        this(tile, cache, filter, null);
    }
    
    public AdjacentInventoryCache(final TileEntity tile, final AdjacentTileCache cache, @Nullable final ITileFilter filter, @Nullable final Comparator<IItemHandler> sorter) {
        this.changed = true;
        this.invs = new LinkedList<IItemHandler>();
        this.sides = new IItemHandler[6];
        this.cache = cache;
        this.filter = filter;
        this.sorter = sorter;
        cache.addListener(this);
    }
    
    @Nullable
    public IItemHandler getAdjacentInventory(final EnumFacing side) {
        this.checkChanged();
        return this.sides[side.ordinal()];
    }
    
    public Collection<IItemHandler> getAdjacentInventories() {
        this.checkChanged();
        return this.invs;
    }
    
    public Collection<IItemHandler> getAdjacentInventoriesOtherThan(final EnumFacing side) {
        this.checkChanged();
        final Collection<IItemHandler> ret = this.getAdjacentInventories();
        ret.remove(this.getAdjacentInventory(side));
        return ret;
    }
    
    @Override
    public void changed() {
        this.changed = true;
    }
    
    @Override
    public void purge() {
        this.invs.clear();
        Arrays.fill(this.sides, null);
    }
    
    private void checkChanged() {
        this.cache.refresh();
        if (this.changed) {
            this.changed = false;
            this.purge();
            for (final EnumFacing side : EnumFacing.values()) {
                final TileEntity tile = this.cache.getTileOnSide(side);
                if (tile != null && (this.filter == null || this.filter.matches(tile))) {
                    final IItemHandler inv = TileUtil.getInventoryFromTile(tile, side.func_176734_d());
                    if (inv != null) {
                        this.sides[side.ordinal()] = inv;
                        this.invs.add(inv);
                    }
                }
            }
            if (this.sorter != null) {
                this.invs.sort(this.sorter);
            }
        }
    }
    
    public interface ITileFilter
    {
        boolean matches(final TileEntity p0);
    }
}
