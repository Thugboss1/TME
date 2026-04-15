// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.cache.helpers;

import appeng.api.networking.IGridConnection;

public class ConnectionWrapper
{
    private IGridConnection connection;
    
    public ConnectionWrapper(final IGridConnection gc) {
        this.setConnection(gc);
    }
    
    public IGridConnection getConnection() {
        return this.connection;
    }
    
    public void setConnection(final IGridConnection connection) {
        this.connection = connection;
    }
}
