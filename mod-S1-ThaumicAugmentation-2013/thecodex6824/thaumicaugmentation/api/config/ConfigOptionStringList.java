// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import java.nio.charset.StandardCharsets;
import io.netty.buffer.ByteBuf;

public class ConfigOptionStringList extends ConfigOption<String[]>
{
    protected String[] value;
    
    public ConfigOptionStringList(final boolean enforceServer, final String[] defaultValue) {
        super(enforceServer);
        System.arraycopy(defaultValue, 0, this.value = new String[defaultValue.length], 0, this.value.length);
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        buf.writeInt(this.value.length);
        for (final String i : this.value) {
            final byte[] encoded = i.getBytes(StandardCharsets.UTF_8);
            buf.writeInt(encoded.length);
            buf.writeBytes(encoded);
        }
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        final int size = buf.readInt();
        this.value = new String[Math.min(size, 256)];
        for (int i = 0; i < this.value.length; ++i) {
            final byte[] data = new byte[Math.min(buf.readInt(), 32767)];
            buf.readBytes(data);
            this.value[i] = new String(data, StandardCharsets.UTF_8);
        }
    }
    
    @Override
    public String[] getValue() {
        return this.value;
    }
    
    @Override
    public void setValue(final String[] value) {
        System.arraycopy(value, 0, this.value = new String[value.length], 0, this.value.length);
    }
}
