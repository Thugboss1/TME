// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.ByteBuf;

public class ConfigOptionDouble extends ConfigOption<Double>
{
    protected double value;
    
    public ConfigOptionDouble(final boolean enforceServer, final double defaultValue) {
        super(enforceServer);
        this.value = defaultValue;
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        buf.writeDouble(this.value);
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        this.value = buf.readDouble();
    }
    
    @Override
    public Double getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final Double value) {
        this.value = value;
    }
}
