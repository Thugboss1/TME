// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.ByteBuf;

public class ConfigOptionInt extends ConfigOption<Integer>
{
    protected int value;
    
    public ConfigOptionInt(final boolean enforceServer, final Integer defaultValue) {
        super(enforceServer);
        this.value = defaultValue;
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        buf.writeInt(this.value);
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        this.value = buf.readInt();
    }
    
    @Override
    public Integer getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final Integer value) {
        this.value = value;
    }
}
