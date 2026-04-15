// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import java.nio.charset.StandardCharsets;
import io.netty.buffer.ByteBuf;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class ConfigOptionStringToIntMap extends ConfigOption<Map<String, Integer>>
{
    protected ImmutableMap<String, Integer> value;
    
    public ConfigOptionStringToIntMap(final boolean enforceServer, final Map<String, Integer> map) {
        super(enforceServer);
        this.value = (ImmutableMap<String, Integer>)ImmutableMap.copyOf((Map)map);
    }
    
    @Override
    public void serialize(final ByteBuf buf) {
        buf.writeInt(this.value.size());
        this.value.forEach((k, v) -> {
            final byte[] data = k.getBytes(StandardCharsets.UTF_8);
            buf.writeInt(data.length);
            buf.writeBytes(data);
            buf.writeInt((int)v);
        });
    }
    
    @Override
    public void deserialize(final ByteBuf buf) {
        final ImmutableMap.Builder<String, Integer> builder = (ImmutableMap.Builder<String, Integer>)ImmutableMap.builder();
        for (int entries = buf.readInt(), i = 0; i < entries; ++i) {
            final byte[] name = new byte[Math.min(buf.readInt(), 2097152)];
            buf.readBytes(name);
            builder.put((Object)new String(name, StandardCharsets.UTF_8), (Object)buf.readInt());
        }
        this.value = (ImmutableMap<String, Integer>)builder.build();
    }
    
    @Override
    public Map<String, Integer> getValue() {
        return (Map<String, Integer>)this.value;
    }
    
    @Override
    public void setValue(final Map<String, Integer> value) {
        this.value = (ImmutableMap<String, Integer>)ImmutableMap.copyOf((Map)value);
    }
}
