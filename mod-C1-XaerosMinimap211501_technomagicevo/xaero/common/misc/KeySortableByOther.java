// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.misc;

public class KeySortableByOther<T> implements Comparable<KeySortableByOther>
{
    private T key;
    private Comparable[] dataToSortBy;
    
    public KeySortableByOther(final T key, final Comparable... dataToSortBy) {
        this.key = key;
        this.dataToSortBy = dataToSortBy;
    }
    
    public T getKey() {
        return this.key;
    }
    
    public Comparable[] getDataToSortBy() {
        return this.dataToSortBy;
    }
    
    @Override
    public int compareTo(final KeySortableByOther arg0) {
        final Comparable[] otherData = arg0.getDataToSortBy();
        for (int i = 0; i < this.dataToSortBy.length; ++i) {
            final int comparison = this.dataToSortBy[i].compareTo(otherData[i]);
            if (comparison != 0) {
                return comparison;
            }
        }
        return 0;
    }
}
