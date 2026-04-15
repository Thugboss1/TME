// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.collect;

import java.util.Iterator;
import com.google.common.collect.ImmutableTable;
import javax.annotation.Nullable;
import java.util.function.Supplier;
import java.util.HashMap;
import java.util.function.Function;
import java.util.Map;

public class Table<R, C, V>
{
    private final Map<R, Map<C, V>> table;
    private final Function<R, Map<C, V>> rowMappingFunction;
    
    public static <R, C, V> Table<R, C, V> hashBasedTable() {
        return new Table<R, C, V>(new HashMap<R, Map<C, V>>(), (Supplier<Map<C, V>>)HashMap::new);
    }
    
    public Table(final Map<R, Map<C, V>> table, final Supplier<Map<C, V>> rowSupplier) {
        this.table = table;
        this.rowMappingFunction = (Function<R, Map<C, V>>)(k -> rowSupplier.get());
    }
    
    @Nullable
    public V get(final R row, final C col) {
        final Map<C, V> rowMap = this.getRow(row);
        return rowMap.get(col);
    }
    
    public V computeIfAbsent(final R row, final C col, final Supplier<V> valueSupplier) {
        final Map<C, V> rowMap = this.getRow(row);
        return rowMap.computeIfAbsent(col, k -> valueSupplier.get());
    }
    
    @Nullable
    public V put(final R row, final C col, final V val) {
        final Map<C, V> rowMap = this.getRow(row);
        return rowMap.put(col, val);
    }
    
    public Map<C, V> getRow(final R row) {
        return this.table.computeIfAbsent(row, this.rowMappingFunction);
    }
    
    public void clear() {
        this.table.clear();
    }
    
    public ImmutableTable<R, C, V> toImmutable() {
        final ImmutableTable.Builder<R, C, V> builder = (ImmutableTable.Builder<R, C, V>)ImmutableTable.builder();
        for (final Map.Entry<R, Map<C, V>> entry : this.table.entrySet()) {
            final R row = entry.getKey();
            for (final Map.Entry<C, V> rowEntry : entry.getValue().entrySet()) {
                final C col = rowEntry.getKey();
                final V val = rowEntry.getValue();
                builder.put((Object)row, (Object)col, (Object)val);
            }
        }
        return (ImmutableTable<R, C, V>)builder.build();
    }
}
