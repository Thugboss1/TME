// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.blocks;

import forestry.mail.tiles.TileStampCollector;
import forestry.mail.tiles.TileTrader;
import forestry.mail.tiles.TileMailbox;
import forestry.core.blocks.MachineProperties;
import forestry.core.tiles.TileForestry;
import forestry.core.blocks.IMachineProperties;
import forestry.core.blocks.IBlockType;

public enum BlockTypeMail implements IBlockType
{
    MAILBOX((Class<T>)TileMailbox.class, "mailbox"), 
    TRADE_STATION((Class<T>)TileTrader.class, "trade_station"), 
    PHILATELIST((Class<T>)TileStampCollector.class, "stamp_collector");
    
    public static final BlockTypeMail[] VALUES;
    private final IMachineProperties machineProperties;
    
    private <T extends TileForestry> BlockTypeMail(final Class<T> teClass, final String name) {
        this.machineProperties = new MachineProperties(teClass, name);
    }
    
    @Override
    public IMachineProperties getMachineProperties() {
        return this.machineProperties;
    }
    
    public String func_176610_l() {
        return this.getMachineProperties().func_176610_l();
    }
    
    static {
        VALUES = values();
    }
}
