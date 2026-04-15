// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version;

public final class DoNotCheckVersion extends BaseVersion
{
    public DoNotCheckVersion() {
        super(Integer.MAX_VALUE, Channel.Stable, Integer.MAX_VALUE);
    }
    
    @Override
    public boolean isNewerAs(final Version maybeOlder) {
        return true;
    }
    
    @Override
    public String formatted() {
        return "dev build";
    }
}
