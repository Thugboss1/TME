// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me;

import java.lang.ref.WeakReference;

public class GridStorageSearch
{
    private final long id;
    private WeakReference<GridStorage> gridStorage;
    
    public GridStorageSearch(final long id) {
        this.id = id;
    }
    
    @Override
    public int hashCode() {
        return Long.valueOf(this.id).hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        final GridStorageSearch other = (GridStorageSearch)obj;
        return this.id == other.id;
    }
    
    public WeakReference<GridStorage> getGridStorage() {
        return this.gridStorage;
    }
    
    public void setGridStorage(final WeakReference<GridStorage> gridStorage) {
        this.gridStorage = gridStorage;
    }
}
