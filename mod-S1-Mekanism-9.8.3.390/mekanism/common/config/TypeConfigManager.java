// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.config.Configuration;
import java.util.Iterator;
import javax.annotation.Nullable;
import java.util.function.Function;
import java.util.List;
import java.util.function.Supplier;
import java.util.EnumSet;
import javax.annotation.ParametersAreNonnullByDefault;
import mekanism.common.config.options.Option;

@ParametersAreNonnullByDefault
public class TypeConfigManager<T extends Enum<T>> extends Option<TypeConfigManager<T>>
{
    private EnumSet<T> config;
    private Supplier<List<T>> validValuesSupplier;
    private Function<T, String> nameSupplier;
    
    TypeConfigManager(final BaseConfig owner, final String category, final Class<T> enumClazz, final Supplier<List<T>> validValuesSupplier, final Function<T, String> nameSupplier) {
        super(owner, category, "", null);
        this.validValuesSupplier = validValuesSupplier;
        this.nameSupplier = nameSupplier;
        this.config = EnumSet.noneOf(enumClazz);
    }
    
    public boolean isEnabled(@Nullable final T type) {
        return this.config.contains(type);
    }
    
    public void setEntry(final T type, final boolean enabled) {
        if (enabled) {
            this.config.add(type);
        }
        else {
            this.config.remove(type);
        }
    }
    
    @Nullable
    public T typeFromName(final String name) {
        for (final T type : this.validValuesSupplier.get()) {
            if (this.nameSupplier.apply(type).equals(name)) {
                return type;
            }
        }
        return null;
    }
    
    @Override
    public void load(final Configuration config) {
        for (final T type : this.validValuesSupplier.get()) {
            final String typeName = this.nameSupplier.apply(type);
            final Property property = config.get(this.category, typeName + "Enabled", true, "Allow " + typeName + " to be used/crafted. Requires game restart to fully take effect.");
            property.setRequiresWorldRestart(true);
            this.setEntry(type, property.getBoolean());
        }
    }
    
    @Override
    public void write(final ByteBuf buf) {
        for (final T type : this.validValuesSupplier.get()) {
            buf.writeBoolean(this.config.contains(type));
        }
    }
    
    @Override
    public void read(final ByteBuf buf) {
        this.config.clear();
        for (final T type : this.validValuesSupplier.get()) {
            if (buf.readBoolean()) {
                this.config.add(type);
            }
        }
    }
}
