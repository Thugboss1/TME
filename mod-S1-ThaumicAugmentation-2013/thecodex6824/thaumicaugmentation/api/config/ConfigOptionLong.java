// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.ByteBuf;

public class ConfigOptionLong extends ConfigOption<Long>
{
    protected long value;
    
    public ConfigOptionLong(final boolean enforceServer, final Long defaultValue) {
        super(enforceServer);
        this.value = defaultValue;
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        buf.writeLong(this.value);
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        this.value = buf.readLong();
    }
    
    @Override
    public Long getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final Long value) {
        this.value = value;
    }
}
