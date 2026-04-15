// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config.options;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.config.Configuration;
import javax.annotation.Nullable;
import mekanism.common.config.BaseConfig;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class DoubleOption extends Option<DoubleOption>
{
    private double value;
    private final double defaultValue;
    private boolean hasRange;
    private double min;
    private double max;
    
    public DoubleOption(final BaseConfig owner, final String category, final String key, final double defaultValue, @Nullable final String comment) {
        super(owner, category, key, comment);
        this.hasRange = false;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }
    
    public DoubleOption(final BaseConfig owner, final String category, final String key, final double defaultValue) {
        this(owner, category, key, defaultValue, null);
    }
    
    public DoubleOption(final BaseConfig owner, final String category, final String key) {
        this(owner, category, key, 0.0, null);
    }
    
    public DoubleOption(final BaseConfig owner, final String category, final String key, final double defaultValue, @Nullable final String comment, final double min, final double max) {
        this(owner, category, key, defaultValue, comment);
        this.hasRange = true;
        this.min = min;
        this.max = max;
    }
    
    public double val() {
        return this.value;
    }
    
    public void set(final double value) {
        this.value = value;
    }
    
    @Override
    public void load(final Configuration config) {
        Property prop;
        if (this.hasRange) {
            prop = config.get(this.category, this.key, this.defaultValue, this.comment, this.min, this.max);
        }
        else {
            prop = config.get(this.category, this.key, this.defaultValue, this.comment);
        }
        prop.setRequiresMcRestart(this.requiresGameRestart);
        prop.setRequiresWorldRestart(this.requiresWorldRestart);
        this.value = prop.getDouble();
    }
    
    @Override
    public void write(final ByteBuf buf) {
        buf.writeDouble(this.value);
    }
    
    @Override
    public void read(final ByteBuf buf) {
        this.value = buf.readDouble();
    }
}
