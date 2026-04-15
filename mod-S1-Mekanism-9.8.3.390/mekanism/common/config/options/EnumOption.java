// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config.options;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.config.Configuration;
import java.util.Objects;
import javax.annotation.Nullable;
import mekanism.common.config.BaseConfig;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class EnumOption<T extends Enum<T>> extends Option<EnumOption<T>>
{
    private T value;
    private final T defaultValue;
    private final Class<T> enumClass;
    private final T[] enumValues;
    
    public EnumOption(final BaseConfig owner, final String category, final String key, final T defaultValue, @Nullable final String comment) {
        super(owner, category, key, comment);
        this.defaultValue = Objects.requireNonNull(defaultValue);
        this.value = defaultValue;
        this.enumClass = (Class<T>)defaultValue.getClass();
        this.enumValues = this.enumClass.getEnumConstants();
    }
    
    public EnumOption(final BaseConfig owner, final String category, final String key, final T defaultValue) {
        this(owner, category, key, defaultValue, null);
    }
    
    public T val() {
        return this.value;
    }
    
    public void set(final T value) {
        this.value = Objects.requireNonNull(value);
    }
    
    @Override
    public void load(final Configuration config) {
        final Property prop = config.get(this.category, this.key, this.defaultValue.name(), this.comment);
        prop.setRequiresMcRestart(this.requiresGameRestart);
        prop.setRequiresWorldRestart(this.requiresWorldRestart);
        this.value = Enum.valueOf(this.enumClass, prop.getString());
    }
    
    @Override
    public void write(final ByteBuf buf) {
        buf.writeInt(this.value.ordinal());
    }
    
    @Override
    public void read(final ByteBuf buf) {
        this.value = this.enumValues[buf.readInt()];
    }
}
