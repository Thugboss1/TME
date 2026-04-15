// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.version;

public final class MissingVersion extends BaseVersion
{
    public MissingVersion() {
        super(0, Channel.Alpha, 0);
    }
    
    @Override
    public boolean isNewerAs(final Version maybeOlder) {
        return false;
    }
    
    @Override
    public String formatted() {
        return "missing";
    }
}
