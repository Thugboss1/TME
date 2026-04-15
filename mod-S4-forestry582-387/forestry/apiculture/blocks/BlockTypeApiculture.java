// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import forestry.apiculture.tiles.TileBeeHouse;
import forestry.apiculture.tiles.TileApiary;
import forestry.core.blocks.MachineProperties;
import forestry.core.tiles.TileForestry;
import forestry.core.blocks.IMachineProperties;
import forestry.core.blocks.IBlockType;

public enum BlockTypeApiculture implements IBlockType
{
    APIARY((Class<T>)TileApiary.class, "apiary"), 
    BEE_HOUSE((Class<T>)TileBeeHouse.class, "bee_house");
    
    public static final BlockTypeApiculture[] VALUES;
    private final IMachineProperties machineProperties;
    
    private <T extends TileForestry> BlockTypeApiculture(final Class<T> teClass, final String name) {
        this.machineProperties = new MachineProperties(teClass, name);
    }
    
    @Override
    public IMachineProperties<?> getMachineProperties() {
        return this.machineProperties;
    }
    
    public String func_176610_l() {
        return this.getMachineProperties().func_176610_l();
    }
    
    static {
        VALUES = values();
    }
}
