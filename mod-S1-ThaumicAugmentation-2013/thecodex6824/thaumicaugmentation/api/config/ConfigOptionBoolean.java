// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.ByteBuf;

public class ConfigOptionBoolean extends ConfigOption<Boolean>
{
    protected boolean value;
    
    public ConfigOptionBoolean(final boolean enforceServer, final boolean defaultValue) {
        super(enforceServer);
        this.value = defaultValue;
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        buf.writeBoolean(this.value);
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        this.value = buf.readBoolean();
    }
    
    @Override
    public Boolean getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final Boolean value) {
        this.value = value;
    }
}
