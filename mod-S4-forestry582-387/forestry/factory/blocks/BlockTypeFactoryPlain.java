// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.blocks;

import forestry.factory.tiles.TileRaintank;
import forestry.factory.tiles.TileFabricator;
import forestry.core.blocks.MachineProperties;
import forestry.core.tiles.TileForestry;
import forestry.core.blocks.IMachineProperties;
import forestry.core.blocks.IBlockType;

public enum BlockTypeFactoryPlain implements IBlockType
{
    FABRICATOR((Class<T>)TileFabricator.class, "fabricator"), 
    RAINTANK((Class<T>)TileRaintank.class, "raintank");
    
    public static final BlockTypeFactoryPlain[] VALUES;
    private final IMachineProperties machineProperties;
    
    private <T extends TileForestry> BlockTypeFactoryPlain(final Class<T> teClass, final String name) {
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
