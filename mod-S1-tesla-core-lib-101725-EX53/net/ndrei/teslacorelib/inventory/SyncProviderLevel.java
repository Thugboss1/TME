// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;", "", "syncWhenGuiOpened", "", "syncToClient", "store", "(Ljava/lang/String;IZZZ)V", "shouldSync", "hasGui", "isSyncing", "isSaving", "TICK", "GUI", "SERVER_ONLY", "GUI_ONLY", "TICK_ONLY", "tesla-core-lib" })
public enum SyncProviderLevel
{
    TICK(true, true, true), 
    GUI(true, false, true), 
    SERVER_ONLY(false, false, true), 
    GUI_ONLY(true, false, false), 
    TICK_ONLY(false, true, false);
    
    private final boolean syncWhenGuiOpened;
    private final boolean syncToClient;
    private final boolean store;
    
    public final boolean shouldSync(final boolean hasGui, final boolean isSyncing, final boolean isSaving) {
        return (this.syncWhenGuiOpened && hasGui) || (this.syncToClient && isSyncing) || (this.store && isSaving);
    }
    
    protected SyncProviderLevel(final boolean syncWhenGuiOpened, final boolean syncToClient, final boolean store) {
        this.syncWhenGuiOpened = syncWhenGuiOpened;
        this.syncToClient = syncToClient;
        this.store = store;
    }
}
