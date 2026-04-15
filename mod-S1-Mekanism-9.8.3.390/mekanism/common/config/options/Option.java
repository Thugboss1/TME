// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config.options;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.common.config.Configuration;
import mekanism.common.config.BaseConfig;
import javax.annotation.Nullable;
import mekanism.common.util.FieldsAreNonnullByDefault;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@FieldsAreNonnullByDefault
public abstract class Option<THISTYPE extends Option>
{
    protected final String key;
    @Nullable
    protected final String comment;
    protected final String category;
    protected boolean requiresGameRestart;
    protected boolean requiresWorldRestart;
    
    public Option(final BaseConfig owner, final String category, final String key, @Nullable final String comment) {
        this.requiresGameRestart = false;
        this.requiresWorldRestart = false;
        this.category = category;
        this.key = key;
        this.comment = comment;
        owner.registerOption(this);
    }
    
    public abstract void load(final Configuration p0);
    
    public abstract void write(final ByteBuf p0);
    
    public abstract void read(final ByteBuf p0);
    
    public THISTYPE setRequiresWorldRestart(final boolean requiresWorldRestart) {
        this.requiresWorldRestart = requiresWorldRestart;
        return (THISTYPE)this;
    }
    
    public THISTYPE setRequiresGameRestart(final boolean requiresGameRestart) {
        this.requiresGameRestart = requiresGameRestart;
        return (THISTYPE)this;
    }
}
