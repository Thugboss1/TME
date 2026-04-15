// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.property;

import java.util.Arrays;
import mekanism.common.tile.transmitter.TileEntitySidedPipe;
import net.minecraftforge.common.property.IUnlistedProperty;

public class PropertyConnection implements IUnlistedProperty<PropertyConnection>
{
    public static PropertyConnection INSTANCE;
    public byte connectionByte;
    public byte transmitterConnections;
    public TileEntitySidedPipe.ConnectionType[] connectionTypes;
    public boolean renderCenter;
    
    public PropertyConnection() {
    }
    
    public PropertyConnection(final byte b, final byte b1, final TileEntitySidedPipe.ConnectionType[] types, final boolean center) {
        this.connectionByte = b;
        this.transmitterConnections = b1;
        this.connectionTypes = types;
        this.renderCenter = center;
    }
    
    public String getName() {
        return "connection";
    }
    
    public boolean isValid(final PropertyConnection value) {
        return true;
    }
    
    public Class<PropertyConnection> getType() {
        return PropertyConnection.class;
    }
    
    public String valueToString(final PropertyConnection value) {
        return value.connectionByte + "_" + value.transmitterConnections + "_" + Arrays.toString(value.connectionTypes) + "_" + value.renderCenter;
    }
    
    static {
        PropertyConnection.INSTANCE = new PropertyConnection();
    }
}
