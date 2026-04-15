// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.tileentity;

import net.minecraft.util.EnumFacing;

public interface IInventoryConnection
{
    ConnectionType canConnectInventory(final EnumFacing p0);
    
    public enum ConnectionType
    {
        DEFAULT, 
        FORCE, 
        DENY;
        
        public final boolean canConnect;
        public final boolean forceConnect;
        
        private ConnectionType() {
            this.canConnect = (this.ordinal() != 2);
            this.forceConnect = (this.ordinal() == 1);
        }
    }
}
