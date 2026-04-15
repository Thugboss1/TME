// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.ByteBuf;

public class ConfigOptionIntList extends ConfigOption<int[]>
{
    protected int[] value;
    
    public ConfigOptionIntList(final boolean enforceServer, final int[] defaultValue) {
        super(enforceServer);
        this.value = defaultValue;
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        buf.writeInt(this.value.length);
        for (final int i : this.value) {
            buf.writeInt(i);
        }
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        final int size = buf.readInt();
        this.value = new int[Math.min(size, 256)];
        for (int i = 0; i < this.value.length; ++i) {
            this.value[i] = buf.readInt();
        }
    }
    
    @Override
    public int[] getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final int[] value) {
        this.value = value;
    }
}
