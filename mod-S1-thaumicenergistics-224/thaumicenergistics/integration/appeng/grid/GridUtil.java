// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng.grid;

import appeng.api.util.AEPartLocation;
import appeng.api.networking.storage.IStorageGrid;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.me.GridAccessException;
import appeng.api.networking.IGridCache;
import appeng.api.networking.crafting.ICraftingGrid;
import javax.annotation.Nonnull;
import appeng.api.networking.IGridHost;

public class GridUtil
{
    public static ICraftingGrid getCraftingGrid(@Nonnull final IGridHost host) throws GridAccessException {
        return (ICraftingGrid)getCache(host, (Class<? extends IGridCache>)ICraftingGrid.class);
    }
    
    public static ICraftingGrid getCraftingGrid(@Nonnull final IGridNode node) throws GridAccessException {
        return (ICraftingGrid)getCache(node, (Class<? extends IGridCache>)ICraftingGrid.class);
    }
    
    public static ICraftingGrid getCraftingGrid(@Nonnull final IGrid grid) throws GridAccessException {
        return (ICraftingGrid)getCache(grid, (Class<? extends IGridCache>)ICraftingGrid.class);
    }
    
    public static IEnergyGrid getEnergyGrid(@Nonnull final IGridHost host) throws GridAccessException {
        return (IEnergyGrid)getCache(host, (Class<? extends IGridCache>)IEnergyGrid.class);
    }
    
    public static IEnergyGrid getEnergyGrid(@Nonnull final IGridNode node) throws GridAccessException {
        return (IEnergyGrid)getCache(node, (Class<? extends IGridCache>)IEnergyGrid.class);
    }
    
    public static IEnergyGrid getEnergyGrid(@Nonnull final IGrid grid) throws GridAccessException {
        return (IEnergyGrid)getCache(grid, (Class<? extends IGridCache>)IEnergyGrid.class);
    }
    
    public static IStorageGrid getStorageGrid(@Nonnull final IGridHost host) throws GridAccessException {
        return (IStorageGrid)getCache(host, (Class<? extends IGridCache>)IStorageGrid.class);
    }
    
    public static IStorageGrid getStorageGrid(@Nonnull final IGridNode node) throws GridAccessException {
        return (IStorageGrid)getCache(node, (Class<? extends IGridCache>)IStorageGrid.class);
    }
    
    public static IGridCache getCache(@Nonnull final IGridHost host, @Nonnull final Class<? extends IGridCache> clazz) throws GridAccessException {
        return getCache(getGrid(host), clazz);
    }
    
    public static IGridCache getCache(@Nonnull final IGridNode node, @Nonnull final Class<? extends IGridCache> clazz) throws GridAccessException {
        return getCache(getGrid(node), clazz);
    }
    
    public static IGridCache getCache(@Nonnull final IGrid grid, @Nonnull final Class<? extends IGridCache> clazz) throws GridAccessException {
        final IGridCache cache = grid.getCache((Class)clazz);
        if (cache == null) {
            throw new GridAccessException();
        }
        return cache;
    }
    
    public static IGrid getGrid(@Nonnull final IGridHost host) throws GridAccessException {
        final IGridNode node = host.getGridNode(AEPartLocation.UP);
        if (node == null) {
            throw new GridAccessException();
        }
        return getGrid(node);
    }
    
    public static IGrid getGrid(@Nonnull final IGridNode node) throws GridAccessException {
        final IGrid grid = node.getGrid();
        if (grid == null) {
            throw new GridAccessException();
        }
        return grid;
    }
}
