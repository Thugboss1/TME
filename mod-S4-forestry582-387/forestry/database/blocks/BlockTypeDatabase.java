// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.blocks;

import forestry.database.tiles.TileDatabase;
import forestry.core.blocks.MachineProperties;
import forestry.core.tiles.TileForestry;
import forestry.core.blocks.IMachineProperties;
import forestry.core.blocks.IBlockTypeCustom;

public enum BlockTypeDatabase implements IBlockTypeCustom
{
    DATABASE((Class<T>)TileDatabase.class, "database");
    
    public static final BlockTypeDatabase[] VALUES;
    private final IMachineProperties machineProperties;
    
    private <T extends TileForestry> BlockTypeDatabase(final Class<T> teClass, final String name) {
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
