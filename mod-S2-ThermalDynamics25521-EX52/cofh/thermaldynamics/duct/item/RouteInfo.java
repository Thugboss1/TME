// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.item;

public class RouteInfo
{
    public static final RouteInfo noRoute;
    public boolean canRoute;
    public int stackSize;
    public byte side;
    
    public RouteInfo(final int stackSizeLeft, final byte i) {
        this.canRoute = false;
        this.stackSize = -1;
        this.side = -1;
        this.canRoute = true;
        this.stackSize = stackSizeLeft;
        this.side = i;
    }
    
    public RouteInfo() {
        this.canRoute = false;
        this.stackSize = -1;
        this.side = -1;
    }
    
    static {
        noRoute = new RouteInfo();
    }
}
