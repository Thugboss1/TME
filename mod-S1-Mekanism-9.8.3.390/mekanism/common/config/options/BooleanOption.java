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
public class BooleanOption extends Option<BooleanOption>
{
    private boolean value;
    private final boolean defaultValue;
    
    public BooleanOption(final BaseConfig owner, final String category, final String key, final boolean defaultValue, @Nullable final String comment) {
        super(owner, category, key, comment);
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }
    
    public BooleanOption(final BaseConfig owner, final String category, final String key, final boolean defaultValue) {
        this(owner, category, key, defaultValue, null);
    }
    
    public BooleanOption(final BaseConfig owner, final String category, final String key) {
        this(owner, category, key, false, null);
    }
    
    public boolean val() {
        return this.value;
    }
    
    public void set(final boolean value) {
        this.value = value;
    }
    
    @Override
    public void load(final Configuration config) {
        final Property prop = config.get(this.category, this.key, this.defaultValue, this.comment);
        prop.setRequiresMcRestart(this.requiresGameRestart);
        prop.setRequiresWorldRestart(this.requiresWorldRestart);
        this.value = prop.getBoolean();
    }
    
    @Override
    public void write(final ByteBuf buf) {
        buf.writeBoolean(this.value);
    }
    
    @Override
    public void read(final ByteBuf buf) {
        this.value = buf.readBoolean();
    }
}
