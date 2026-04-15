// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.multiblock;

import java.util.HashSet;
import java.util.Objects;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.tile.TileEntityMultiblock;
import java.util.Iterator;
import net.minecraft.world.World;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MultiblockManager<T extends SynchronizedData<T>>
{
    private static Set<MultiblockManager<?>> managers;
    public String name;
    public Map<String, MultiblockCache<T>> inventories;
    
    public MultiblockManager(final String s) {
        this.inventories = new HashMap<String, MultiblockCache<T>>();
        this.name = s;
        MultiblockManager.managers.add(this);
    }
    
    public static void tick(final World world) {
        for (final MultiblockManager<?> manager : MultiblockManager.managers) {
            manager.tickSelf(world);
        }
    }
    
    public static String getStructureId(final TileEntityMultiblock<?> tile) {
        return (tile.structure != null) ? ((SynchronizedData)tile.getSynchronizedData()).inventoryID : null;
    }
    
    public static boolean areEqual(final TileEntity tile1, final TileEntity tile2) {
        return tile1 instanceof TileEntityMultiblock && tile2 instanceof TileEntityMultiblock && ((TileEntityMultiblock)tile1).getManager() == ((TileEntityMultiblock)tile2).getManager();
    }
    
    public static void reset() {
        for (final MultiblockManager<?> manager : MultiblockManager.managers) {
            manager.inventories.clear();
        }
    }
    
    public MultiblockCache<T> pullInventory(final World world, final String id) {
        final MultiblockCache<T> toReturn = this.inventories.get(id);
        for (final Coord4D obj : this.inventories.get(id).locations) {
            final TileEntityMultiblock<T> tileEntity = (TileEntityMultiblock<T>)obj.getTileEntity((IBlockAccess)world);
            if (tileEntity != null) {
                tileEntity.cachedData = tileEntity.getNewCache();
                tileEntity.cachedID = null;
            }
        }
        this.inventories.remove(id);
        return toReturn;
    }
    
    public String getUniqueInventoryID() {
        return UUID.randomUUID().toString();
    }
    
    public void tickSelf(final World world) {
        final ArrayList<String> idsToKill = new ArrayList<String>();
        final Map<String, Set<Coord4D>> tilesToKill = new HashMap<String, Set<Coord4D>>();
        for (final Map.Entry<String, MultiblockCache<T>> entry : this.inventories.entrySet()) {
            final String inventoryID = entry.getKey();
            for (final Coord4D obj : entry.getValue().locations) {
                if (obj.dimensionId == world.field_73011_w.getDimension() && obj.exists(world)) {
                    final TileEntity tileEntity = obj.getTileEntity((IBlockAccess)world);
                    if (tileEntity instanceof TileEntityMultiblock && ((TileEntityMultiblock)tileEntity).getManager() == this && (getStructureId((TileEntityMultiblock<?>)tileEntity) == null || Objects.equals(getStructureId((TileEntityMultiblock<?>)tileEntity), inventoryID))) {
                        continue;
                    }
                    if (!tilesToKill.containsKey(inventoryID)) {
                        tilesToKill.put(inventoryID, new HashSet<Coord4D>());
                    }
                    tilesToKill.get(inventoryID).add(obj);
                }
            }
            if (entry.getValue().locations.isEmpty()) {
                idsToKill.add(inventoryID);
            }
        }
        for (final Map.Entry<String, Set<Coord4D>> entry2 : tilesToKill.entrySet()) {
            for (final Coord4D obj2 : entry2.getValue()) {
                this.inventories.get(entry2.getKey()).locations.remove(obj2);
            }
        }
        for (final String inventoryID2 : idsToKill) {
            this.inventories.remove(inventoryID2);
        }
    }
    
    public void updateCache(final TileEntityMultiblock<T> tile) {
        if (!this.inventories.containsKey(tile.cachedID)) {
            tile.cachedData.locations.add(Coord4D.get(tile));
            this.inventories.put(tile.cachedID, tile.cachedData);
        }
        else {
            this.inventories.get(tile.cachedID).locations.add(Coord4D.get(tile));
        }
    }
    
    static {
        MultiblockManager.managers = new HashSet<MultiblockManager<?>>();
    }
}
