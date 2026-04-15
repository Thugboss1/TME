// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.common.config.Configuration;
import java.util.ArrayList;
import mekanism.common.config.options.Option;
import java.util.List;

public abstract class BaseConfig
{
    protected static BaseConfig NULL_OWNER;
    private List<Option> options;
    
    public BaseConfig() {
        this.options = new ArrayList<Option>();
    }
    
    public void registerOption(final Option option) {
        this.options.add(option);
    }
    
    public void load(final Configuration config) {
        this.options.forEach(o -> o.load(config));
    }
    
    public void write(final ByteBuf config) {
        this.options.forEach(o -> o.write(config));
    }
    
    public void read(final ByteBuf config) {
        this.options.forEach(o -> o.read(config));
    }
    
    static {
        BaseConfig.NULL_OWNER = new BaseConfig() {
            @Override
            public void registerOption(final Option option) {
            }
        };
    }
}
