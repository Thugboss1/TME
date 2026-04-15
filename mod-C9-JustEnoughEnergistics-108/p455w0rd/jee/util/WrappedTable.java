// 
// Decompiled by Procyon v0.6.0
// 

package p455w0rd.jee.util;

import com.google.common.collect.ImmutableTable;
import p455w0rd.jee.init.ModLogger;
import p455w0rd.jee.integration.JEI;
import appeng.container.implementations.ContainerPatternTerm;
import java.util.function.Supplier;
import java.util.Map;
import java.util.HashMap;
import java.lang.reflect.Field;
import mezz.jei.collect.Table;

public class WrappedTable<R, C, V> extends Table<R, C, V>
{
    private static final Field f_modifiers;
    private static final Field f_table;
    private static final Field f_rowMappingFunction;
    private final Table<R, C, V> wrapped;
    
    public WrappedTable(final Table<R, C, V> other) {
        super((Map)new HashMap(), (Supplier)HashMap::new);
        this.wrapped = other;
        try {
            WrappedTable.f_table.set(this, WrappedTable.f_table.get(other));
            WrappedTable.f_rowMappingFunction.set(this, WrappedTable.f_rowMappingFunction.get(other));
        }
        catch (final IllegalAccessException e) {
            throw new RuntimeException("Unable to do reflection things.", e);
        }
    }
    
    public V onValueSet(final R row, V value) {
        if (row == ContainerPatternTerm.class && value.getClass().getCanonicalName().equals("appeng.integration.modules.jei.RecipeTransferHandler")) {
            value = (V)new JEI.RecipeTransferHandler();
            ModLogger.info("AE2 RecipeTransfeHandler Replaced Successfully (Overwrite Denied)");
        }
        return value;
    }
    
    public V computeIfAbsent(final R row, final C col, final Supplier<V> valueSupplier) {
        final Map<C, V> rowMap = this.getRow(row);
        return rowMap.computeIfAbsent(col, k -> this.onValueSet(row, valueSupplier.get()));
    }
    
    public V put(final R row, final C col, final V val) {
        final Map<C, V> rowMap = this.getRow(row);
        return rowMap.put(col, this.onValueSet(row, val));
    }
    
    public V get(final R row, final C col) {
        return (V)this.wrapped.get((Object)row, (Object)col);
    }
    
    public Map<C, V> getRow(final R row) {
        return this.wrapped.getRow((Object)row);
    }
    
    public ImmutableTable<R, C, V> toImmutable() {
        return (ImmutableTable<R, C, V>)this.wrapped.toImmutable();
    }
    
    private static void makeWriteable(final Field field) throws IllegalAccessException {
        if ((field.getModifiers() & 0x10) != 0x0) {
            WrappedTable.f_modifiers.set(field, field.getModifiers() & 0xFFFFFFEF);
        }
    }
    
    static {
        try {
            (f_modifiers = Field.class.getDeclaredField("modifiers")).setAccessible(true);
            (f_table = Table.class.getDeclaredField("table")).setAccessible(true);
            makeWriteable(WrappedTable.f_table);
            (f_rowMappingFunction = Table.class.getDeclaredField("rowMappingFunction")).setAccessible(true);
            makeWriteable(WrappedTable.f_rowMappingFunction);
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Unable to do reflection things.", e);
        }
    }
}
