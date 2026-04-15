// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.blocks;

import forestry.worktable.tiles.TileWorktable;
import forestry.core.blocks.MachineProperties;
import forestry.core.tiles.TileForestry;
import forestry.core.blocks.IMachineProperties;
import forestry.core.blocks.IBlockType;

public enum BlockTypeWorktable implements IBlockType
{
    WORKTABLE((Class<T>)TileWorktable.class, "worktable");
    
    public static final BlockTypeWorktable[] VALUES;
    private final IMachineProperties machineProperties;
    
    private <T extends TileForestry> BlockTypeWorktable(final Class<T> teClass, final String name) {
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
