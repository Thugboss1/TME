// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.ByteBuf;

public class ConfigOptionEnum<T extends Enum<T>> extends ConfigOption<T>
{
    protected T value;
    protected IEnumSerializer<T> save;
    
    public ConfigOptionEnum(final boolean enforceServer, final T defaultValue, final IEnumSerializer<T> serializer) {
        super(enforceServer);
        this.value = defaultValue;
        this.save = serializer;
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        this.save.serialize(this.value, buf);
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        this.value = this.save.deserialize(buf);
    }
    
    @Override
    public T getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final T value) {
        this.value = value;
    }
}
