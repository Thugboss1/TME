// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.relauncher.Side;

public abstract class ConfigOption<T>
{
    protected T value;
    protected boolean enforceServer;
    
    public ConfigOption(final boolean enforceServer) {
        this.enforceServer = enforceServer;
    }
    
    public boolean shouldSyncValue(final Side s) {
        return s == Side.CLIENT && this.enforceServer;
    }
    
    public abstract void serialize(final ByteBuf p0);
    
    public abstract void deserialize(final ByteBuf p0);
    
    public abstract T getValue();
    
    public abstract void setValue(final T p0);
    
    public void setValue(final T value, final Side logicalSide) {
        if (!this.shouldSyncValue(logicalSide)) {
            this.setValue(value);
        }
    }
}
