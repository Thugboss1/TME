// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.blocks;

import forestry.climatology.tiles.TileHabitatFormer;
import forestry.core.blocks.MachineProperties;
import forestry.core.tiles.TileForestry;
import forestry.core.blocks.IMachineProperties;
import forestry.core.blocks.IBlockTypeCustom;

public enum BlockTypeClimatology implements IBlockTypeCustom
{
    HABITAT_FORMER((Class<T>)TileHabitatFormer.class, "habitat_former");
    
    private final IMachineProperties machineProperties;
    
    private <T extends TileForestry> BlockTypeClimatology(final Class<T> teClass, final String name) {
        this.machineProperties = new MachineProperties(teClass, name);
    }
    
    @Override
    public IMachineProperties<?> getMachineProperties() {
        return this.machineProperties;
    }
    
    public String func_176610_l() {
        return this.getMachineProperties().func_176610_l();
    }
}
