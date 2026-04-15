// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config.options;

import it.unimi.dsi.fastutil.ints.IntIterator;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.config.Configuration;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import javax.annotation.Nullable;
import mekanism.common.config.BaseConfig;
import it.unimi.dsi.fastutil.ints.IntSet;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class IntSetOption extends Option<IntSetOption>
{
    private final int[] defaultValue;
    private IntSet value;
    private boolean hasRange;
    private int min;
    private int max;
    
    public IntSetOption(final BaseConfig owner, final String category, final String key, final int[] defaultValue, @Nullable final String comment) {
        super(owner, category, key, comment);
        this.hasRange = false;
        this.defaultValue = defaultValue;
        this.value = (IntSet)new IntArraySet();
        for (final int i : defaultValue) {
            this.value.add(i);
        }
    }
    
    public IntSetOption(final BaseConfig owner, final String category, final String key, final int[] defaultValue) {
        this(owner, category, key, defaultValue, null);
    }
    
    public IntSetOption(final BaseConfig owner, final String category, final String key) {
        this(owner, category, key, new int[0], null);
    }
    
    public IntSetOption(final BaseConfig owner, final String category, final String key, final int[] defaultValue, @Nullable final String comment, final int min, final int max) {
        this(owner, category, key, defaultValue, comment);
        this.hasRange = true;
        this.min = min;
        this.max = max;
    }
    
    public IntSet val() {
        return this.value;
    }
    
    public void set(final IntSet value) {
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
        this.value.clear();
        for (final int i : prop.getIntList()) {
            this.value.add(i);
        }
    }
    
    @Override
    public void write(final ByteBuf buf) {
        buf.writeInt(this.value.size());
        for (final int i : this.value) {
            buf.writeInt(i);
        }
    }
    
    @Override
    public void read(final ByteBuf buf) {
        final int size = buf.readInt();
        this.value.clear();
        for (int i = 0; i < size; ++i) {
            this.value.add(buf.readInt());
        }
    }
}
