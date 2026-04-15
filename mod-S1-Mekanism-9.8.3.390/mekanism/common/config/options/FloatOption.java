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
public class FloatOption extends Option<FloatOption>
{
    private float value;
    private final float defaultValue;
    private boolean hasRange;
    private float min;
    private float max;
    
    public FloatOption(final BaseConfig owner, final String category, final String key, final float defaultValue, @Nullable final String comment) {
        super(owner, category, key, comment);
        this.hasRange = false;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }
    
    public FloatOption(final BaseConfig owner, final String category, final String key, final float defaultValue) {
        this(owner, category, key, defaultValue, null);
    }
    
    public FloatOption(final BaseConfig owner, final String category, final String key) {
        this(owner, category, key, 0.0f, null);
    }
    
    public FloatOption(final BaseConfig owner, final String category, final String key, final float defaultValue, @Nullable final String comment, final float min, final float max) {
        this(owner, category, key, defaultValue, comment);
        this.hasRange = true;
        this.min = min;
        this.max = max;
    }
    
    public float val() {
        return this.value;
    }
    
    public void set(final float value) {
        this.value = value;
    }
    
    @Override
    public void load(final Configuration config) {
        Property prop;
        if (this.hasRange) {
            prop = config.get(this.category, this.key, (double)this.defaultValue, this.comment, (double)this.min, (double)this.max);
        }
        else {
            prop = config.get(this.category, this.key, (double)this.defaultValue, this.comment);
        }
        prop.setRequiresMcRestart(this.requiresGameRestart);
        prop.setRequiresWorldRestart(this.requiresWorldRestart);
        this.value = (float)prop.getDouble();
    }
    
    @Override
    public void write(final ByteBuf buf) {
        buf.writeFloat(this.value);
    }
    
    @Override
    public void read(final ByteBuf buf) {
        this.value = buf.readFloat();
    }
}
