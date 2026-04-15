// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.ByteBuf;

public class ConfigOptionFloat extends ConfigOption<Float>
{
    protected float value;
    
    public ConfigOptionFloat(final boolean enforceServer, final float defaultValue) {
        super(enforceServer);
        this.value = defaultValue;
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        buf.writeDouble((double)this.value);
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        this.value = buf.readFloat();
    }
    
    @Override
    public Float getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final Float value) {
        this.value = value;
    }
}
