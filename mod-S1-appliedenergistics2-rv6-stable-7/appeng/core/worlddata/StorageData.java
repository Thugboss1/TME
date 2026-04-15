// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import java.util.Iterator;
import appeng.core.AELog;
import net.minecraftforge.common.config.Property;
import javax.annotation.Nullable;
import appeng.me.GridStorage;
import com.google.common.base.Preconditions;
import java.util.WeakHashMap;
import javax.annotation.Nonnull;
import net.minecraftforge.common.config.Configuration;
import java.lang.ref.WeakReference;
import appeng.me.GridStorageSearch;
import java.util.Map;

final class StorageData implements IWorldGridStorageData, IOnWorldStartable, IOnWorldStoppable
{
    private static final String LAST_GRID_STORAGE_CATEGORY = "Counters";
    private static final String LAST_GRID_STORAGE_KEY = "lastGridStorage";
    private static final int LAST_GRID_STORAGE_DEFAULT = 0;
    private static final String GRID_STORAGE_CATEGORY = "gridstorage";
    private final Map<GridStorageSearch, WeakReference<GridStorageSearch>> loadedStorage;
    private final Configuration config;
    private long lastGridStorage;
    
    public StorageData(@Nonnull final Configuration settingsFile) {
        this.loadedStorage = new WeakHashMap<GridStorageSearch, WeakReference<GridStorageSearch>>(10);
        Preconditions.checkNotNull((Object)settingsFile);
        this.config = settingsFile;
    }
    
    @Nullable
    @Override
    public GridStorage getGridStorage(final long storageID) {
        final GridStorageSearch gss = new GridStorageSearch(storageID);
        final WeakReference<GridStorageSearch> result = this.loadedStorage.get(gss);
        if (result == null || result.get() == null) {
            final String id = String.valueOf(storageID);
            final String data = this.config.get("gridstorage", id, "").getString();
            final GridStorage thisStorage = new GridStorage(data, storageID, gss);
            gss.setGridStorage(new WeakReference<GridStorage>(thisStorage));
            this.loadedStorage.put(gss, new WeakReference<GridStorageSearch>(gss));
            return thisStorage;
        }
        return result.get().getGridStorage().get();
    }
    
    @Nonnull
    @Override
    public GridStorage getNewGridStorage() {
        final long storageID = this.nextGridStorage();
        final GridStorageSearch gss = new GridStorageSearch(storageID);
        final GridStorage newStorage = new GridStorage(storageID, gss);
        gss.setGridStorage(new WeakReference<GridStorage>(newStorage));
        this.loadedStorage.put(gss, new WeakReference<GridStorageSearch>(gss));
        return newStorage;
    }
    
    @Override
    public long nextGridStorage() {
        final long r = this.lastGridStorage;
        ++this.lastGridStorage;
        this.config.get("Counters", "lastGridStorage", (double)this.lastGridStorage).set(Long.toString(this.lastGridStorage));
        return r;
    }
    
    @Override
    public void destroyGridStorage(final long id) {
        final String stringID = String.valueOf(id);
        this.config.getCategory("gridstorage").remove((Object)stringID);
    }
    
    @Override
    public int getNextOrderedValue(final String name) {
        final Property p = this.config.get("orderedValues", name, 0);
        final int myValue = p.getInt();
        p.set(myValue + 1);
        return myValue;
    }
    
    @Override
    public void onWorldStart() {
        final String lastString = this.config.get("Counters", "lastGridStorage", 0).getString();
        try {
            this.lastGridStorage = Long.parseLong(lastString);
        }
        catch (final NumberFormatException err) {
            AELog.warn("The config contained a value which was not represented as a Long: %s", lastString);
            this.lastGridStorage = 0L;
        }
    }
    
    @Override
    public void onWorldStop() {
        for (final GridStorageSearch gs : this.loadedStorage.keySet()) {
            final GridStorage thisStorage = gs.getGridStorage().get();
            if (thisStorage != null && thisStorage.getGrid() != null && !thisStorage.getGrid().isEmpty()) {
                final String value = thisStorage.getValue();
                this.config.get("gridstorage", String.valueOf(thisStorage.getID()), value).set(value);
            }
        }
        this.config.save();
    }
}
