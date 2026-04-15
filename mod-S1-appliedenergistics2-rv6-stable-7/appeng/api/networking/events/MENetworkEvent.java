// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.events;

public class MENetworkEvent
{
    private int visited;
    private boolean canceled;
    
    public MENetworkEvent() {
        this.visited = 0;
        this.canceled = false;
    }
    
    public void cancel() {
        this.canceled = true;
    }
    
    public boolean isCanceled() {
        return this.canceled;
    }
    
    public int getVisitedObjects() {
        return this.visited;
    }
    
    public void setVisitedObjects(final int v) {
        this.visited = v;
    }
}
