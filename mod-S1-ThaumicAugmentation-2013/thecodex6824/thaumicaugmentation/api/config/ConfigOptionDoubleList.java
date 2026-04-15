// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.ByteBuf;

public class ConfigOptionDoubleList extends ConfigOption<double[]>
{
    protected double[] value;
    
    public ConfigOptionDoubleList(final boolean enforceServer, final double[] defaultValue) {
        super(enforceServer);
        this.value = defaultValue;
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        buf.writeInt(this.value.length);
        for (final double d : this.value) {
            buf.writeDouble(d);
        }
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        final int size = buf.readInt();
        this.value = new double[(size <= 256) ? size : 256];
        for (int i = 0; i < this.value.length; ++i) {
            this.value[i] = buf.readDouble();
        }
    }
    
    @Override
    public double[] getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final double[] value) {
        this.value = value;
    }
}
