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
public class IntListOption extends Option<IntListOption>
{
    private int[] value;
    private final int[] defaultValue;
    private boolean hasRange;
    private int min;
    private int max;
    
    public IntListOption(final BaseConfig owner, final String category, final String key, final int[] defaultValue, @Nullable final String comment) {
        super(owner, category, key, comment);
        this.hasRange = false;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }
    
    public IntListOption(final BaseConfig owner, final String category, final String key, final int[] defaultValue) {
        this(owner, category, key, defaultValue, null);
    }
    
    public IntListOption(final BaseConfig owner, final String category, final String key) {
        this(owner, category, key, new int[0], null);
    }
    
    public IntListOption(final BaseConfig owner, final String category, final String key, final int[] defaultValue, @Nullable final String comment, final int min, final int max) {
        this(owner, category, key, defaultValue, comment);
        this.hasRange = true;
        this.min = min;
        this.max = max;
    }
    
    public int[] val() {
        return this.value;
    }
    
    public void set(final int[] value) {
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
        this.value = prop.getIntList();
    }
    
    @Override
    public void write(final ByteBuf buf) {
        buf.writeInt(this.value.length);
        for (final int i : this.value) {
            buf.writeInt(i);
        }
    }
    
    @Override
    public void read(final ByteBuf buf) {
        final int size = buf.readInt();
        this.value = new int[size];
        for (int i = 0; i < size; ++i) {
            this.value[i] = buf.readInt();
        }
    }
}
